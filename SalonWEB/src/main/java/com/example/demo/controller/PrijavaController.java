package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.PrijavaDTO;
import com.example.demo.dto.RegistracijaDTO;
import com.example.demo.repository.KorisnikRepository;
import com.example.demo.repository.UlogaRepository;
import com.example.demo.security.CustomUserDetails;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import model.Korisnik;
import model.Uloga;

@Controller
@RequestMapping(value = "/auth")
public class PrijavaController {

	@Autowired
	UlogaRepository ur;
	
	@Autowired
	KorisnikRepository kr;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@ModelAttribute
	public void getUloge (Model model) {
		List<Uloga> uloge = ur.findAll();
		model.addAttribute("uloge", uloge);
	}
	
	@GetMapping("/prijaviSeLink")
	public String prijaviSeLink (Model model) {
//		PrijavaDTO prijavaDTO = new PrijavaDTO();
//	    model.addAttribute("prijavaDTO", prijavaDTO);
	    return "stranice/prijava";
	}
	
	@GetMapping("/registracijaKorisnik")
	public String registrujSeLink (Model model) {
	    RegistracijaDTO registracijaDTO = new RegistracijaDTO(); 
	    model.addAttribute("registracijaDTO", registracijaDTO); 
	    return "stranice/registracija";
	}
	
	@GetMapping("/prijava")
    public String obradiPrijavu(
    		HttpSession session, HttpServletRequest request) {

//		System.out.println("RADI NESTO");
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	      Korisnik k = ((CustomUserDetails) authentication.getPrincipal()).getK();
	      request.getSession().setAttribute("ulogovaniKorisnik", k);
	     
      if (k.getUloga().getNazivUloge().equalsIgnoreCase(("ZAPOSLENI"))) {
          return "stranice/zaposlen";
      } else if (k.getUloga().getNazivUloge().equalsIgnoreCase(("KORISNIK"))) {
          return "stranice/korisnik";
      } else {
          return "stranice/prijava";
      }
        
    }
	
	
	
	@GetMapping("/home")
    public String getPocetnaUlogovan(HttpServletRequest request) {
		System.out.println("BIO JE");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Korisnik k = ((CustomUserDetails) authentication.getPrincipal()).getK();
        request.getSession().setAttribute("ulogovaniKorisnik", k);

        
        if (k.getUloga().getNazivUloge().equals(("Zaposleni").toUpperCase())) {
            return "stranice/zaposlen";
        } else if (k.getUloga().getNazivUloge().equals(("Korisnik"))) {
            return "stranice/korisnik";
        } else {
        	return "redirect:/stranice/prijava";
        }
    }
	
	@PostMapping("/registruj") 
	public String registruj(@Valid @ModelAttribute("registracijaDTO") RegistracijaDTO dto, 
	                        BindingResult result, 
	                        Model model) {
		
        if (result.hasErrors()) {
        	model.addAttribute("poruka", "Greska prilikom registracije.");
			model.addAttribute("errors", result.getAllErrors());
            return "stranice/registracija";
        }

        if (!dto.getLozinka().equals(dto.getPotvrdaLozinke())) {
            model.addAttribute("lozinkaGreska", "Lozinke se ne podudaraju!");
            dto.setLozinka(null);
            dto.setPotvrdaLozinke(null);
            return "stranice/registracija";
        }
        
        if (kr.findByKorisnickoIme(dto.getKorisnickoIme()) != null) {
             model.addAttribute("korisnickoImeZauzeto", "Korisnicko ime je vec zauzeto.");
             return "stranice/registracija";
        }
        
        if (kr.findByEmail(dto.getEmail()) != null) {
            model.addAttribute("emailGreska", "E-mail adresa je već registrovana.");
            return "stranice/registracija";
        }
        
        Korisnik noviKorisnik = new Korisnik();
        noviKorisnik.setIme(dto.getIme());
        noviKorisnik.setPrezime(dto.getPrezime());
        noviKorisnik.setEmail(dto.getEmail());
        noviKorisnik.setKorisnickoIme(dto.getKorisnickoIme());
        
		noviKorisnik.setLozinka(passwordEncoder.encode(dto.getLozinka()));
        
        Uloga ulogaKorisnik = ur.findByNazivUloge("korisnik");
        
        noviKorisnik.setUloga(ulogaKorisnik);
		
		kr.save(noviKorisnik);
		
		model.addAttribute("registracijaUspeh", "Uspesno ste se registrovali! Sada se mozete prijaviti.");
		    
		return "stranice/prijava";
	}
	
	@GetMapping("/odjava")
	public String odjaviSe(HttpSession session) {
	    session.invalidate(); 
	    return "redirect:/auth/prijaviSeLink"; 
	}
}
