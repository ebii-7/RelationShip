package et.edu.aau.springdatajparelationship.DTO;

import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.Set;

public record PersonRequestDTO(
        @NotBlank String name,
        String passportNumber,
        List<String> phoneNumbers,
        Set<String> roleNames
) {
    public PersonRequestDTO {
        phoneNumbers = phoneNumbers != null ? phoneNumbers : List.of();
        roleNames = roleNames != null ? roleNames : Set.of();

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
    }
}