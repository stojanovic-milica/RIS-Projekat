package com.example.demo.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class TerminDTO {

    private Integer klijentId; 
    
    private Integer zaposleniId; 

    @NotNull(message = "Datum je obavezan.")
    @Future(message = "Datum termina mora biti u buducnosti.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate datum; 
    
    @NotNull(message = "Sat je obavezan.")
    @Min(value = 8, message = "Radno vreme pocinje u 08h.")
    @Max(value = 19, message = "Poslednji termin je u 19h.")
    private Integer sat;

    @NotNull(message = "Usluga je obavezna.")
    private Integer uslugaId;

    public Integer getKlijentId() {
        return klijentId;
    }

    public void setKlijentId(Integer klijentId) {
        this.klijentId = klijentId;
    }

    public Integer getZaposleniId() {
        return zaposleniId;
    }

    public void setZaposleniId(Integer zaposleniId) {
        this.zaposleniId = zaposleniId;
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

    public Integer getUslugaId() {
        return uslugaId;
    }

    public void setUslugaId(Integer uslugaId) {
        this.uslugaId = uslugaId;
    }
    
}