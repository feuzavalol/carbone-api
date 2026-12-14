package org.example.model.requests;

import lombok.Data;
import org.example.model.Committee;

@Data
public class CreateCommitteeRequest {
    private Committee committee;
}
