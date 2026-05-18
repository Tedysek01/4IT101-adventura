============================================================
  NOC NA ŽIŽKOVĚ
  Textová adventura - semestrální práce 4IT101
============================================================

POPIS PROGRAMU
--------------
Jednoduchá textová adventura. Hra se odehrává na Žižkově,
hráč se snaží dostat z baru U Vystřelenýho Oka domů přes
12 prostorů noční Prahy. Cestou musí posbírat předměty,
mluvit s NPC postavami, vyhnout se kamarádovi v hospodě
a u dveří bytu použít klíče.

AUTOR
-----
Tadeáš Raška (rast03@vse.cz)

VERZE
-----
1.0 (LS 2025/2026)

JAK SPUSTIT
-----------
Interaktivně:
    java -jar adventura.jar

Automaticky ze souboru s příkazy:
    java -jar adventura.jar hra.txt

OBSAH PROJEKTU
--------------
src/                zdrojové kódy hry
tests/              JUnit 5 testy
pom.xml             Maven konfigurace
hra.txt             ukázkový soubor s příkazy (výherní cesta)
zadani.docx         zadání hry (popis, mapa, příkazy, walkthrough)
prirucka.docx       uživatelská příručka

POZNÁMKY
--------
- Hra běží v terminálu, vstup se zadává přes klávesnici.
- Při automatickém hraní vznikne navíc soubor vystup.txt
  s úplným logem průběhu.
- Domácí úkol 11. týdne (5 vlastních příkazů) i 12. týdne
  (dědičnost + návrhové vzory) jsou v kódu označeny komentáři
  "=== DOMÁCÍ ÚKOL TÝDEN X: ... ===".

KONTAKT
-------
V případě problému: tadeas@raska.eu
