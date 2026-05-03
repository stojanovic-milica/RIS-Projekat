package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import model.Usluga;

@Repository
public interface UslugaRepository extends JpaRepository <Usluga, Integer> {

	@Query("SELECT u FROM Usluga u WHERE u.id = :id")
    Usluga find(Integer id);
	
}
