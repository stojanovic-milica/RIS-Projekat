package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import model.Termin;
import model.Korisnik;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Autowired
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void posaljiPotvrduTermina(Termin termin) {
        Korisnik klijent = termin.getKorisnik1();
        
        SimpleMailMessage message = new SimpleMailMessage();
        
        message.setTo(klijent.getEmail()); 
        
        message.setSubject("Potvrda zakazanog termina - Salon Lepote");
        
        String teloPoruke = String.format(
            "Postovani/a %s %s,\n\n" +
            "Zelimo da Vas obavestimo da je Vas termin uspešno POTVRDJEN!\n\n" +
            "Detalji termina:\n" +
            "  Usluga: %s\n" +
            "  Datum: %s\n" +
            "  Vreme: %s:00\n" +
            "  Zaposleni: %s %s\n\n" +
            "Radujemo se Vasem dolasku!",
            klijent.getIme(), 
            klijent.getPrezime(),
            termin.getUsluga().getNaziv(),
            termin.getDatum().toString(),
            termin.getSat(),
            termin.getKorisnik2().getIme(),
            termin.getKorisnik2().getPrezime()
        );
        
        message.setText(teloPoruke);

        try {
            mailSender.send(message);
            System.out.println("Mail za potvrdu poslat klijentu: " + klijent.getEmail());
        } catch (Exception e) {
            System.err.println("GRESKA PRI SLANJU MAILA: " + e.getMessage());
        }
    }
}