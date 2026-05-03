package com.example.demo.controller;

import java.io.OutputStream;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.EdukacijaDTO;
import com.example.demo.service.EdukacijaService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import model.Edukacija;
import model.Korisnik;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;

@Controller
@RequestMapping("/edukacijaController/")
public class EdukacijaController {
	
	@Autowired
	EdukacijaService edukacijaService;
	
	
	
	@GetMapping("/pregledEdukacija")
	public String pregledEdukacijeAfter (Model model, HttpSession session) {
		List<Edukacija> edukacije = edukacijaService.getEdukacijeAfter();
        model.addAttribute("edukacije", edukacije);
        
		return "stranice/pregledEdukacija";
	}
	
	
	
	
	@GetMapping("/novaZakazivanje")
    public String prikaziListuEdukacija(Model model, HttpSession session) {
        Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
        
        if (ulogovaniKlijent == null) {
            return "redirect:/auth/prijaviSeLink"; 
        }
        
        ucitajEdukacije(model, ulogovaniKlijent);
        return "stranice/zakazivanjeEdukacije";
    }
	
	private void ucitajEdukacije(Model model, Korisnik ulogovaniKlijent) {
		List<Edukacija> svePrijavljeneEdukacije = edukacijaService.getPrijavljeneEdukacije(ulogovaniKlijent);
		
        List<Edukacija> noveDostupne = edukacijaService.getDostupneEdukacijeZaPrijavu(ulogovaniKlijent);
        model.addAttribute("noveDostupne", noveDostupne);
        
        LocalDate sada = LocalDate.now();
        
        List<Edukacija> mojeZavrsene = svePrijavljeneEdukacije.stream()
        				.filter(e -> e.getDatum().isBefore(sada))
        				.collect(Collectors.toList());
        model.addAttribute("mojeZavrsene", mojeZavrsene);
        
        List<Edukacija> mojeNezavrsene = svePrijavljeneEdukacije.stream()
        				.filter(e -> !e.getDatum().isBefore(sada))
        				.collect(Collectors.toList());
        model.addAttribute("mojeNezavrsene", mojeNezavrsene);
        
        List<Map<String, Object>> statistikaZarade = edukacijaService.getStatistikaUkupneZarade();
        model.addAttribute("statistikaZarade", statistikaZarade);
    }

    @PostMapping("/prijavi")
    public String prijaviNaEdukaciju(@RequestParam("idEd") int idEd, 
                                     HttpSession session,
                                     Model model) {

        Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
        
        if (ulogovaniKlijent == null) {
            return "redirect:/auth/prijaviSeLink"; 
        }

        try {
            String poruka = edukacijaService.prijaviKorisnikaNaEdukaciju(idEd, ulogovaniKlijent);

            if (poruka.startsWith("Uspešno")) {
                model.addAttribute("uspehPoruka", poruka);
            } else {
                model.addAttribute("greskaPoruka", poruka);
            }

        } catch (Exception e) {
            model.addAttribute("greskaPoruka", "Došlo je do sistemske greške: " + e.getMessage());
        }

        ucitajEdukacije(model, ulogovaniKlijent); 
        return "stranice/zakazivanjeEdukacije";
    }
	
    @GetMapping("/getSertifikat/{id}") 
    public void getSertifikat(@PathVariable("id") Integer edukacijaId, 
                              HttpSession session,
                              HttpServletResponse response) {
        
        Korisnik ulogovaniKlijent = (Korisnik) session.getAttribute("ulogovaniKorisnik");
        
        if (ulogovaniKlijent == null) {
            return; 
        }

        try {
            JasperPrint jasperReport = edukacijaService.kreirajSertifikat(edukacijaId, ulogovaniKlijent); 

            response.setContentType("application/x-download");
            String fileName = "Sertifikat_Edukacija_" + edukacijaId + "_" + ulogovaniKlijent.getPrezime() + ".pdf";
            response.addHeader("Content-disposition", "attachment; filename=" + fileName);
            
            OutputStream out = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperReport, out);
            out.close();
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    
    
    
    
	private void dodajEdukacijeUModel(Model model) {
	    List<Edukacija> edukacije = edukacijaService.getEdukacijeAfter(); 
	    model.addAttribute("edukacije", edukacije);
	    model.addAttribute("statistikaZarade", prikaziStatistikuZarade(model));
	}
	
	@GetMapping("/novaUnos")
	public String prikazUnosaEdukacije (Model model, HttpSession session) {
		Korisnik ulogovaniKorisnik = (Korisnik) session.getAttribute("ulogovaniKorisnik");
		if (ulogovaniKorisnik == null || !"zaposleni".equalsIgnoreCase(ulogovaniKorisnik.getUloga().getNazivUloge())) {
            return "redirect:/auth/prijaviSeLink";
        }
		model.addAttribute("edukacijaDTO", new EdukacijaDTO());
		prikaziStatistikuZarade(model);
		dodajEdukacijeUModel(model);
		return "stranice/unosEdukacije";
	}
	
	@PostMapping("/sacuvaj")
	public String sacuvajEdukaciju (@Valid @ModelAttribute("edukacijaDTO") EdukacijaDTO edukacijaDTO, 
									BindingResult result, HttpSession session, Model model) {
		Korisnik ulogovaniKorisnik = (Korisnik) session.getAttribute("ulogovaniKorisnik");
        
		if (ulogovaniKorisnik == null) {
	        return "redirect:/auth/prijaviSeLink";
	    }
		
		edukacijaDTO.setZaposleniId(ulogovaniKorisnik.getId());
	    
		if (result.hasErrors()) {
//			System.out.println("greska");
			model.addAttribute("poruka", "Greska prilikom dodavanja edukacije.");
			model.addAttribute("edukacije", edukacijaService.getEdukacijeAfter());
			model.addAttribute("statistikaZarade", edukacijaService.getStatistikaUkupneZarade());
//			model.addAttribute("errors", result.getAllErrors());
			return "stranice/unosEdukacije";
		}
		
		Integer idEdukacije = edukacijaService.saveEdukacija(edukacijaDTO);
		
		if (idEdukacije == -1) {
			model.addAttribute("poruka", "Greska pri cuvanju edukacije u bazi.");
		}
		else {
			model.addAttribute("poruka", "Edukacija " + edukacijaDTO.getNaziv() + " uspesno dodata! ID: " + idEdukacije);
		}
		
		dodajEdukacijeUModel(model);
		
		model.addAttribute("edukacijaDTO", new EdukacijaDTO());
		
		return "stranice/unosEdukacije";
	}
    
    @PostMapping("/preuzmiIzvestajEdukacije")
    public void getIzvestaj(@RequestParam("edukacija") Integer id, HttpServletResponse response, Model m) { 
        try {
            JasperPrint jasperReport = edukacijaService.kreirajIzvestaj(id); 
            
            response.setContentType("application/x-download");
            response.addHeader("Content-disposition", "attachment; filename=IzvestajEdukacije_" + id + ".pdf");
            
            OutputStream out = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperReport, out);
            out.close();
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    @PostMapping("/obrisiEdukaciju/{id}")
    public String obrisiEdukaciju(@PathVariable("id") Integer edukacijaId, Model model) {

        try {
            edukacijaService.obrisiEdukaciju(edukacijaId);
            model.addAttribute("porukaUspeh", "Edukacija je uspesno obrisana zajedno sa svim prijavama.");
        } catch (Exception e) {
        	e.printStackTrace();
        	model.addAttribute("porukaGreska", "Doslo je do greske prilikom brisanja edukacije: " + e.getMessage());
        }
        
        dodajEdukacijeUModel(model);
        model.addAttribute("edukacijaDTO", new EdukacijaDTO());
        
//        return "redirect:/edukacijaController/novaUnos";
        return "stranice/unosEdukacije";
    }

//    @GetMapping("/statistikaZarade")
    public List<Map<String, Object>> prikaziStatistikuZarade(Model model) {
        
        List<Map<String, Object>> statistikaZarade = edukacijaService.getStatistikaUkupneZarade();
        model.addAttribute("statistikaZarade", statistikaZarade);
        return statistikaZarade;
        
    }
}