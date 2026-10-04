# Waldbrandsimulator

Eine Java-Desktopanwendung, die die Ausbreitung eines Waldbrandes als zellulären Automaten modelliert. Auf leeren Feldern wachsen Bäume, Blitze können Bäume entzünden, Feuer breitet sich auf orthogonal benachbarte Felder aus und brennende Felder werden in der nächsten Generation wieder leer.

Dieses Repository bereitet ein Gruppenprojekt aus dem Modul Software Engineering von 2021 wieder auf. Die historische Implementierung bleibt erhalten; Projektstruktur, Zeichenkodierung, Build und automatisierte Tests wurden reproduzierbar gemacht.

![Laufende Waldbrandsimulation](docs/simulation-running.png)

## Gezeigte Fähigkeiten

- diskrete Simulation auf einem zweidimensionalen Zellraster
- synchrone Zustandsübergänge anhand einer Kopie der vorherigen Generation
- probabilistisches Baumwachstum und zufällige Blitzeinschläge
- nachbarschaftsbasierte Ausbreitung des Feuers
- Bedienoberfläche und Rasterdarstellung mit Java Swing
- alternative Konsolendarstellung mit ANSI-Farben
- UML-basierter Entwurf mit zugehöriger Anforderungsdokumentation
- Regressionstests und Continuous Integration mit Maven und GitHub Actions

## Zellzustände und Übergangsregeln

| Wert | Zustand | Verhalten im nächsten Schritt |
|---:|---|---|
| `0` | Leer | Mit der eingestellten Wahrscheinlichkeit kann ein Baum wachsen. |
| `1` | Baum | Entzündet sich durch einen Blitz oder durch ein orthogonal benachbartes Feuer. |
| `2` | Feuer | Wird in der nächsten Generation zu einem leeren Feld. |

Jeder Simulationsschritt liest aus `lastCell` und schreibt nach `cell`. Erst danach wird die fertige Generation kopiert. Dadurch wirken sich Zustandsänderungen nicht bereits innerhalb desselben Schritts auf weitere Zellen aus.

## Lokal ausführen

Voraussetzungen: JDK 17 oder neuer und Maven 3.9 oder neuer.

```bash
mvn clean package
java -jar target/waldbrand-simulator-1.0.0.jar
```

Die Anwendung öffnet ein Swing-Fenster und gibt zusätzlich eine farbige Darstellung in Terminals aus, die ANSI-Escapesequenzen unterstützen.

## Tests

```bash
mvn test
```

Die automatisierten Regressionstests prüfen die Rastergröße, die Validierung der Dimensionen sowie einen deterministischen Entzündungs- und Löschzyklus. Die CI führt dieselben Tests im Headless-Modus aus.

Die ursprünglichen Testquellen von 2021 liegen weiterhin unter `archive/legacy-tests/`. Sie dokumentieren die damalige Testarbeit, enthalten jedoch teilweise manuelle GUI-Prüfungen oder hängen von privaten Implementierungsdetails ab. Deshalb sind sie nicht Teil des heutigen automatisierten Builds.

## Dokumentation

- [Benutzerhandbuch](docs/Benutzerhandbuch.pdf)
- [Bereinigtes Pflichtenheft](docs/Pflichtenheft-sanitized.pdf)
- [Klassendiagramm](docs/class-diagram.png)
- [Objektdiagramm](docs/object-diagram.png)
- [Sequenzdiagramm](docs/sequence-diagram.png)
- [Historischer Eclipse-JAR-Export](dist/JavaSoft-original.jar)

![Bedienelemente der Simulation](docs/simulation-controls.png)

## Hinweise zur Aufbereitung

Für die Portfoliofassung wurden bewusst nur wenige Änderungen vorgenommen:

- Konvertierung der Java-Quellen von Windows-1252 nach UTF-8
- Überführung in die übliche Maven-Verzeichnisstruktur
- reproduzierbarer Build mit Java 17 und GitHub Actions
- deterministische Regressionstests mit JUnit 5
- Korrektur des historischen Zuweisungsfehlers in `setdimensionY`
- Validierung positiver Rasterdimensionen
- separate Aufbewahrung der historischen Tests und des früheren Eclipse-JAR-Exports
- Entfernung veralteter Hochschul-E-Mail-Adressen aus dem veröffentlichten Pflichtenheft

Entwurf und Verhalten der Simulation entsprechen ansonsten weiterhin dem ursprünglichen Studienprojekt.

Das historische JAR bleibt als Archivstand eines früheren Prototyps erhalten. Es enthält keine deklarierte `Main-Class`; zum Ausführen der aufbereiteten Anwendung dient das oben beschriebene, mit Maven erzeugte JAR.

## Projektkontext

Das Projekt entstand als Gruppenarbeit von vier Personen. Die ursprüngliche Projektdokumentation enthält weitere historische Angaben zum Projektkontext.

Für das Repository wird keine Open-Source-Lizenz beansprucht; es dient als archivierte Arbeitsprobe im Portfolio.
