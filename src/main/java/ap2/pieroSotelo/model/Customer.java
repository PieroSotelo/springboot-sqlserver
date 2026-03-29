package ap2.pieroSotelo.model;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Data                        //Genera los getters y setters
@Table(name = "customer")    //Nombre de la tabla en la base de datos

public class Customer {

    @Id
    @Column(name = "id")    //Nombre del campo en la base de datos
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Para que el id se genere automaticamente
    private Long id;        //Nombre del atributo en la clase java

    @Column(name = "dni")   //Nombre del campo en la base de datos
    private String dni;     //Nombre del atributo en la clase java

    @Column(name = "cellphone") //Nombre del campo en la base de datos
    private String cellPhone;   //Nombre del atributo en la clase java

    @Column(name = "first_name") //Nombre del campo en la base de datos
    private String firstName;    //Nombre del atributo en la clase java

    @Column(name = "last_name")  //Nombre del campo en la base de datos
    private String lastName;     //Nombre del atributo en la clase java

    @Column(name = "state")      //Nombre del campo en la base de datos
    private String state;        //Nombre del atributo en la clase java

    //Campos de auditoria

    @Column(name = "created_at")      //Nombre del campo en la base de datos
    private LocalDateTime createdAt;  //Nombre del atributo en la clase java

    @Column(name = "updated_at")      //Nombre del campo en la base de datos
   private LocalDateTime updatedAt;   //Nombre del atributo en la clase java

   @Column(name = "deleted_at")       //Nombre del campo en la base de datos
    private LocalDateTime deletedAt;  //Nombre del atributo en la clase java

   @Column(name = "restored_at")      //Nombre del campo en la base de datos
    private LocalDateTime restoredAt; //Nombre del atributo en la clase java
}
