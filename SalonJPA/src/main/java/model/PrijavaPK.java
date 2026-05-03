package model;

import java.io.Serializable;
import jakarta.persistence.*;

/**
 * The primary key class for the prijava database table.
 * 
 */
@Embeddable
public class PrijavaPK implements Serializable {
	//default serial version id, required for serializable classes.
	private static final long serialVersionUID = 1L;

	@Column(insertable=false, updatable=false)
	private int edukacijaId;

	@Column(insertable=false, updatable=false)
	private int klijentId;

	public PrijavaPK() {
	}
	public int getEdukacijaId() {
		return this.edukacijaId;
	}
	public void setEdukacijaId(int edukacijaId) {
		this.edukacijaId = edukacijaId;
	}
	public int getKlijentId() {
		return this.klijentId;
	}
	public void setKlijentId(int klijentId) {
		this.klijentId = klijentId;
	}

	public boolean equals(Object other) {
		if (this == other) {
			return true;
		}
		if (!(other instanceof PrijavaPK)) {
			return false;
		}
		PrijavaPK castOther = (PrijavaPK)other;
		return 
			(this.edukacijaId == castOther.edukacijaId)
			&& (this.klijentId == castOther.klijentId);
	}

	public int hashCode() {
		final int prime = 31;
		int hash = 17;
		hash = hash * prime + this.edukacijaId;
		hash = hash * prime + this.klijentId;
		
		return hash;
	}
}