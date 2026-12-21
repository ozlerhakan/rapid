![Rapid](images/duke-rapid-logo.jpg)

<p align="center">
    <a href="https://github.com/ozlerhakan/rapid/actions/workflows/docker.yml"><img src="https://img.shields.io/github/actions/workflow/status/ozlerhakan/rapid/docker.yml?branch=master&style=flat-square" alt="Build"></a>
    <a href="https://hub.docker.com/r/ozlerhakan/rapid"><img src="https://img.shields.io/docker/pulls/ozlerhakan/rapid.svg?style=flat-square" alt="devDependency Status"></a>
    <a href="https://img.shields.io/badge/license-MIT-green.svg"><img src="https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square" alt="License"></a>
</p>

![Rapid Dashboard](images/screen.gif)

Rapid Docker Interface provides a connection between Docker queries and your Docker Host. Rapid changes the way of using Docker Engine API with ease. The Command Editor is your new Docker client communicating with the Engine. You can easily request supported Docker queries of [Docker Engine API](https://docs.docker.com/reference/api/engine/). Rapid Dashboard was distinguished as a Duke's Choice Award 2017 Winner in October at JavaOne. The award is one of nine awards issued for the innovative application of Java in 2017.

## Installation

Supported tags:

* `latest` [(Dockerfile)](https://github.com/ozlerhakan/rapid/blob/master/Dockerfile) for `linux/amd64` and `linux/arm64`

The command below will pull the latest image of Rapid into your local docker host and start a container as daemon listening on port 8080 of the loopback interface, and we need to give access to the host’s Docker daemon by mapping to the Docker socket:

```sh
$ docker run -d --name rapid  \
  -v /var/run/docker.sock:/var/run/docker.sock \
  -p 127.0.0.1:8080:8080 \
  ozlerhakan/rapid
```

then open your browser to `http://localhost:8080`, have fun!

> [!WARNING]
> Rapid has no authentication and the Docker socket gives full control over the host. Do not publish the port on an interface others can reach.

The same with Docker Compose:

```yaml
services:
  rapid:
    image: ozlerhakan/rapid
    ports:
      - "127.0.0.1:8080:8080"
    volumes:
      - /var/run/docker.sock:/var/run/docker.sock
```

To build the image yourself, run `docker build -t rapid .` in the repository root.

In Docker Swarm World, you can run the rapid as a service like below:

```sh
$ docker service create --name rapid \
  --mount="type=bind,source=/var/run/docker.sock,target=/var/run/docker.sock" \
  --constraint "node.role == manager" \
  -p 8080:8080 \
  ozlerhakan/rapid
```

## Notes

1. Header Parameters (X-Registry-Auth) are not supported.

## Versions

Rapid sends requests to the Docker socket without a version prefix, so the engine answers with its own current API version. The command tree and completions list the endpoints of API v1.32 (Docker 17.09); see the [API version history](https://docs.docker.com/reference/api/engine/version-history/) for what changed since.

## Editor Shortcuts

Rapid contains the following shortcuts. Any other shortcut suggestions are always welcome.

| Windows | Mac | Detail |
|---|---|---|
| <kbd>Ctrl</kbd>+<kbd>D</kbd> | <kbd>⌘</kbd>+<kbd>D</kbd> | Duplicate line |
| <kbd>Ctrl</kbd>+<kbd>Shift</kbd>+<kbd>C</kbd> | <kbd>⌘</kbd>+<kbd>⇧</kbd>+<kbd>C</kbd> | Copy the selection as cURL |
| <kbd>Ctrl</kbd>+<kbd>X</kbd> | <kbd>⌘</kbd>+<kbd>X</kbd> | Remove current line |
| <kbd>Shift</kbd>+<kbd>Enter</kbd> | <kbd>⇧</kbd>+<kbd>⏎</kbd> | Start new line |
| <kbd>Alt</kbd>+<kbd>Shift</kbd>+<kbd>Up</kbd> | <kbd>⌥</kbd>+<kbd>⇧</kbd>+<kbd>Up</kbd> | Move line up |
| <kbd>Alt</kbd>+<kbd>Shift</kbd>+<kbd>Down</kbd> | <kbd>⌥</kbd>+<kbd>⇧</kbd>+<kbd>Down</kbd> | Move line down |
| <kbd>Ctrl</kbd>+<kbd>Mouse_Scroll_Up</kbd> | <kbd>⌃</kbd>+<kbd>Mouse_Scroll_Up</kbd> | Zoom in |
| <kbd>Ctrl</kbd>+<kbd>Mouse_Scroll_Down</kbd> | <kbd>⌃</kbd>+<kbd>Mouse_Scroll_Down</kbd> | Zoom out |
| <kbd>Ctrl</kbd>+<kbd>Alt</kbd>+<kbd>H</kbd> | <kbd>⌘</kbd>+<kbd>⌥</kbd>+<kbd>H</kbd> | Show shortcuts |
| <kbd>Ctrl</kbd>+<kbd>Shift</kbd>+<kbd>R</kbd> | <kbd>⌘</kbd>+<kbd>⇧</kbd>+<kbd>R</kbd> | Clear editor |
| <kbd>Ctrl</kbd>+<kbd>/</kbd> | <kbd>⌘</kbd>+<kbd>/</kbd> | Comment/Uncomment with line comment |

### cURL Details

The following cURL commands are all valid so as to paste them into the command editor. When you paste a valid command, Rapid converts it to a corresponding valid Docker remote query.

```sh
curl --unix-socket /var/run/docker.sock \
 -H "Content-Type: application/json" \
 -X POST http://localhost/containers/create \
 -d '
 {"Image": "alpine", "Cmd": ["echo", "hello world"]}
 '

curl --unix-socket /var/run/docker.sock -H "Content-Type: application/json" \
  -X POST http://localhost/containers/create \
  -d '{"Image": "alpine", "Cmd": ["echo", "hello world"]}'

curl --unix-socket /var/run/docker.sock \
 -H "Content-Type: application/json" \
 -X POST http://localhost/containers/create \
 -d '{"Image": "alpine", "Cmd": ["echo", "hello world"]}'

curl --unix-socket /var/run/docker.sock -X GET http://localhost/containers/json

curl --unix-socket /var/run/docker.sock -X GET http://localhost/images/json

curl --unix-socket /var/run/docker.sock -XGET http://localhost/containers/json

curl --unix-socket /var/run/docker.sock -XGET "http://localhost/containers/1c6594faf5/logs?stdout=1"

curl --unix-socket /var/run/docker.sock  -H "Content-Type: application/json"  -X POST http://localhost/containers/create -d'
 {"Image": "alpine", "Cmd": ["echo", "hello world"]}
 '

curl --unix-socket /var/run/docker.sock  -H "Content-Type: application/json"  -XPOST http://localhost/containers/create -d' {"Image": "alpine", "Cmd": ["echo", "hello world"]}'

curl --unix-socket /var/run/docker.sock\
  -X POST "http://localhost/commit?container=0888269a9d&repo=helloworld"
```

The <kbd>⌘</kbd>+<kbd>⇧</kbd>+<kbd>C</kbd> shortcut enables you to convert the selection to the equivalent cURL command and copy it to clipboard.

A selected query from the command editor:

```
POST containers/create?name=mycontainer
{
    "Image": "alpine",
    "Cmd": [
        "echo",
        "hello world"
    ]
}
```

The equivalent cURL command of the query above:

```sh
curl --unix-socket /var/run/docker.sock -XPOST "http://localhost/containers/create?name=mycontainer" -H "Content-Type: application/json" -d'
{
    "Image": "alpine",
    "Cmd": [
        "echo",
        "hello world"
    ]
}'
```

## Contributing

Any comments/issues/PRs are always welcome!

## License

Rapid is released under MIT.
