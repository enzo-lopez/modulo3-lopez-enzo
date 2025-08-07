package modelo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.sql.Time;

@Getter@Setter@ToString
@Entity
public class DisponibilidadMedico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long medicoId;
    private DiaSemana diaSemana;
    private Time horaDesde;
    private Time horaHasta;

    public DisponibilidadMedico(){}

    public DisponibilidadMedico(Long medicoId, DiaSemana diaSemana, Time horaDesde, Time horaHasta) {
        this.horaHasta = horaHasta;
        this.horaDesde = horaDesde;
        this.diaSemana = diaSemana;
        this.medicoId = medicoId;
    }
}
