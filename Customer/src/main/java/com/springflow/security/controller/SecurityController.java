package com.springflow.security.controller;

import com.springflow.customers.payload.request.LoginRequest;
import com.springflow.customers.payload.response.LoginResponse;
import com.springflow.security.constant.SecurityConstant;
import com.springflow.security.entity.Role;
import com.springflow.security.entity.User;
import com.springflow.security.repo.RoleRepo;
import com.springflow.security.repo.UserRepo;
import com.springflow.security.util.JWTUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/security")
public class SecurityController {

    private final AuthenticationManager authenticationManager;
    private final JWTUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final CompromisedPasswordChecker compromisedPasswordChecker;


    @GetMapping(path = "/csrf-token", version = "1.0")
    public CsrfToken csrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute(CsrfToken.class.getName());
    }

    @PostMapping(version = "1.0")
    public ResponseEntity<?> loginUser(@RequestBody @Valid LoginRequest loginRequestDto) {
        try {
            var resultAuthentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.username(), loginRequestDto.password()));
            // Generate JWT token
            // 1 day
            String jwtToken = jwtUtil.generateJwtToken(resultAuthentication, 1, "days");

            // 24 hours
            // jwtUtil.generateJwtToken(resultAuthentication, 24, "hours");

            // 15 minutes
            // jwtUtil.generateJwtToken(resultAuthentication, 15, "minutes");

            // 60 seconds
            // jwtUtil.generateJwtToken(resultAuthentication, 60, "seconds");
            var loginResponse = new LoginResponse();
            var loggedInUser = (User) resultAuthentication.getPrincipal();

            BeanUtils.copyProperties(loggedInUser, loginResponse);
            loginResponse.setRole(loggedInUser.getRole().getName());
            return ResponseEntity.status(HttpStatus.OK).body(Map.of("user", loginResponse, "token", jwtToken));

        } catch (BadCredentialsException ex) {
            throw new BadCredentialsException("Invalid username or password");
        } catch (AuthenticationException ex) {
            throw new BadCredentialsException("Invalid username or password");
        } catch (Exception ex) {
            throw new RuntimeException("An unexpected error occurred");
        }

    }

    @GetMapping(value = "/encpy", version = "1.0")
    public ResponseEntity<?> passwordEncripter(@RequestParam @Validated @NotBlank(message = "password can't be empty") String password) {
        return ResponseEntity.ok(passwordEncoder.encode(password));
    }


    @PostMapping(value = "/register", version = "1.0")
    public ResponseEntity<?> registerUser(@Valid @RequestBody LoginRequest loginRequestDto) {

        User user = new User();

        user.setEmail("dummy@gmail.com");
        user.setMobileNumber("34324324324");
        user.setName(loginRequestDto.username());

        user.setPasswordHash(passwordEncoder.encode(loginRequestDto.password()));
        Role role = roleRepo.findRoleByName(SecurityConstant.USER_ROLE).orElseThrow(() -> new IllegalArgumentException("Role not found: " + SecurityConstant.USER_ROLE));
        user.setRole(role);
        userRepo.save(user);

        return ResponseEntity.ok("User registered successfully");
    }


//    @PostMapping("/token")
//    private final ResponseEntity<String> createNewUser(@Valid @RequestBody LoginModal loginModal,
//                                                       HttpServletResponse response, HttpServletRequest request) {
//        System.out.println("---1");
//
//        Authentication authentication = authenticationManager
//                .authenticate(new UsernamePasswordAuthenticationToken(loginModal.getGmail(), loginModal.getPassword()));
//
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//
//        String jwtToken = jwtTokenGenerator.generatorToken("JWTTOKEN");
//
//        Cookie jwtTokenCookie = new Cookie("cookies", jwtToken);
//
//        jwtTokenCookie.setMaxAge(86400);
//        jwtTokenCookie.setSecure(true);
//        jwtTokenCookie.setHttpOnly(true);
//        jwtTokenCookie.setPath(request.getServletPath());
//        jwtTokenCookie.setDomain(request.getHeader("Host").substring(0, serverPort.length() + 1));
//
//        response.addCookie(jwtTokenCookie);
//
//        HttpHeaders newHttpHeaders = new HttpHeaders();
//        newHttpHeaders.add("Authorization", jwtToken);
//
//        return new ResponseEntity<String>("successfully", newHttpHeaders, HttpStatus.OK);
//
//    }
}
