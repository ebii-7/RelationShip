package et.edu.aau.springdatajparelationship.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor @AllArgsConstructor
public class Passport {
    @Id
    @GeneratedValue
    private Long id;

    private String passportNumber;

    //Inverse side of OneToOne
    @OneToOne(mappedBy = "passport")
    private Person person;

}