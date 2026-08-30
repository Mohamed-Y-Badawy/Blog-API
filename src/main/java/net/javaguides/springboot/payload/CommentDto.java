package net.javaguides.springboot.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CommentDto {
    private long id;
    @NotEmpty(message = "name should not be null or empty")
    private String name;
    @NotEmpty(message = "email can't be null or empty")
    @Email
    private String email;
    @NotEmpty(message = "comment can't be null")
    @Size(min = 10,message = "comment should have at least 10 characters")
    private String body;
}
