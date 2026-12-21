package com.kodcu.rapid.network;

import jnr.unixsocket.UnixSocketAddress;
import jnr.unixsocket.UnixSocketChannel;
import jnr.unixsocket.UnixSocketOptions;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketOption;
import java.net.UnknownHostException;
import java.nio.channels.Channels;
import java.nio.channels.SocketChannel;
import java.util.ArrayDeque;
import java.util.Queue;

import static com.kodcu.rapid.util.Constants.UNIMPLEMENTED;

/**
 * Created by Hakan on 2/11/2016.
 */
public class UnixSocket extends Socket {
    private final UnixSocketChannel inner;
    private SocketAddress addr;
    private int lingerTime;

    private final Queue<SocketOptionSetter> optionsToSet = new ArrayDeque<>();

    public UnixSocket() throws IOException {
        this.inner = UnixSocketChannel.open();
        this.addr = null;
    }

    @Override
    public void connect(final SocketAddress endpoint) throws IOException {
        if (endpoint instanceof UnixSocketAddress) {
            addr = endpoint;
            inner.connect((UnixSocketAddress) endpoint);
            setAllSocketOptions();
        }
    }

    @Override
    public void connect(final SocketAddress endpoint, final int timeout) throws IOException {
        if (endpoint instanceof UnixSocketAddress) {
            addr = endpoint;
            inner.connect((UnixSocketAddress) endpoint);
            setAllSocketOptions();
        }
    }

    @Override
    public void bind(final SocketAddress bindpoint) throws IOException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public InetAddress getInetAddress() {
        if (inner.isConnected()) {
            try {
                return InetAddress.getByName("localhost");
            } catch (UnknownHostException e) {
                return null;
            }
        }
        return null;
    }

    @Override
    public InetAddress getLocalAddress() {
        try {
            return InetAddress.getByAddress(new byte [] {0, 0, 0, 0}); // not bound
        } catch (UnknownHostException e) {
            return null;
        }
    }

    @Override
    public int getPort() {
        return -1; // meaningless for UNIX sockets
    }

    @Override
    public int getLocalPort() {
        return -1; // not bound
    }

    @Override
    public SocketAddress getRemoteSocketAddress() {
        return addr;
    }

    @Override
    public SocketAddress getLocalSocketAddress() {
        return null; // not bound
    }

    @Override
    public SocketChannel getChannel() {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public InputStream getInputStream() throws IOException {
        return Channels.newInputStream(inner);
    }

    @Override
    public OutputStream getOutputStream() throws IOException {
        return Channels.newOutputStream(inner);
    }

    private void setSocketOption(final SocketOptionSetter s) throws SocketException {
        if (inner.isConnected()) {
            s.run();
        } else {
            if (!optionsToSet.offer(s)) {
                throw new SocketException("Failed to queue option");
            }
        }
    }

    private <T> void setInnerOption(final SocketOption<T> name, final T value) throws SocketException {
        try {
            inner.setOption(name, value);
        } catch (IOException e) {
            throw new SocketException(e.getMessage());
        }
    }

    private <T> T getInnerOption(final SocketOption<T> name) throws SocketException {
        try {
            return inner.getOption(name);
        } catch (IOException e) {
            throw new SocketException(e.getMessage());
        }
    }

    private void setAllSocketOptions() throws SocketException {
        for (SocketOptionSetter s : optionsToSet) {
            s.run();
        }
    }

    @Override
    public void setTcpNoDelay(final boolean on) throws SocketException {
        // not supported
    }

    @Override
    public boolean getTcpNoDelay() throws SocketException {
        return false;
    }

    @Override
    public void setSoLinger(final boolean on, final int linger) throws SocketException {
        if (on) {
            lingerTime = linger;
        }
    }

    @Override
    public int getSoLinger() throws SocketException {
        return lingerTime;
    }

    @Override
    public void sendUrgentData(final int data) throws IOException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public void setOOBInline(final boolean on) throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public boolean getOOBInline() throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public synchronized void setSoTimeout(final int timeout) throws SocketException {
        setSocketOption(new SocketOptionSetter() {
            @Override
            public void run() throws SocketException {
                setInnerOption(UnixSocketOptions.SO_RCVTIMEO, timeout);
            }
        });
    }

    @Override
    public synchronized int getSoTimeout() throws SocketException {
        return getInnerOption(UnixSocketOptions.SO_RCVTIMEO);
    }

    @Override
    public synchronized void setSendBufferSize(final int size) throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public synchronized int getSendBufferSize() throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public synchronized void setReceiveBufferSize(final int size) throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public synchronized int getReceiveBufferSize() throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public void setKeepAlive(final boolean on) throws SocketException {
        setSocketOption(() -> setInnerOption(UnixSocketOptions.SO_KEEPALIVE, on));
    }

    @Override
    public boolean getKeepAlive() throws SocketException {
        return getInnerOption(UnixSocketOptions.SO_KEEPALIVE);
    }

    @Override
    public void setTrafficClass(final int tc) throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public int getTrafficClass() throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public void setReuseAddress(final boolean on) throws SocketException {
        // not supported: Apache client tries to set it, but we want to just ignore it
    }

    @Override
    public boolean getReuseAddress() throws SocketException {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public synchronized void close() throws IOException {
        if (lingerTime > 0) {
            boolean sleeping = true;
            while (sleeping) {
                try {
                    wait(lingerTime * (long) 1000);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                }
                sleeping = false;
            }
        }
        shutdownInput();
        shutdownOutput();
        inner.close();
    }

    @Override
    public void shutdownInput() throws IOException {
        inner.shutdownInput();
    }

    @Override
    public void shutdownOutput() throws IOException {
        inner.shutdownOutput();
    }

    @Override
    public String toString() {
        if (addr != null) {
            return addr.toString();
        }
        return inner.toString();
    }

    @Override
    public boolean isConnected() {
        return inner.isConnected();
    }

    @Override
    public boolean isBound() {
        return false;
    }

    @Override
    public boolean isClosed() {
        return !inner.isOpen();
    }

    @Override
    public boolean isInputShutdown() {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public boolean isOutputShutdown() {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    @Override
    public void setPerformancePreferences(final int connectionTime, final int latency,
                                          final int bandwidth) {
        throw new UnsupportedOperationException(UNIMPLEMENTED);
    }

    interface SocketOptionSetter {
        void run() throws SocketException;
    }
}
