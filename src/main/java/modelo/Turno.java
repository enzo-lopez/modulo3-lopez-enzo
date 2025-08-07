package modelo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.sql.Time;
import java.util.Date;

@Getter@Setter@ToString
@Entity
public class Turno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long pacienteid;
    private Long medicoId;
    private Date fecha;
    private Time hora;
    private boolean urgencia;
    private String estado;

    public Turno(){}

    public Turno(Long pacienteid, Long medicoId, Date fecha, Time hora, boolean urgencia, String estado) {
        this.pacienteid = pacienteid;
        this.medicoId = medicoId;
        this.fecha = fecha;
        this.hora = hora;
        this.urgencia = urgencia;
        this.estado = estado;
    }
}
