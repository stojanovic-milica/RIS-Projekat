package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the korisnik database table.
 * 
 */
@Entity
@NamedQuery(name="Korisnik.findAll", query="SELECT k FROM Korisnik k")
public class Korisnik implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private String email;
	
	private String korisnickoIme;

	private String ime;

	private String lozinka;

	private String prezime;

	private String telefon;

	//bi-directional many-to-one association to Edukacija
	@OneToMany(mappedBy="korisnik")
	private List<Edukacija> edukacijas;

	//bi-directional many-to-one association to Uloga
	@ManyToOne
	@JoinColumn(name="ulogaId")
	private Uloga uloga;

	//bi-directional many-to-one association to Novost
	@OneToMany(mappedBy="korisnik")
	private List<Novost> novosts;

	//bi-directional many-to-one association to Ocena
	@OneToMany(mappedBy="korisnik1")
	private List<Ocena> ocenas1;

	//bi-directional many-to-one association to Ocena
	@OneToMany(mappedBy="korisnik2")
	private List<Ocena> ocenas2;

	//bi-directional many-to-one association to Prijava
	@OneToMany(mappedBy="korisnik")
	private List<Prijava> prijavas;

	//bi-directional many-to-one association to Termin
	@OneToMany(mappedBy="korisnik1")
	private List<Termin> termins1;

	//bi-directional many-to-one association to Termin
	@OneToMany(mappedBy="korisnik2")
	private List<Termin> termins2;

	public Korisnik() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIme() {
		return this.ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getLozinka() {
		return this.lozinka;
	}

	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}

	public String getPrezime() {
		return this.prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getTelefon() {
		return this.telefon;
	}

	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}

	public List<Edukacija> getEdukacijas() {
		return this.edukacijas;
	}

	public void setEdukacijas(List<Edukacija> edukacijas) {
		this.edukacijas = edukacijas;
	}

	public Edukacija addEdukacija(Edukacija edukacija) {
		getEdukacijas().add(edukacija);
		edukacija.setKorisnik(this);

		return edukacija;
	}

	public Edukacija removeEdukacija(Edukacija edukacija) {
		getEdukacijas().remove(edukacija);
		edukacija.setKorisnik(null);

		return edukacija;
	}

	public Uloga getUloga() {
		return this.uloga;
	}

	public void setUloga(Uloga uloga) {
		this.uloga = uloga;
	}
	
	public void setKorisnickoIme (String kIme) {
		this.korisnickoIme = kIme;
	}
	
	public String getKorisnickoIme () {
		return korisnickoIme;
	}

	public List<Novost> getNovosts() {
		return this.novosts;
	}

	public void setNovosts(List<Novost> novosts) {
		this.novosts = novosts;
	}

	public Novost addNovost(Novost novost) {
		getNovosts().add(novost);
		novost.setKorisnik(this);

		return novost;
	}

	public Novost removeNovost(Novost novost) {
		getNovosts().remove(novost);
		novost.setKorisnik(null);

		return novost;
	}

	public List<Ocena> getOcenas1() {
		return this.ocenas1;
	}

	public void setOcenas1(List<Ocena> ocenas1) {
		this.ocenas1 = ocenas1;
	}

	public Ocena addOcenas1(Ocena ocenas1) {
		getOcenas1().add(ocenas1);
		ocenas1.setKorisnik1(this);

		return ocenas1;
	}

	public Ocena removeOcenas1(Ocena ocenas1) {
		getOcenas1().remove(ocenas1);
		ocenas1.setKorisnik1(null);

		return ocenas1;
	}

	public List<Ocena> getOcenas2() {
		return this.ocenas2;
	}

	public void setOcenas2(List<Ocena> ocenas2) {
		this.ocenas2 = ocenas2;
	}

	public Ocena addOcenas2(Ocena ocenas2) {
		getOcenas2().add(ocenas2);
		ocenas2.setKorisnik2(this);

		return ocenas2;
	}

	public Ocena removeOcenas2(Ocena ocenas2) {
		getOcenas2().remove(ocenas2);
		ocenas2.setKorisnik2(null);

		return ocenas2;
	}

	public List<Prijava> getPrijavas() {
		return this.prijavas;
	}

	public void setPrijavas(List<Prijava> prijavas) {
		this.prijavas = prijavas;
	}

	public Prijava addPrijava(Prijava prijava) {
		getPrijavas().add(prijava);
		prijava.setKorisnik(this);

		return prijava;
	}

	public Prijava removePrijava(Prijava prijava) {
		getPrijavas().remove(prijava);
		prijava.setKorisnik(null);

		return prijava;
	}

	public List<Termin> getTermins1() {
		return this.termins1;
	}

	public void setTermins1(List<Termin> termins1) {
		this.termins1 = termins1;
	}

	public Termin addTermins1(Termin termins1) {
		getTermins1().add(termins1);
		termins1.setKorisnik1(this);

		return termins1;
	}

	public Termin removeTermins1(Termin termins1) {
		getTermins1().remove(termins1);
		termins1.setKorisnik1(null);

		return termins1;
	}

	public List<Termin> getTermins2() {
		return this.termins2;
	}

	public void setTermins2(List<Termin> termins2) {
		this.termins2 = termins2;
	}

	public Termin addTermins2(Termin termins2) {
		getTermins2().add(termins2);
		termins2.setKorisnik2(this);

		return termins2;
	}

	public Termin removeTermins2(Termin termins2) {
		getTermins2().remove(termins2);
		termins2.setKorisnik2(null);

		return termins2;
	}

}