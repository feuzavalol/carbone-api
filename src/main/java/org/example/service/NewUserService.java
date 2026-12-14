package org.example.service;

import org.example.model.Committee;
import org.example.model.User;
import org.example.model.csv.NewUser;
import org.example.security.PasswordUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class NewUserService {
    private final CommitteeService committeeService;
    private final PasswordEncoder passwordEncoder;

    public NewUserService(CommitteeService committeeService, PasswordEncoder passwordEncoder) {
        this.committeeService = committeeService;
        this.passwordEncoder = passwordEncoder;
    }

    public User toUser(NewUser newUser){
        String newPassword = PasswordUtil.generate(14);
        String passwordHashed = passwordEncoder.encode(newPassword);
        Committee committee = committeeService.findCommittee(
                newUser.getCommitteeCategory(),
                newUser.getCommitteeNumber(),
                newUser.getYear()
        );
        return new User(
        newUser.getUsername(),
        newUser.getEmail(),
        passwordHashed,
        newUser.getRole(),
        committee.getId()
        );
    }
}
