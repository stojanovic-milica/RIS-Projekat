package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.repository.TerminRepository;

import model.Korisnik;
import model.StatusTermina;
import model.Termin;

@Service
public class TerminService {
	
	@Autowired
	TerminRepository tr;

	@Transactional
	public Termin save (Termin termin) {
		return tr.save(termin);
	}
	
	public Optional<Termin> findById (Integer id) {
		return tr.findById(id);
	}
	
	public List<Termin> getTerminByKlijent (Korisnik korisnik) {
		return tr.findByKorisnik1OrderByDatumAscSatAsc(korisnik);
	}
	
	public boolean otkaziTermin (Integer terminId, Korisnik korisnik) {
		Optional<Termin> optTermin = tr.findById(terminId);
		if (optTermin.isPresent()) {
            Termin termin = optTermin.get();
            
            if (!(termin.getKorisnik1().getId() == (korisnik.getId()))) {
                return false;
            }
            
            StatusTermina status = termin.getStatus();
            
            if (status == StatusTermina.POTVRDJEN || status == StatusTermina.CEKA_POTVRDU) {
                termin.setStatus(StatusTermina.OTKAZAN);
                tr.save(termin);
                return true;
            }
        }
        return false;
	}
	
	
	
	public List<Termin> getNepotvrdjeniTermini (StatusTermina st) {
		return tr.findByStatus(st);
	}
	
}
