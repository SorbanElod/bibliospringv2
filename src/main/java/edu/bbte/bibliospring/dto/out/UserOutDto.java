package edu.bbte.bibliospring.dto.out;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserOutDto {

    private Long id;
    private String uid;
    private String username;
}
