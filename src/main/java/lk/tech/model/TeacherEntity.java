package lk.tech.model;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
public class TeacherEntity {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private LocalDate employmentStartDate;
}
