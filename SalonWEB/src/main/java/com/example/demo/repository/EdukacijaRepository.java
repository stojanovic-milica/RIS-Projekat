package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import model.Edukacija;

@Repository
public interface EdukacijaRepository extends JpaRepository <Edukacija, Integer> {

	@Query(value = "SELECT " +
            "k.id, k.ime, k.prezime, " +
            
            "SUM(e.cena * (SELECT COUNT(*) FROM prijava p2 WHERE p2.edukacijaId = e.id)) AS ukupna_zarada, " + 
            
            "SUM(e.cena * (SELECT COUNT(*) FROM prijava p3 WHERE p3.edukacijaId = e.id) * 100.0) / " +
            "(SELECT SUM(e4.cena * (SELECT COUNT(*) FROM prijava p4 WHERE p4.edukacijaId = e4.id)) FROM edukacija e4) AS procenat " + 
            
            "FROM edukacija e " + 
            "INNER JOIN korisnik k ON e.zaposleniId = k.id " +
            "GROUP BY k.id, k.ime, k.prezime " + 
            "ORDER BY k.id", 
     nativeQuery = true) 
	List<Object[]> getStatistikaZaradePoZaposlenom();
	
}
