<p align="center">
  <img src="images/duke-rapid-logo.jpg" alt="Rapid Dashboard, Duke's Choice Award 2017 winner" width="640">
</p>

<h3 align="center">A query console for the Docker Engine API, in your browser.</h3>

<p align="center">
  Write a request, press play, read the JSON. One container, nothing else to install.
</p>

<p align="center">
  <a href="https://github.com/ozlerhakan/rapid/actions/workflows/docker.yml"><img src="https://img.shields.io/github/actions/workflow/status/ozlerhakan/rapid/docker.yml?branch=master&style=flat-square" alt="Build"></a>
  <a href="https://hub.docker.com/r/ozlerhakan/rapid"><img src="https://img.shields.io/docker/pulls/ozlerhakan/rapid.svg?style=flat-square" alt="Docker pulls"></a>
  <a href="https://hub.docker.com/r/ozlerhakan/rapid/tags"><img src="https://img.shields.io/docker/image-size/ozlerhakan/rapid/latest?style=flat-square" alt="Image size"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square" alt="License: MIT"></a>
  <a href="#the-story"><img src="https://img.shields.io/badge/Duke's%20Choice%20Award-2017%20winner-007396?style=flat-square" alt="Duke's Choice Award 2017 winner"></a>
</p>

<p align="center">
  <a href="#quick-start">Quick start</a> ·
  <a href="#features">Features</a> ·
  <a href="#using-rapid">Using Rapid</a> ·
  <a href="#more-ways-to-run">More ways to run</a> ·
  <a href="#the-story">The story</a>
</p>

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="images/screenshot-dark.png">
  <img src="images/screenshot-light.png" alt="Rapid: the command tree, a query in the editor and the engine's JSON response">
</picture>

## Quick start

```sh
docker run -d --name rapid \
  -v /var/run/docker.sock:/var/run/docker.sock \
  -p 127.0.0.1:8080:8080 \
  ozlerhakan/rapid
```

Open `http://localhost:8080`, select a query and press play.

> [!WARNING]
> Rapid has no authentication and the Docker socket gives full control over the host. Do not publish the port on an interface others can reach.

## Features

- **Query the engine directly.** Send `GET`, `POST` and `DELETE` requests to the [Docker Engine API](https://docs.docker.com/reference/api/engine/) and read the raw JSON it returns.
- **82 ready-made queries.** A searchable command tree covers images, containers, networks, volumes, system, Swarm, nodes, services, tasks, secrets, configs, plugins and distribution. One click inserts a working example.
- **An editor that knows Docker.** Syntax highlighting, autocompletion for endpoints and parameters, and folding for JSON bodies.
- **cURL in, cURL out.** Paste a `curl --unix-socket` command and it becomes a Rapid query. Copy any query back out as cURL.
- **Light and dark.** The interface follows your system theme.
- **Multi-arch image.** One tag for `linux/amd64` and `linux/arm64`.
- **Nothing to configure.** Requests go to the mounted socket, and your queries stay in the browser between visits.

## Using Rapid

A query is a method and a path, with an optional JSON body on the lines below it:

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

Select the query you want to send and press play. Only the selected text is sent, so one editor can hold as many queries as you like.

### Keyboard shortcuts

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

Any other shortcut suggestions are always welcome.

### cURL

Paste a cURL command into the editor and Rapid converts it to the matching query. The <kbd>⌘</kbd>+<kbd>⇧</kbd>+<kbd>C</kbd> shortcut does the reverse and copies the selected query to the clipboard as cURL.

The query above, copied as cURL:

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

<details>
<summary>cURL forms that can be pasted</summary>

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

</details>

## More ways to run

Docker Compose:

```yaml
services:
  rapid:
    image: ozlerhakan/rapid
    ports:
      - "127.0.0.1:8080:8080"
    volumes:
      - /var/run/docker.sock:/var/run/docker.sock
```

As a Swarm service on a manager node:

```sh
docker service create --name rapid \
  --mount="type=bind,source=/var/run/docker.sock,target=/var/run/docker.sock" \
  --constraint "node.role == manager" \
  -p 8080:8080 \
  ozlerhakan/rapid
```

From source:

```sh
docker build -t rapid .
```

Tags ([Dockerfile](https://github.com/ozlerhakan/rapid/blob/master/Dockerfile)):

* `latest`: published with every release for `linux/amd64` and `linux/arm64`, and rebuilt from `master` every week to pick up base-image and OS security patches
* `2`, `2.0`, `2.0.0`: releases for the same platforms; a release is a fixed snapshot and is not rebuilt
* `1.32` and older: the 2017 images, `linux/amd64` only and unmaintained

## Compatibility

- Rapid sends requests to the Docker socket without a version prefix, so the engine answers with its own current API version.
- The command tree and completions list the endpoints of API v1.32 (Docker 17.09); see the [API version history](https://docs.docker.com/reference/api/engine/version-history/) for what changed since.
- Header parameters (`X-Registry-Auth`) are not supported.

## The story

<img src="images/duke-2017.png" alt="Duke's Choice Award 2017 Winner" align="right" width="110">

Rapid began in 2016 as a browser client for the Docker Engine API. In October 2017 it won a **Duke's Choice Award** at Oracle's JavaOne conference, one of nine awards given that year for the innovative application of Java.

Then it went nine years without a release. In 2026 it was rebuilt as Rapid 2.0 to run on today's Docker:

- Java 21, Jersey 3 and Jetty 12 on the server
- React 19 and Vite in the browser, with a new light and dark interface
- A single image for amd64 and arm64, built and published by GitHub Actions
- An updated dependency stack on both sides
- A weekly rebuild and automated dependency updates, so it does not fall behind again

## Contributing

Any comments/issues/PRs are always welcome!

## License

Rapid is released under [MIT](LICENSE).
