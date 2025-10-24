package ni.edu.uam.uam_app.modelo;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
@Getter
@Setter
public class Carrera {

    @Id
    @Column(name = "descripcion", length = 100, nullable = false)
    @Required(message = "Descripcion no puede quedar vacio")
    private String descripcion;

    @Column(name = "nombre", length = 30, nullable = false)
    @Required(message = "Nombre no puede quedar vacio")
    private String nombre;





}
