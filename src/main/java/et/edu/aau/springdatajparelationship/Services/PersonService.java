package et.edu.aau.springdatajparelationship.Services;

import et.edu.aau.springdatajparelationship.DTO.PersonRequestDTO;
import et.edu.aau.springdatajparelationship.DTO.PersonResponseDTO;
import et.edu.aau.springdatajparelationship.Entity.Passport;
import et.edu.aau.springdatajparelationship.Entity.Person;
import et.edu.aau.springdatajparelationship.Entity.Phone;
import et.edu.aau.springdatajparelationship.Entity.Role;
import et.edu.aau.springdatajparelationship.Interface.PersonRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.stream.Collectors;


@Service
@Transactional
public class PersonService {

    private final PersonRepository repo;

    public PersonService(PersonRepository repo) {
        this.repo = repo;
    }

    public PersonResponseDTO create(PersonRequestDTO dto) {
        Person person = new Person();
        person.setName(dto.name());

        if (dto.passportNumber() != null) {
            person.setPassport(new Passport(null, dto.passportNumber(), null));
        }

        dto.phoneNumbers().forEach(num ->
                person.addPhone(new Phone(null, num, null))
        );

        dto.roleNames().forEach(name -> {
            var role = new Role();
            role.setName(name);
            person.addRole(role);
        });

        return mapToResponse(repo.save(person));
    }

    public Page<PersonResponseDTO> getAll(Pageable pageable, String name) {
        Page<Person> page = (name != null && !name.isBlank())
                ? repo.findByNameContainingIgnoreCase(name, pageable)
                : repo.findAll(pageable);

        return page.map(this::mapToResponse);
    }
 public PersonResponseDTO getById(Long id){
        return mapToResponse(
                repo.findById(id).orElseThrow(() -> new RuntimeException("Person not found"))
        );
 }

    public PersonResponseDTO update(Long id, PersonRequestDTO dto) {
        Person person = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found"));

        person.setName(dto.name());

        person.setPassport(
                dto.passportNumber() != null
                        ? new Passport(null, dto.passportNumber(), null)
                        : null
        );

        person.getPhones().clear();
        dto.phoneNumbers().forEach(num ->
                person.addPhone(new Phone(null, num, null))
        );

        person.getRoles().clear();
        dto.roleNames().forEach(name -> {
            var role = new Role();
            role.setName(name);
            person.addRole(role);
        });

        return mapToResponse(repo.save(person));
    }

    public void delete(Long id){
        repo.deleteById(id);

    }
    private PersonResponseDTO mapToResponse(Person p) {
        return new PersonResponseDTO(
                p.getId(),
                p.getName(),
                p.getPassport() != null ? p.getPassport().getPassportNumber() : null,
                p.getPhones().stream().map(Phone::getNumber).collect(Collectors.toList()),
                p.getRoles().stream().map(Role::getName).collect(Collectors.toSet())
        );
    }
}