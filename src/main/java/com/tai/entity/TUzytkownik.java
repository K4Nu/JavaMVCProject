package com.tai.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity
@Table(name = "t_uzytkownik", catalog = "tomcat", schema = "dbo")
@NamedQueries({
    @NamedQuery(name = "TUzytkownik.findAll", query = "SELECT t FROM TUzytkownik t")})
public class TUzytkownik implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private int id;
    @Lob
    @Column(name = "dane")
    private byte[] dane;
    @Size(max = 255)
    @Column(name = "opis")
    private String opis;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "imie")
    private String imie;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nazwisko")
    private String nazwisko;

    public TUzytkownik() {
    }

    public TUzytkownik(int id) {
        this.id = id;
    }

    public TUzytkownik(int id, String imie, String nazwisko) {
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public byte[] getDane() {
        return dane;
    }

    public void setDane(byte[] dane) {
        this.dane = dane;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TUzytkownik)) {
            return false;
        }
        TUzytkownik other = (TUzytkownik) object;
        return this.id == other.id;
    }

    @Override
    public String toString() {
        return "entity.TUzytkownik[ id=" + id + " ]";
    }
    
}
