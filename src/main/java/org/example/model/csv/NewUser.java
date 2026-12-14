package org.example.model.csv;

import lombok.*;
import org.example.model.CommitteeCategory;
import org.example.model.Role;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class NewUser{
    private String username;
    private String email;
    private Role role;
    private CommitteeCategory committeeCategory;
    private int committeeNumber;
    private int year;
}
