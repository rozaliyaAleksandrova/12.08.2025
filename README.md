## Abnahmegespräch inkl. Live Bearbeitung 

### Aufgabestellung:

1.  Schreiben Sie eine JUnit 5 Testklasse, die zwei sinnvolle Fälle testet:

-  Eine gültige Adresse: *user@example.com*

-  Eine ungültige Adresse:* userexample.org*

2.  Erstellen Sie einen Branch bugfix/email-validation, führen Sie mvn test aus und committen Sie den Testfall.

### Anfangspunkt

```
public class EmailValidator {
    public static boolean isValid(String email) {
        return email.contains("@") && email.endsWith(".com");

    }
}
```


