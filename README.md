# Ughklirn.LoggerLogging

## Kurzbeschreibung
Dieses Projekt ist eine eigene Logging-Bibliothek in Java 11. Die Idee ist, ein vereinfachtes Framework in Richtung log4j nachzubauen, um die typischen Konzepte selbst zu implementieren und zu verstehen.

Die Struktur ist im MVC-Stil aufgebaut:
- `model`: Datenklassen wie `LogEvent`, `LogLevel`, Messages, Marker, Konfigurationsmodelle
- `view`: Ausgabeebene mit `Appender`, `Layout`, `Filter`
- `controller`: Steuerung mit `LogManager`, `LoggerContext`, `Logger`

Aktueller Fokus bei der API: kurze Namen und direkter Einstieg.

## Ziel des Projekts
- Logging für normale Java-Anwendungen
- Detailliertes Logging (inkl. MDC/NDC)
- Nutzung auch in Webanwendungen (Servlet-Umfeld)
- Erweiterbarkeit über viele Interfaces

## Umgesetzter Stand
- Levels: `TRACE`, `DEBUG`, `INFO`, `WARN`, `ERROR`, `FATAL`
- Logger-API mit verschiedenen Overloads (String, Parameter, Throwable, Supplier)
- Appender:
- `ConsoleAppender`
- `FileAppender`
- `MemoryAppender`
- Layouts:
- `PatternLayout`
- `JsonLayout`
- Filter:
- `ThresholdFilter`
- `MarkerFilter`
- `AcceptAllFilter`
- `DenyAllFilter`
- Context Logging:
- `MDC` (Map-Kontext)
- `NDC` (Stack-Kontext)
- Web:
- `HttpLogFilter` (HTTP Request Start/Ende, Dauer, Status)
- `WebLogListener` (Initialisierung im Servlet-Kontext)
- Bridges:
- JUL (`java.util.logging`) über `JulBridgeHandler`
- SLF4J-Adapter über `Slf4jLoggerAdapter`

## Schnellstart

Einfachster Weg:

```java
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.simple.Logs;

public class App {
    public static void main(String[] args) {
        Logs.init(LogLevel.INFO);
        Logs.get(App.class).info("App gestartet");
    }
}
```

Etwas ausführlicher:

```java
import org.ughklirn.loggerlogging.config.Setup;
import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.controller.Logger;
import org.ughklirn.loggerlogging.model.LogLevel;

public class App {
    public static void main(String[] args) {
        Setup.defaults(LogLevel.INFO);

        Logger log = LogManager.getLogger(App.class);
        log.info("App gestartet");
        log.debug("Wert: {}", 42);
        log.error("Fehler", new RuntimeException("Test"));
    }
}
```

Optional mit direkter Simple-Konfiguration:

```java
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.simple.LogConfig;

LogConfig.create()
    .level(LogLevel.DEBUG)
    .logger("com.example.service", LogLevel.TRACE, false)
    .apply();
```

## Beispiel: Detailliertes Logging mit MDC/NDC

```java
import org.ughklirn.loggerlogging.context.MDC;
import org.ughklirn.loggerlogging.context.NDC;

MDC.put("request.id", "req-123");
NDC.push("checkout");

logger.info("Bestellung {} verarbeitet", orderId);

NDC.pop();
MDC.clear();
```

Pattern-Beispiel:

```text
%d [%t] %-5p %c %X{request.id} %x - %m%n
```

## Web-Integration (Servlet)

`web.xml` Beispiel:

```xml
<listener>
  <listener-class>org.ughklirn.loggerlogging.web.WebLogListener</listener-class>
</listener>

<context-param>
  <param-name>loggerlogging.config</param-name>
  <param-value>loggerlogging.properties</param-value>
</context-param>

<filter>
  <filter-name>requestLoggingFilter</filter-name>
  <filter-class>org.ughklirn.loggerlogging.web.HttpLogFilter</filter-class>
</filter>

<filter-mapping>
  <filter-name>requestLoggingFilter</filter-name>
  <url-pattern>/*</url-pattern>
</filter-mapping>
```

## Properties-Konfiguration

Laden aus Classpath:

```java
import org.ughklirn.loggerlogging.config.Setup;
import org.ughklirn.loggerlogging.model.config.ConfigurationSource;

Setup.properties(
    ConfigurationSource.fromResource("loggerlogging.properties")
);
```

Beispiel-Datei `loggerlogging.properties`:

```properties
root.level=INFO
logger.com.example.level=DEBUG
logger.com.example.additivity=true
logger.com.example.web.level=TRACE
logger.com.example.web.additivity=false
```

## Build und Tests

```bash
./gradlew clean build
```

Explizit mit Temurin 11 (empfohlen für dieses Projekt):

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 11)
java -version
./gradlew clean test
./gradlew clean build
```

## Bekannte Grenzen
- Noch keine asynchronen Appender mit Queue/Backpressure
- Noch keine Rolling-Strategien für Logdateien
- Keine XML/YAML-Konfiguration wie bei großen Frameworks
- SLF4J aktuell als Adapter, nicht als vollständige Binding-Implementierung

## Migration (Alt -> Neu)
- `LoggingConfigurationBuilder` -> `ConfigBuilder`
- `LoggingConfigurator` -> `Setup`
- `PropertiesConfigurationLoader` -> `PropertiesLoader`
- `RequestLoggingFilter` -> `HttpLogFilter`
- `LoggerContextListener` -> `WebLogListener`
- `SimpleLog` -> `Logs`
- `SimpleConfig` -> `LogConfig`

Hinweis: Die alten Klassen sind noch vorhanden, aber als `@Deprecated` markiert.

## Nächste sinnvolle Schritte
1. Rolling File Appender (size/time based)
2. Async Appender
3. Konfigurationsparser für XML/JSON
4. Mehr Tests für Randfälle (Fehlerszenarien, Parallelität)
