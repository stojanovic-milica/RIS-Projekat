# RIS Projekat - Salon Web Application

Ovaj projekat predstavlja informacioni sistem za upravljanje salonima, razvijen kao monolitna aplikacija sa fokusom na rad sa bazom podataka, poslovnu logiku i korisničko iskustvo.

### Tehnologije i Arhitektura
Sistem je izgrađen korišćenjem **Java tehnologija** i prati višeslojnu strukturu:
* **JPA (Jakarta Persistence):** Korišćen za perzistenciju podataka i mapiranje entiteta.
* **Arhitektura:** Kod je organizovan kroz Controller, Service i Repository slojeve radi jasnog razdvajanja odgovornosti.
* **Sigurnost:** Implementirana je kontrola pristupa na osnovu uloga (Klijent / Zaposleni).

### Ključne funkcionalnosti po ulogama

#### Klijent:
* **Cenovnik i usluge:** Pregled svih dostupnih usluga sa aktuelnim cenama.
* **Upravljanje terminima:** Zakazivanje termina i dobijanje potvrde putem mejla nakon odobrenja od strane zaposlenog.
* **Edukacije:** Pregled dostupnih edukacija, prijava na iste i uvid u istoriju sopstvenih edukacija.
* **Sertifikati:** Mogućnost preuzimanja sertifikata nakon uspešno završene edukacije.
* **Recenzije:** Ocenjivanje rada salona uz ostavljanje komentara.

#### Zaposleni:
* **Upravljanje ponudom:** Dodavanje novih usluga i ažuriranje postojećih u sistemu.
* **Organizacija edukacija:** Kreiranje i otkazivanje edukativnih programa.
* **Upravljanje terminima:** Pregled zahteva klijenata, prihvatanje termina i automatsko obaveštavanje korisnika putem mejla.
* **Evidencija:** Praćenje popunjenosti edukacija i statusa svih zakazanih termina.
