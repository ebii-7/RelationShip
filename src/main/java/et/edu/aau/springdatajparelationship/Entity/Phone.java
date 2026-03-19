package et.edu.aau.springdatajparelationship.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Phone {
    @Id
    @GeneratedValue
    private Long id;

    private String number;

    //Owning side of OneToMany
    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;
}
