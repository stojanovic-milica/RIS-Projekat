package com.example.demo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UslugaDTO {

	@NotBlank(message = "Naziv usluge ne sme biti prazan.")
	@Size(min = 5, message = "Naziv usluge ne sme biti kraci od 5 karaktera.")
	@Size(max = 15, message = "Naziv usluge ne sme biti duzi od 15 karaktera.")
	private String naziv;
	
	@NotBlank(message = "Opis usluge ne sme biti prazan.")
	@Size(min = 10, message = "Opis usluge ne sme biti kraci od 10 karaktera.")
    @Size(max = 50, message = "Opis ne sme biti duzi od 50 karaktera.")
    private String opis;
	
	@NotNull(message = "Cena mora biti uneta.")
    @DecimalMin(value = "0.0", inclusive = true, message = "Cena ne sme biti negativna.")
    @Digits(integer = 10, fraction = 2, message = "Cena moze imati najvise 2 decimale.") 
    private Double cena;

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getOpis() {
		return opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public Double getCena() {
		return cena;
	}

	public void setCena(Double cena) {
		this.cena = cena;
	}
	
}
