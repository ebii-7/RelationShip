package et.edu.aau.springdatajparelationship.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Person {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "passport_id")
    private Passport passport;

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Phone> phones = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name= "person_role",
            joinColumns = @JoinColumn(name ="person_id"),
            inverseJoinColumns = @JoinColumn(name= "role_id")
    )
    private Set<Role> roles= new HashSet<>();

    public void setPassport(Passport passport) {
        if(this.passport !=null) this.passport.setPerson(null);
        this.passport= passport;
        if (passport !=null) passport.setPerson(this);
    }

    public void addPhone(Phone phone) {
        this.phones.add(phone);
        phone.setPerson(this);
    }

    public void removePhone(Phone phone) {
        this.phones.remove(phone);
        phone.setPerson(null);
    }

    public void addRole(Role role) {
        this.roles.add(role);
        role.getPersons().add(this);
    }

    public void removeRole(Role role) {
        this.roles.remove(role);
        role.getPersons().remove(this);
    }

}
