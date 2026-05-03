package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;


/**
 * The persistent class for the edukacija database table.
 * 
 */
@Entity
@NamedQuery(name="Edukacija.findAll", query="SELECT e FROM Edukacija e")
public class Edukacija implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	private double cena;

	@Column(name="datum")
    private LocalDate datum; 
    
    @Column(name="sat")
    private Integer sat;

	private int maxPolaznika;

	private String naziv;

	@Lob
	private String opis;

	//bi-directional many-to-one association to Korisnik
	@ManyToOne
	@JoinColumn(name="zaposleniId")
	private Korisnik korisnik;

	//bi-directional many-to-one association to Prijava
	@OneToMany(mappedBy="edukacija")
	private List<Prijava> prijavas;

	public Edukacija() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getCena() {
		return this.cena;
	}

	public void setCena(double cena) {
		this.cena = cena;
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
	public int getMaxPolaznika() {
		return this.maxPolaznika;
	}

	public void setMaxPolaznika(int maxPolaznika) {
		this.maxPolaznika = maxPolaznika;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getOpis() {
		return this.opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public Korisnik getKorisnik() {
		return this.korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

	public List<Prijava> getPrijavas() {
		return this.prijavas;
	}

	public void setPrijavas(List<Prijava> prijavas) {
		this.prijavas = prijavas;
	}

	public Prijava addPrijava(Prijava prijava) {
		getPrijavas().add(prijava);
		prijava.setEdukacija(this);

		return prijava;
	}

	public Prijava removePrijava(Prijava prijava) {
		getPrijavas().remove(prijava);
		prijava.setEdukacija(null);

		return prijava;
	}

}