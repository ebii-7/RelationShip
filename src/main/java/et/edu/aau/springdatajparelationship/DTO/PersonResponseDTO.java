package et.edu.aau.springdatajparelationship.DTO;

import java.util.List;
import java.util.Set;

public record PersonResponseDTO(
        Long id,
        String name,
        String passportNumber,
        List<String> phoneNumbers,
        Set<String> roleName
){}
