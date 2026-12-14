# Java-Übungen: Switch & Schaltjahre

Dieses Lernprojekt entstand beim Durcharbeiten eines Java-Kurses. Es zeigt meine Übungen zu Bedingungen, Methoden sowie klassischen und modernen `switch`-Anweisungen.

## Was der Code zeigt

- Eingaben mit `if`-Bedingungen prüfen.
- Klassische `switch`-Anweisungen mit `case` und `break` verwenden.
- Moderne Switch-Ausdrücke mit `->` und `yield` einsetzen.
- Berechnungen in wiederverwendbare Methoden aufteilen.
- Schaltjahre und Monatslängen bestimmen.

## Enthaltene Übungen

| Datei | Inhalt |
| --- | --- |
| `Challange.java` | Schaltjahre prüfen und die Anzahl der Tage eines Monats berechnen |
| `switchChallange.java` | Zahlen von 0 bis 6 in Wochentage übersetzen, mit Switch und If/Else |
| `switchStatementAdvanced.java` | Moderne Switch-Syntax und Zuordnung von Monaten zu Quartalen |
| `switchStatementCasual.java` | Klassische Switch-Syntax mit zusammengefassten Fällen und Break |

Die Schreibweise der Klassen entspricht dem ursprünglichen Übungsstand.

## Beispiel: Monatslänge

```java
isLeapYear(2000);          // true
isLeapYear(1999);          // false
getDaysInMonth(2, 2020);   // 29
getDaysInMonth(2, 2018);   // 28
getDaysInMonth(-1, 2020);  // -1
```

Für die Jahresprüfung gilt der Bereich 1 bis 9999. Ungültige Eingaben liefern bei `isLeapYear` den Wert `false` und bei `getDaysInMonth` den Wert `-1`.

## Starten

Voraussetzung: JDK 17. Die Quelldateien wurden mit Java 17 erfolgreich kompiliert.

Im Projektordner:

```sh
javac -d out src/com/company/*.java
java -cp out com.company.Challange
```

Weitere Beispiele lassen sich so starten:

```sh
java -cp out com.company.switchChallange
java -cp out com.company.switchStatementAdvanced
java -cp out com.company.switchStatementCasual
```

Alternativ das Projekt in IntelliJ IDEA öffnen, JDK 17 auswählen und die jeweilige `main`-Methode ausführen.

## Projektstand

Dies ist eine Sammlung von Grundlagenübungen mit Konsolenausgabe. Automatisierte Tests sind bisher nicht enthalten.
