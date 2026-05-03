package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.UslugaDTO;
import com.example.demo.repository.UslugaRepository;

import model.Usluga;

@Service
public class UslugaService {

	@Autowired
	UslugaRepository ur;
	
	public List<Usluga> getUsluge () {
		return ur.findAll();
	}
	
	public Usluga findUslugaById (Integer id) {
		return ur.find(id);
	}
	
	public Integer saveUsluga (UslugaDTO dto) {
		try {
			Usluga nova = new Usluga();
			nova.setNaziv(dto.getNaziv());
			nova.setOpis(dto.getOpis());
			nova.setCena(dto.getCena());
			
			Usluga sacuvano = ur.save(nova);
			return sacuvano.getId();
		} catch (Exception e) {
			return -1;
		}
	}
	
	@Transactional
    public void updateCenaUsluge (Integer id, Double novaCena) {
        
        Usluga usluga = ur.findById(id).get();

        usluga.setCena(novaCena);
        
        ur.save(usluga); 
    }
	
	@Transactional
	public void izmeniOpis (Integer uslugaId, String noviOpis) {
	    Usluga usluga = ur.findById(uslugaId).get();
	        
	    usluga.setOpis(noviOpis);

	    ur.save(usluga);
	}
	
}
