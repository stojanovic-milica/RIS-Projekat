package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import model.Edukacija;
import model.Korisnik;
import model.Prijava;
import model.PrijavaPK;

@Repository
public interface PrijavaRepository extends JpaRepository<Prijava, PrijavaPK> {

	Prijava findByKorisnikAndEdukacija(Korisnik korisnik, Edukacija edukacija);
	
	List<Prijava> findByKorisnik (Korisnik korisnik);
	
	List<Prijava> findByEdukacija(Edukacija edukacija);
}
