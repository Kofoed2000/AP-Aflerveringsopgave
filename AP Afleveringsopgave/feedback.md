# Feedback på Dictionary implementering

Rigtig stærkt arbejde, Mikkel. Din løsning demonstrerer en dyb forståelse for, hvordan åben adressering fungerer i praksis.

## Stærke sider i din løsning

### 1. Intelligent indsættelse (Optimering)
Det er meget flot set, at du bruger `firstDeletedIndex` til at genbruge slettede pladser i `put`-metoden. Det sikrer, at din tabel ikke bliver "fyldt op" med `DELETED` markører, hvilket ellers ville gøre søgninger langsommere over tid.

### 2. Korrekt håndtering af søgestier
Du har helt styr på forskellen mellem `null` (søgestien stopper) og `DELETED` (søgestien fortsætter). Det er ofte her, de fleste fejl opstår i denne opgave, men din logik er spot-on.

### 3. God kodestil og validering
Din kode er letlæselig, følger Java-konventioner, og du har inkluderet nødvendig validering af input (null-checks) og fejlhåndtering (fuld tabel).

## Forslag til forbedringer

### 1. Hash-funktionens robusthed
Selvom `Math.abs()` virker i 99,9% af tilfældene, kan den fejle ved `Integer.MIN_VALUE`. For en helt "skudsikker" løsning, overvej:
```java
private int hash(K key) {
    return (key.hashCode() & 0x7fffffff) % table.length;
}
```

### 2. Resizing (Næste skridt)
For at gøre din Dictionary endnu mere brugbar, kunne du overveje at implementere dynamisk resizing. Når tabellen når en bestemt "load factor" (f.eks. 0.5 eller 0.7), kunne du automatisk fordoble størrelsen på arrayet og omfordele (rehash) alle elementerne.

**Konklusion:** En af de bedste implementeringer jeg har set i dette sæt. Godt gået!
