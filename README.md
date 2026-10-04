# Waldbrand Simulator

A Java desktop application that models forest-fire propagation as a cellular automaton. Trees grow on empty cells, lightning can ignite trees, fire spreads to orthogonal neighbours, and burning cells become empty in the following generation.

This repository restores and documents a 2021 Software Engineering team project. The historical implementation is preserved while the project structure, encoding, build and automated tests have been made reproducible.

![Running forest-fire simulation](docs/simulation-running.png)

## What the project demonstrates

- discrete simulation using a two-dimensional cell grid
- synchronous state transitions based on a copied previous generation
- probabilistic tree growth and lightning strikes
- neighbour-based fire propagation
- Java Swing controls and grid rendering
- an alternative ANSI-colour console representation
- UML-based design and accompanying requirements documentation
- regression testing and continuous integration with Maven and GitHub Actions

## Cell states and transition rules

| Value | State | Next-state behaviour |
|---:|---|---|
| `0` | Empty | May grow a tree according to the configured probability |
| `1` | Tree | Ignites after a lightning strike or contact with an orthogonally adjacent fire |
| `2` | Fire | Becomes empty in the next generation |

Each step reads from `lastCell` and writes to `cell`. Copying the completed generation afterwards prevents changes from cascading through the grid during the same simulation step.

## Run locally

Requirements: JDK 17 or newer and Maven 3.9 or newer.

```bash
mvn clean package
java -jar target/waldbrand-simulator-1.0.0.jar
```

The application opens a Swing window and also writes a coloured representation to terminals that support ANSI escape sequences.

## Test

```bash
mvn test
```

The automated regression suite exercises grid sizing, dimension validation and a deterministic ignition/extinguishing lifecycle. CI runs the same suite in headless mode.

The original 2021 test sources are retained under `archive/legacy-tests/`. They document the team's contemporary testing work, but several are manual GUI checks or depend on private implementation details and are therefore not part of the modern automated build.

## Documentation

- [User manual](docs/Benutzerhandbuch.pdf)
- [Sanitized requirements specification](docs/Pflichtenheft-sanitized.pdf)
- [Class diagram](docs/class-diagram.png)
- [Object diagram](docs/object-diagram.png)
- [Sequence diagram](docs/sequence-diagram.png)
- [Historical Eclipse JAR export](dist/JavaSoft-original.jar)

![Simulation controls](docs/simulation-controls.png)

## Restoration notes

The portfolio edition makes a deliberately small set of changes:

- converts the Java sources from Windows-1252 to UTF-8
- adopts the standard Maven directory layout
- adds a reproducible Java 17 build and GitHub Actions workflow
- adds deterministic JUnit 5 regression tests
- fixes the legacy `setdimensionY` assignment bug
- validates that grid dimensions are positive
- preserves the historical tests and earlier Eclipse JAR export separately
- removes obsolete university email addresses from the published requirements PDF

The simulation design and application behaviour otherwise remain representative of the original student project.

The historical JAR is retained as an archival snapshot of an earlier prototype. It does not declare a `Main-Class`; use the Maven-built JAR described above to run the restored application.

## Project team

The source files identify the following contributors:

- Paul Christian Marsch
- Dmitrij Snizaruk
- Navinan Sreerengan
- Esmail Shokuhi
- Mehran Ramezanigivi

This is a team project and is presented as such. No open-source licence is asserted; the repository is intended as an archival portfolio demonstration.
