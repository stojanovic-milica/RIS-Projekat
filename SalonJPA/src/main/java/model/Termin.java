package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;


/**
 * The persistent class for the termin database table.
 * 
 */
@Entity
@NamedQuery(name="Termin.findAll", query="SELECT t FROM Termin t")
public class Termin implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	@Column(name="datum")
    private LocalDate datum; 
    
    @Column(name="sat")
    private Integer sat;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
	private StatusTermina status;

	//bi-directional many-to-one association to Korisnik
	@ManyToOne
	@JoinColumn(name="klijentId")
	private Korisnik korisnik1;

	//bi-directional many-to-one association to Korisnik
	@ManyToOne
	@JoinColumn(name="zaposleniId")
	private Korisnik korisnik2;

	//bi-directional many-to-one association to Usluga
	@ManyToOne
	@JoinColumn(name="uslugaId")
	private Usluga usluga;

	public Termin() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDate getDatum() {
        return this.datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }
    
    public Integer getSat() {
        return this.sat;
    }

    public void setSat(Integer sat) {
        this.sat = sat;
    }

	public StatusTermina getStatus() {
		return this.status;
	}

	public void setStatus(StatusTermina status) {
		this.status = status;
	}

	public Korisnik getKorisnik1() {
		return this.korisnik1;
	}

	public void setKorisnik1(Korisnik korisnik1) {
		this.korisnik1 = korisnik1;
	}

	public Korisnik getKorisnik2() {
		return this.korisnik2;
	}

	public void setKorisnik2(Korisnik korisnik2) {
		this.korisnik2 = korisnik2;
	}

	public Usluga getUsluga() {
		return this.usluga;
	}

	public void setUsluga(Usluga usluga) {
		this.usluga = usluga;
	}

}