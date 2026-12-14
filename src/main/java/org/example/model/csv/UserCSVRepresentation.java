package org.example.model.csv;

import com.opencsv.bean.CsvBindByName;
import lombok.*;
import org.example.model.CommitteeCategory;
import org.example.model.Role;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCSVRepresentation {

    @CsvBindByName(column="userame")
    private String name;
    @CsvBindByName(column="email")
    private String email;
    @CsvBindByName(column="role")
    private Role role;
    @CsvBindByName(column="committee_number")
    private int committeeNumber;
    @CsvBindByName(column="committee_category")
    private CommitteeCategory committeeCategory;
    @CsvBindByName(column="year")
    private int year;
}
