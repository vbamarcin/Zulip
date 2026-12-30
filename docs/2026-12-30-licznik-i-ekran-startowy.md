# v1.8.1: licznik nieodczytanych i ekran startowy

## Przyczyny błędu licznika
- Ekran „Wszystkie” nie oznaczał wiadomości jako przeczytanych.
- Wiadomości przeczytane na innym urządzeniu zostawały lokalnie nieprzeczytane (synchronizacja obejmowała 200 najnowszych).
- W temacie kanału aplikacja oznaczała tylko 40 ostatnich.

## Zmiany
- „Wszystkie”: wiadomość widoczna przez 0,7 s zostaje oznaczona jako przeczytana.
- Przy starcie i powrocie aplikacja uzgadnia stan z serwerem (`is:unread`, do 1000 wiadomości).
- Aplikacja startuje na „Wszystkie”.
- Błąd sieci przy oznaczaniu nie zamyka aplikacji.

## Wydanie
- Wydanie ma nowy klucz podpisu. Poprzednią wersję trzeba raz odinstalować.
- Tag `v*` uruchamia `.github/workflows/release.yml`, który dodaje wpis w Releases z APK z katalogu `releases/`.

## Sprawdzenie
- Testy jednostkowe: 2 z 2. `assembleRelease` zbudował podpisany APK.
- Bez testu na telefonie i emulatorze.
