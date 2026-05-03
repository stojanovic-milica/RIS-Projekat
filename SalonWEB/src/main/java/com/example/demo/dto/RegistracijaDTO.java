package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegistracijaDTO {

    @NotBlank(message = "Ime je obavezno.")
    @Size(min = 2, max = 15, message = "Ime mora imati izmedju 2 i 15 karaktera.")
    private String ime;

    @NotBlank(message = "Prezime je obavezno.")
    @Size(min = 2, max = 20, message = "Prezime mora imati izmedju 2 i 20 karaktera.")
    private String prezime;

    @NotBlank(message = "E-mail je obavezan.")
    @Email(message = "E-mail format nije ispravan.")
    @Size(max = 50, message = "E-mail ne sme biti duzi od 50 karaktera.")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9]*@gmail\\.com$", 
    		message = "E-mail mora početi slovom, sme sadrzati samo slova i brojeve i mora se zavrsavati sa @gmail.com.")
    private String email;

    @NotBlank(message = "Korisnicko ime je obavezno.")
    @Size(min = 4, max = 20, message = "Korisnicko ime mora imati izmedju 4 i 20 karaktera.")
    private String korisnickoIme;

    @NotBlank(message = "Lozinka je obavezna.")
    @Size(min = 8, max = 30, message = "Lozinka mora imati izmedju 8 i 30 karaktera.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d\\W]{8,}$", 
             message = "Lozinka mora sadrzati jedno veliko slovo, jedno malo slovo i jednu cifru.")
    private String lozinka;

    @NotBlank(message = "Potvrda lozinke je obavezna.")
    @Size(min = 8, max = 30, message = "Lozinka mora imati između 8 i 30 karaktera.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d\\W]{8,}$", 
             message = "Lozinka mora sadrzati jedno veliko slovo, jedno malo slovo i jednu cifru.")
    private String potvrdaLozinke;

    
    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public String getPotvrdaLozinke() {
        return potvrdaLozinke;
    }

    public void setPotvrdaLozinke(String potvrdaLozinke) {
        this.potvrdaLozinke = potvrdaLozinke;
    }
}