package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import model.Korisnik;
import model.StatusTermina;
import model.Termin;

@Repository
public interface TerminRepository extends JpaRepository <Termin, Integer> {
	
	List<Termin> findByDatum (LocalDate datum);
	
	List<Termin> findByKorisnik1OrderByDatumAscSatAsc (Korisnik korisnik);
	
	List<Termin> findByStatus (StatusTermina st);
}
