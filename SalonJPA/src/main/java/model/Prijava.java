package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the prijava database table.
 * 
 */
@Entity
@NamedQuery(name="Prijava.findAll", query="SELECT p FROM Prijava p")
public class Prijava implements Serializable {
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private PrijavaPK id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date datumPrijave;

	//bi-directional many-to-one association to Edukacija
	@ManyToOne
	@MapsId("edukacijaId")
	@JoinColumn(name="edukacijaId")
	private Edukacija edukacija;

	//bi-directional many-to-one association to Korisnik
	@ManyToOne
	@MapsId("klijentId")
	@JoinColumn(name="klijentId")
	private Korisnik korisnik;

	public Prijava() {
	}

	public PrijavaPK getId() {
		return this.id;
	}

	public void setId(PrijavaPK id) {
		this.id = id;
	}

	public Date getDatumPrijave() {
		return this.datumPrijave;
	}

	public void setDatumPrijave(Date datumPrijave) {
		this.datumPrijave = datumPrijave;
	}

	public Edukacija getEdukacija() {
		return this.edukacija;
	}

	public void setEdukacija(Edukacija edukacija) {
		this.edukacija = edukacija;
	}

	public Korisnik getKorisnik() {
		return this.korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

}