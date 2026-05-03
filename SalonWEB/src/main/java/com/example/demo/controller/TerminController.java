package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.TerminDTO;
import com.example.demo.service.EmailService;
import com.example.demo.service.TerminService;
import com.example.demo.service.UslugaService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import model.Korisnik;
import model.StatusTermina;
import model.Termin;
import model.Usluga;

@Controller
@RequestMapping("/terminController/")
public class TerminController { 
	
    @Autowired
    private TerminService terminService;
    
    @Autowired
    private UslugaService uslugaService;
    
    @Autowired
    private EmailService emailService;
    
    
    @GetMapping("/zakazi")
    public String prikaziFormuZaZakazivanje(Model model, HttpSession session) {
        
        Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
        
        if (ulogovaniKlijent == null || !ulogovaniKlijent.getUloga().getNazivUloge().equalsIgnoreCase("korisnik")) {
            return "redirect:/auth/prijaviSeLink"; 
        }

        model.addAttribute("terminDTO", new TerminDTO());
        
        List<Usluga> sveUsluge = uslugaService.getUsluge();
        model.addAttribute("usluge", sveUsluge); 
        
        return "stranice/zakazivanjeTermina"; 
    }
    
    @PostMapping("/sacuvaj")
    public String sacuvajTermin(@Valid @ModelAttribute("terminDTO") TerminDTO dto, BindingResult result, Model model, HttpSession session) {
    		
        Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
        
        if (ulogovaniKlijent == null) {
            return "redirect:/auth/prijaviSeLink";
        }
        
        if (result.hasErrors()) {
            model.addAttribute("usluge", uslugaService.getUsluge()); 
//            model.addAttribute("errors", result.getAllErrors());
            
            return "stranice/zakazivanjeTermina"; 
        }
        
        LocalDate izabraniDatum = dto.getDatum();
        if (izabraniDatum.isBefore(LocalDate.now())) {
             result.rejectValue("datum", "datum.invalid", "Datum ne može biti u prošlosti.");
             model.addAttribute("errors", result.getAllErrors());
             return "stranice/zakazivanjeTermina";
        }
        
        Termin novi = new Termin();
        novi.setKorisnik1(ulogovaniKlijent);
        novi.setDatum(izabraniDatum);
        novi.setSat(dto.getSat());
        Usluga usluga = uslugaService.findUslugaById(dto.getUslugaId());
        novi.setUsluga(usluga);
        novi.setStatus(StatusTermina.CEKA_POTVRDU);
        
        try {
            Termin termin = terminService.save(novi);
            
            if (termin != null) {
            	model.addAttribute("poruka", "Termin je uspešno zakazan. Molimo sačekajte potvrdu zaposlenog.");
            	model.addAttribute("usluge", uslugaService.getUsluge());
            }
            else {
            	model.addAttribute("poruka", "Greška prilikom zakazivanja.");
            	model.addAttribute("usluge", uslugaService.getUsluge());
            }
            return "stranice/zakazivanjeTermina"; 
        } catch (Exception e) {
            model.addAttribute("poruka", "Greška prilikom zakazivanja: " + e.getMessage());
            model.addAttribute("usluge", uslugaService.getUsluge());
            return "stranice/zakazivanjeTermina";
        }
    }
    
    @GetMapping("/mojiTermini")
    public String prikaziMojeTermine(Model model, HttpSession session) {
        Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
        
        if (ulogovaniKlijent == null || !ulogovaniKlijent.getUloga().getNazivUloge().equalsIgnoreCase("korisnik")) {
            return "redirect:/auth/prijaviSeLink"; 
        }

        List<Termin> mojiTermini = terminService.getTerminByKlijent(ulogovaniKlijent);
        
        model.addAttribute("termini", mojiTermini);
     
        
        return "stranice/pregledTermina";
    }
    
    @GetMapping("/otkazi")
    public String otkaziTermin(@RequestParam("id") Integer terminId, Model model, 
                                 HttpSession session) {
        
        Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
        
        if (ulogovaniKlijent == null || !ulogovaniKlijent.getUloga().getNazivUloge().equalsIgnoreCase("korisnik")) {
            return "redirect:/auth/prijaviSeLink"; 
        }

        boolean uspeh = terminService.otkaziTermin(terminId, ulogovaniKlijent);
        List<Termin> mojiTermini = terminService.getTerminByKlijent(ulogovaniKlijent);
        
        model.addAttribute("termini", mojiTermini);
        
        if (uspeh) {
            model.addAttribute("poruka", "Termin je uspesno otkazan.");
        } 
        else {
        	model.addAttribute("poruka", "Greska: Termin nije pronadjen ili se ne može otkazati.");
        }
        
        return "stranice/pregledTermina";
    }
    
    
    
    
    
    
    
	 @GetMapping("/nepotvrdjeni")
	 public String prikaziNepotvrdjeneTermine(Model model, HttpSession session) {
	     
		 Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
	     
	     if (ulogovaniKlijent == null || !ulogovaniKlijent.getUloga().getNazivUloge().equalsIgnoreCase("zaposleni")) {
	         return "redirect:/auth/prijaviSeLink"; 
	     }
		 
	     StatusTermina st = StatusTermina.CEKA_POTVRDU;
	     List<Termin> termini = terminService.getNepotvrdjeniTermini(st);
	     
	     model.addAttribute("terminiZaPotvrdu", termini);
	     
	     return "stranice/potvrdaTermina";
	 }
	 
	 @Transactional
	 @PostMapping("/prihvati")
	    public String prihvatiTermin(@RequestParam("idTermina") int idTermina, 
	    						Model model,
	                                  HttpSession session) {

		 	Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
		     
		     if (ulogovaniKlijent == null || !ulogovaniKlijent.getUloga().getNazivUloge().equalsIgnoreCase("zaposleni")) {
		         return "redirect:/auth/prijaviSeLink"; 
		     }

	        try {
	            Optional<Termin> terminOptional = terminService.findById(idTermina);

	            if (!terminOptional.isPresent()) { 
	            	 model.addAttribute("poruka", "Greska: Termin nije pronadjen.");
	                 return "redirect:/terminController/nepotvrdjeni";
	            }
	            
	            Termin terminZaAzuriranje = terminOptional.get();
	            Korisnik ulogovaniZaposleni = (Korisnik) session.getAttribute("ulogovaniKorisnik");

	            terminZaAzuriranje.setStatus(StatusTermina.POTVRDJEN);
	            terminZaAzuriranje.setKorisnik2(ulogovaniZaposleni);
	            
	            Termin azuriraniTermin = terminService.save(terminZaAzuriranje);

	            //
	            emailService.posaljiPotvrduTermina(azuriraniTermin);
	            
	            StatusTermina st = StatusTermina.CEKA_POTVRDU;
	            List<Termin> termini = terminService.getNepotvrdjeniTermini(st);
	            model.addAttribute("terminiZaPotvrdu", termini);
	            
	            model.addAttribute("poruka", "Termin je uspesno potvrdjen i poslat je email klijentu!");
	            
	        } catch (Exception e) {
	            model.addAttribute("poruka", "Doslo je do greske prilikom prihvatanja termina: " + e.getMessage());
	        }

	        return "stranice/potvrdaTermina";
	    }
}