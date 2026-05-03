package com.example.demo.dto;

import java.io.Serializable;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
//import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EdukacijaDTO implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@NotBlank(message = "Naziv edukacije je obavezan.")
	@Size(min = 3, max = 20, message = "Naziv mora imati izmedju 3 i 20 karaktera.")
	private String naziv;

	@NotBlank(message = "Opis je obavezan.")
	@Size(max = 50, message = "Opis ne može biti duzi od 50 karaktera.")
	private String opis;

	@NotNull(message = "Cena je obavezna.")
	@DecimalMin(value = "0.01", message = "Cena mora biti pozitivna vrednost.")
	private Double cena;
	
	@NotNull(message = "Datum je obavezan.")
    @Future(message = "Datum termina mora biti u buducnosti.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate datum; 
    
    @NotNull(message = "Sat je obavezan.")
    @Min(value = 8, message = "Radno vreme pocinje u 08h.")
    @Max(value = 19, message = "Poslednji termin je u 19h.")
    private Integer sat;
	
	@NotNull(message = "Maksimalan broj polaznika je obavezan.")
	@Min(value = 1, message = "Mora biti bar 1 polaznik.")
	private Integer maxPolaznika;
	
    private Integer zaposleniId; 
	
	public EdukacijaDTO() {
	}
	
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

	public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public Integer getSat() {
        return sat;
    }

    public void setSat(Integer sat) {
        this.sat = sat;
    }

	public Integer getMaxPolaznika() {
		return maxPolaznika;
	}

	public void setMaxPolaznika(Integer maxPolaznika) {
		this.maxPolaznika = maxPolaznika;
	}

	public Integer getZaposleniId() {
		return zaposleniId;
	}

	public void setZaposleniId(Integer zaposleniId) {
		this.zaposleniId = zaposleniId;
	}
}