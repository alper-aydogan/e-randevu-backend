package com.alper.e_randevu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequestDto {

    private String name;
    private String email;

    // Eğer IntelliJ hala kırmızı yakıyorsa,
    // Lombok eklentisi tam oturmamış demektir.
    // Garanti olsun diye Getter/Setter'ları aşağıya ekleyebilirsin:

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}