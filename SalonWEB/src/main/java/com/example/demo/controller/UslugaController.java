package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.UslugaDTO;
import com.example.demo.service.UslugaService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import model.Usluga;

@Controller
@RequestMapping("/uslugaController/")
public class UslugaController {
	
	@Autowired
	UslugaService service;

	@GetMapping("/cenovnik")
	public String getCenovnik (HttpServletRequest request) {
		request.setAttribute("usluge", service.getUsluge());
		return "stranice/pregledUsluga";
	}
	
	
	
	
	@GetMapping("/vracanjeUsluga")
	public List<Usluga> vratiSveUsluge (Model model) {
		List<Usluga> usluge = service.getUsluge();
        return usluge;
	}
	
	
	    
	
    @GetMapping("/nova")
    public String prikazTabele (Model model) {
    	model.addAttribute("uslugaDTO", new UslugaDTO());
        List<Usluga> usluge = vratiSveUsluge (model); 
        model.addAttribute("usluge", usluge);
        return "stranice/unosUsluge"; 
    }
	
	@PostMapping("/sacuvaj")
	public String sacuvajUslugu (@Valid @ModelAttribute("uslugaDTO") UslugaDTO uslugaDTO,
									BindingResult result, Model model) {
        if (result.hasErrors()) {
//            model.addAttribute("poruka", "Greska prilikom dodavanja usluge.");
            model.addAttribute("usluge", vratiSveUsluge(model));
            model.addAttribute("errors", result.getAllErrors());
            return "stranice/unosUsluge"; 
        }

        Integer idUsluge = service.saveUsluga(uslugaDTO);
        
        if (idUsluge == -1) {
            model.addAttribute("poruka", "Greska pri čuvanju usluge u bazi.");
        }
        else {
            model.addAttribute("poruka", "Usluga " + uslugaDTO.getNaziv() + " uspesno dodata! ID: " + idUsluge);
        }
        List<Usluga> usluge = vratiSveUsluge (model); 
        model.addAttribute("usluge", usluge);
        
        model.addAttribute("uslugaDTO", new UslugaDTO());
        
        return "stranice/unosUsluge";
	}
	
	@PostMapping("/izmeniCenu")
    public String izmeniCenuUsluge(@RequestParam("id") Integer uslugaId,
                                    @RequestParam("cena") Double novaCena,
                                    Model model) {
       
        try {
            service.updateCenaUsluge(uslugaId, novaCena); 
            model.addAttribute("porukaUspeh", "Cena usluge (ID: " + uslugaId + ") uspesno azurirana na " + novaCena + " RSD");
        } catch (Exception e) {
        	model.addAttribute("porukaGreska", "Doslo je do greske pri azuriranju cene: " + e.getMessage());
        }
    
        model.addAttribute("usluge", vratiSveUsluge(model));
        return "stranice/unosUsluge"; 
    }
	
	@PostMapping("/izmeniOpis")
	public String izmeniOpis(@RequestParam Integer id, @RequestParam String opis, Model model) {
	    try {
	        service.izmeniOpis(id, opis);
	        model.addAttribute("porukaUspeh", "Opis usluge uspesno izmenjen!");
	    } catch (Exception e) {
	        model.addAttribute("porukaGreska", "Greska prilikom izmene opisa: " + e.getMessage());
	    }
	    model.addAttribute("usluge", vratiSveUsluge(model));
        return "stranice/unosUsluge"; 
	}
	
}
