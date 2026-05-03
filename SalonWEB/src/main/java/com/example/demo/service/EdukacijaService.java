package com.example.demo.service;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.EdukacijaDTO;
import com.example.demo.repository.EdukacijaRepository;
import com.example.demo.repository.KorisnikRepository;
import com.example.demo.repository.PrijavaRepository;

import model.Edukacija;
import model.Korisnik;
import model.Prijava;
import model.PrijavaPK;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class EdukacijaService {
	
	@Autowired
	EdukacijaRepository er;
	
	@Autowired
	KorisnikRepository kr;
	
	@Autowired
	PrijavaRepository pr;
	
	public List<Edukacija> getEdukacijeAfter() {
		LocalDate danas = LocalDate.now();
		return er.findAll().stream()
        		.filter(ed -> ed.getDatum() != null && ed.getDatum().isAfter(danas))
        	.collect(Collectors.toList());
	}
	

	public List<Edukacija> getPrijavljeneEdukacije(Korisnik korisnik) {
        List<Prijava> prijave = pr.findByKorisnik(korisnik);
        
        return prijave.stream()
                      .map(Prijava::getEdukacija)
                      .collect(Collectors.toList());
    }

    
    public List<Edukacija> getDostupneEdukacijeZaPrijavu(Korisnik korisnik) {
        List<Edukacija> sveEdukacije = er.findAll();
        
        List<Edukacija> prijavljeneEdukacije = getPrijavljeneEdukacije(korisnik);
        
        LocalDate danas = LocalDate.now();
        
        return sveEdukacije.stream()
        		.filter(ed -> ed.getDatum() != null && ed.getDatum().isAfter(danas))
            .filter(ed -> !prijavljeneEdukacije.contains(ed))
            .filter(ed -> ed.getPrijavas().size() < ed.getMaxPolaznika())
            .collect(Collectors.toList());
    }
	
	public String prijaviKorisnikaNaEdukaciju(int idEd, Korisnik korisnik) {
        
        Optional<Edukacija> edOptional = er.findById(idEd);

        if (!edOptional.isPresent()) {
            return "Greška: Edukacija nije pronađena.";
        }

        Edukacija edukacija = edOptional.get();
        
        Prijava postojecaPrijava = pr.findByKorisnikAndEdukacija(korisnik, edukacija);
        
        if (postojecaPrijava != null) {
             return "Greska! Već ste prijavljeni na ovu edukaciju.";
        }

        int trenutniBrojPolaznika = edukacija.getPrijavas().size(); 

        if (trenutniBrojPolaznika >= edukacija.getMaxPolaznika()) { 
            return "Greska! Nema slobodnih mesta za ovu edukaciju.";
        }

        Prijava novaPrijava = new Prijava();
        
        PrijavaPK prijavaPK = new PrijavaPK();
        
        prijavaPK.setKlijentId(korisnik.getId()); 
        prijavaPK.setEdukacijaId(edukacija.getId());
        
        novaPrijava.setId(prijavaPK); 

        novaPrijava.setKorisnik(korisnik); 
        novaPrijava.setEdukacija(edukacija); 
        
        novaPrijava.setDatumPrijave(new Date());
        
        pr.save(novaPrijava);

        return "Uspesno ste se prijavili na edukaciju: " + edukacija.getNaziv();
    }
	
	public JasperPrint kreirajSertifikat(int edukacijaId, Korisnik korisnik) throws JRException, IOException {
	    
	    Edukacija edukacija = er.findById(edukacijaId).get();
	    
	    Map<String, Object> params = new HashMap<>();
	    
	    params.put("NAZIV_EDUKACIJE", edukacija.getNaziv());
	    params.put("OPIS_EDUKACIJE", edukacija.getOpis());
	    
	    params.put("PREDAVAC_IME", edukacija.getKorisnik().getIme()); 
	    params.put("PREDAVAC_PREZIME", edukacija.getKorisnik().getPrezime()); 
	    
	    params.put("POLAZNIK_IME", korisnik.getIme()); 
	    params.put("POLAZNIK_PREZIME", korisnik.getPrezime());
	    
	    params.put("DATUM_IZDAVANJA", new SimpleDateFormat("dd.MM.yyyy.").format(new Date()));

	    JRDataSource emptyDataSource = new JREmptyDataSource();

	    InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/SertifikatIzvestaj.jrxml");
	    
	    JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
	    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, emptyDataSource); 
	    
	    inputStream.close();
	    return jasperPrint;
	}
	
	
	
	
	
	


	
	@Transactional
	public Integer saveEdukacija(EdukacijaDTO dto) {
		try {
			Edukacija nova = new Edukacija();
			
	        Korisnik korisnik = kr.findById(dto.getZaposleniId())
			                    .orElse(null);
				if (korisnik == null) {
				System.err.println("Greska: Zaposleni sa unesenim ID-om ne postoji.");
				return -1;
			}
				        
			nova.setNaziv(dto.getNaziv());
			nova.setOpis(dto.getOpis());
			nova.setDatum(dto.getDatum());
	        nova.setSat(dto.getSat());
			nova.setCena(dto.getCena());
			nova.setMaxPolaznika(dto.getMaxPolaznika());
			nova.setKorisnik(korisnik);
			
			Edukacija sacuvano = er.save(nova);
			return sacuvano.getId();
		} catch (Exception e) {
			return -1;
		}
	}
	
	public JasperPrint kreirajIzvestaj(int edukacijaId) throws JRException, IOException {
        
        Edukacija edukacija = er.findById(edukacijaId).get();
            
        List<?> listaPolaznika = new ArrayList<>(edukacija.getPrijavas()); 

        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(listaPolaznika);

        Map<String, Object> params = new HashMap<>();
        params.put("NAZIV_EDUKACIJE", edukacija.getNaziv());
        params.put("PREDAVAC_IME", edukacija.getKorisnik().getIme()); 
        params.put("PREDAVAC_PREZIME", edukacija.getKorisnik().getPrezime());
        params.put("CENA_EDUKACIJE", edukacija.getCena()); 

        InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/EdukacijaIzvestaj.jrxml");
        
        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
        
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
        
        inputStream.close();
        return jasperPrint;
    }
	
	@Transactional
    public void obrisiEdukaciju(Integer edukacijaId) {
        Edukacija edukacija = er.findById(edukacijaId).get();
            
        List<Prijava> prijaveZaBrisanje = pr.findByEdukacija(edukacija); 
        
        if (!prijaveZaBrisanje.isEmpty()) {
            pr.deleteAll(prijaveZaBrisanje);
        }
        
        er.delete(edukacija);
    }
	
	public List<Map<String, Object>> getStatistikaUkupneZarade() {
        
	    List<Object[]> rezultat = er.getStatistikaZaradePoZaposlenom();
	    
	    List<Map<String, Object>> statistika = new ArrayList<>();
	    
	    for (Object[] a : rezultat) {
	        
	        Map<String, Object> zaposleniMapa = new HashMap<>();
	        
	        zaposleniMapa.put("idZaposlenog", (Integer) a[0]);
	        zaposleniMapa.put("ime", (String) a[1]);
	        zaposleniMapa.put("prezime", (String) a[2]);
	        
	        zaposleniMapa.put("ukupnaZarada", Double.parseDouble(a[3].toString())); 
	        zaposleniMapa.put("procenat", Double.parseDouble(a[4].toString())); 
	        
	        statistika.add(zaposleniMapa);
	    }
	    
	    return statistika;
	}
	
}