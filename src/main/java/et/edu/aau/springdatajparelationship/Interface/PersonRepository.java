package et.edu.aau.springdatajparelationship.Interface;

import et.edu.aau.springdatajparelationship.Entity.Person;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PersonRepository extends JpaRepository<Person,Long> {
    Page<Person> findByNameContainingIgnoreCase(String name, Pageable pageable);

    @Query("SELECT DISTINCT p FROM Person p JOIN p.roles r WHERE r.name= :roleName")
    Page<Person> findByRoleName(@Param("roleName") String roleName, Pageable pageable);

}
