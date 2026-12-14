package org.example.service;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.HeaderColumnNameMappingStrategy;
import org.example.model.*;
import org.example.model.csv.NewUser;
import org.example.model.csv.UserCSVRepresentation;
import org.example.model.requests.LoginRequest;
import org.example.model.requests.RegisterRequest;
import org.example.model.responses.AuthResponse;
import org.example.repository.CommitteeRepo;
import org.example.repository.UserRepo;
import org.example.security.JwtUtil;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AuthService {

    private final UserRepo userRepository;
    private final NewUserService newUserService;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final CommitteeService committeeService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepo userRepository, NewUserService newUserService, JwtUtil jwtUtil, AuthenticationManager authenticationManager, CommitteeService committeeService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.newUserService = newUserService;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
        this.committeeService = committeeService;
        this.passwordEncoder = passwordEncoder;
    }

    private AuthResponse getReponse(User user) {
        return new AuthResponse(true,"",jwtUtil.generateToken(user.getEmail(), user.getRole(), user.getCommittee_id(), user.getId()));
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        User user = userRepository.findByEmail(request.email()).orElseThrow();
        return getReponse(user);
    }

    public AuthResponse saveUser(User user) {
        User savedUser;
        try {
            savedUser = userRepository.save(user);
        } catch (DataIntegrityViolationException e) {
            if (e.getMessage().contains("Duplicate entry") && e.getMessage().contains("email")) {
                return new AuthResponse(false,"The email is already in use","");
            } else {
                System.out.println("Database constraint violation: " + e.getMessage());
                return new AuthResponse(false,"Database constraint violation: " + e.getMessage(),"");
            }
        }
        return getReponse(savedUser);
    }

    public AuthResponse register(RegisterRequest request) {
        CommitteeCategory category = request.committeeCategory();
        int number = request.committeeNumber();
        int year = request.year();
        Committee committee = committeeService.findCommittee(category, number, year);
        User user = new User(
                request.username(),
                request.email(),
                passwordEncoder.encode(request.password()),
                request.role(),
                committee.getId()
        );
        return saveUser(user);
    }

    public boolean changePassword(UUID id, String newPassword){
        Optional<User> targetUser = userRepository.findById(id);
        if (targetUser.isPresent()){
            User currentUser = targetUser.get();
            currentUser.setHashedPassword(passwordEncoder.encode(newPassword));
            return true;
        }
        return false;
    }

    public Integer registerBulk(MultipartFile file) {
        Set<NewUser> users = parseCSV(file);
        userRepository.saveAll(users.stream().map(newUserService::toUser).toList());
        return 0;
    }

    private User createNewUser(NewUser newUser){
        return new User();
    }

    private Set<NewUser> parseCSV(MultipartFile file) {
        try(Reader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))){
            HeaderColumnNameMappingStrategy<UserCSVRepresentation> strategy = new HeaderColumnNameMappingStrategy<>();
            strategy.setType(UserCSVRepresentation.class);
            CsvToBean<UserCSVRepresentation> csvToBean =
                    new CsvToBeanBuilder<UserCSVRepresentation>(reader)
                            .withMappingStrategy(strategy)
                            .withIgnoreEmptyLine(true)
                            .withIgnoreLeadingWhiteSpace(true)
                            .build();
            return csvToBean.parse()
                    .stream().map(csvLine -> NewUser.builder()
                            .username(csvLine.getName())
                            .email(csvLine.getEmail())
                            .committeeNumber(csvLine.getCommitteeNumber())
                            .committeeCategory(csvLine.getCommitteeCategory())
                            .year(csvLine.getYear())
                            .role(csvLine.getRole())
                            .build()
                    ).collect(Collectors.toSet());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
