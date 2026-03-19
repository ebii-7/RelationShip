package et.edu.aau.springdatajparelationship.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    @Id
    @GeneratedValue
    private Long id;

    private String name;

    //Inverse Side of ManyToMany
    @ManyToMany(mappedBy = "roles")
    private Set<Person> persons =new HashSet<>();
}
