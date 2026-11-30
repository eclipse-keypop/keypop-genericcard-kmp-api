# Module Keypop Generic Card KMP API

Kotlin Multiplatform transcription of the **Terminal Generic Card API** specification proposed by the
[Calypso Networks Association](https://calypsonet.org/), part of the [Keypop](https://keypop.org/) open-source
project hosted by the [Eclipse Foundation](https://www.eclipse.org/).

This API exchanges raw APDUs with any ISO/IEC 7816-4 card, without a card-specific extension: it prepares the
commands, runs them and hands back their responses. It declares no behaviour and carries no platform-specific
code -- everything lives in the common source set.

The [UML class diagram of the specification](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/#sec_class_diagram) gives the overall
picture; the signatures below give the Kotlin one.

## Reading this documentation

Each type and each operation carries a link to its **normative definition** in the specification, and nothing
more. The descriptions are deliberately not duplicated here: the specification is the reference, and a copy
would age silently as the specification is corrected.

Those links target the `latest-2.0` alias of the published specification, which always resolves to the latest
patch of that minor version: this library and the specification share their major and minor version, each
advancing its own patch level.

- [Specification of the Terminal Generic Card API](https://docs.terminal-api.calypsonet.org/genericcard/latest-2.0/)
- [All Terminal API specifications](https://docs.terminal-api.calypsonet.org/)

## Structure

A single package, `genericcard`, matching the single logical namespace of the specification. Two of its four
types extend interfaces of the Terminal Reader API, which this module therefore carries to its consumers as an
`api` dependency.

## Platforms

Published for the **JVM** -- which also serves Android, the artifact being a Java 8 jar -- and for **iOS**
(`iosArm64`, `iosSimulatorArm64`, `iosX64`).
