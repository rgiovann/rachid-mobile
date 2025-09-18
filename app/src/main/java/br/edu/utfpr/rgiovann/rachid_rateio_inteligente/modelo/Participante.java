package br.edu.utfpr.rgiovann.rachid_rateio_inteligente.modelo;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Comparator;
import java.util.Objects;

@Entity
public class Participante {
    @PrimaryKey(autoGenerate = true)
    private long id;
    @ColumnInfo(index = true)
    @NonNull
    private String participante;
    private String email;
    private boolean estaIsento;
    private int faixaIdade;
    private Sexo sexo;

    public static Comparator<Participante> ordenacaoCrescente = new Comparator<Participante>() {
        @Override
        public int compare(Participante p1, Participante p2) {
            return p1.getParticipante().compareTo(p2.getParticipante());
        }
    };

    public static Comparator<Participante> ordenacaoDecrescente = new Comparator<Participante>() {
        @Override
        public int compare(Participante p1, Participante p2) {
            return -1*p1.getParticipante().compareTo(p2.getParticipante());
        }
    };

    public Participante(String participante, String email, boolean estaIsento, int faixaIdade, Sexo sexo) {
        this.participante = participante;
        this.email = email;
        this.estaIsento = estaIsento;
        this.faixaIdade = faixaIdade;
        this.sexo = sexo;
    }

    public String getParticipante() {
        return participante;
    }

    public void setParticipante(String participante) {
        this.participante = participante;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean getEstaIsento() {
        return estaIsento;
    }

    public void setEstaIsento(boolean estaIsento) {
        this.estaIsento = estaIsento;
    }

    public int getFaixaIdade() {
        return faixaIdade;
    }

    public void setFaixaIdade(int faixaIdade) {
        this.faixaIdade = faixaIdade;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Participante that = (Participante) o;
        return estaIsento == that.estaIsento
                && faixaIdade == that.faixaIdade
                && participante.equals(that.participante)
                && email.equals(that.email)
                && sexo == that.sexo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(participante, email, estaIsento, faixaIdade, sexo);
    }
}
