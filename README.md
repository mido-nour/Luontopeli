# Luontopeli

Luontopeli on Android-sovellus luonnon tutkimiseen ja retkien seurantaan. 
project on toteutta kurssin 1-6 viikot. 
Sovelluksella voi seurata kuljettua reittiä, laskea askeleita ja tunnistaa kasveja tekoälyn avulla.
---

## Mitä sovellus tekee?

- **GPS-seuranta**  
  Näyttää sijainnin kartalla ja piirtää kuljetun reitin.

- **Askelmittari**  
  Laskee askeleet ja kuljetun matkan sensorien avulla.

- **AI-tunnistus**  
  Tunnistaa kasveja ja luontokohteita suoraan kamerakuvasta.

- **Löytöarkisto**  
  Tallentaa havainnot kuvineen ja tietoineen paikalliseen tietokantaan.
---

## Screenshots
Sovelluksesta on kuvakaappauksia lyöty filessa images
---

## Käytetyt teknologiat

- **Jetpack Compose & Material 3**  
  Moderni ja selkeä käyttöliittymä

- **CameraX & ML Kit**  
  Kameran hallinta ja tekoälypohjainen kuvantunnistus

- **osmdroid (OpenStreetMap)**  
  Kartat ja reitin piirtäminen

- **Room Database**  
  Havaintojen tallentaminen laitteen muistiin

- **Hilt**  
  Riippuvuuksien injektio (Dependency Injection)

- **Coil**  
  Kuvien lataaminen ja näyttäminen
---

## Lisäominaisuudet

- **Havainnot kartalla (Markers)**
  Sovellus lisää kartalle merkin jokaisesta tallennetusta havainnosta oikeaan sijaintiin.
- **Havaintojen poistaminen (Delete)**   
  Sovelluksessa on mahdollisuus poistaa tallennettuja havaintoja.
---

## Käynnistäminen

1. Avaa projekti Android Studiossa
2. Suorita Gradle Sync
3. Käynnistä sovellus laitteella tai emulaattorilla (API 26+)
4. Hyväksy kamera- ja sijaintiluvat


