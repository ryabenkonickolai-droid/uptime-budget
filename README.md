# Uptime Budget

Calculate the maximum whole seconds of downtime allowed by an uptime target
over a fixed number of 24-hour days. Enter the percentage with a decimal point.

## Build and run

Use JDK 21 and Maven 3.9 or later.

```sh
mvn -B -ntp clean verify
java -jar target/uptime-budget.jar 99.9 30
```

Expected output: `Allowed downtime: 0 h 43 min 12 s`.

## GitHub Actions

Pushes and pull requests trigger the tests, build and a check of the executable
JAR. The workflow caches Maven dependencies using `pom.xml`. Download the
`uptime-budget` artifact from the workflow run within 30 days and unzip it.

Pushing a version tag such as `v1.0.0` also publishes the tested JAR to GitHub
Releases. Alternatively, run the workflow manually on main with a new version
tag starting with v. Run a downloaded JAR with `java -jar uptime-budget.jar 99.9 30`.

## Docker

Each push to main publishes a Linux image for AMD64 and ARM64 to GHCR.
The same build gets two tags: `build-N` identifies workflow run N and
`main` tracks the latest successful publication.

```sh
docker pull ghcr.io/ryabenkonickolai-droid/uptime-budget:main
docker run --rm ghcr.io/ryabenkonickolai-droid/uptime-budget:main 99.9 30
```

Expected output: `Allowed downtime: 0 h 43 min 12 s`.
