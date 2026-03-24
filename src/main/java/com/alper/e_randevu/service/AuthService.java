package com.alper.e_randevu.service;

import com.alper.e_randevu.dto.AuthResponse;
import com.alper.e_randevu.dto.AuthenticationRequest;
import com.alper.e_randevu.dto.RegistrationRequest;
import com.alper.e_randevu.entity.User;
import com.alper.e_randevu.repository.UserRepository;
import com.alper.e_randevu.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponse register(RegistrationRequest request) {
        try {
            var user = User.builder()
                    .firstName(request.getFirstName())
                    .lastName(request.getLastName())
                    .username(request.getUsername())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role(request.getRole())
                    .build();

            userRepository.save(user);
            var token = jwtService.generateToken(user);
            return new AuthResponse(token);
        } catch (Exception e) {
            e.printStackTrace(); // Hatanın ne olduğunu konsola zorla yazdırır
            throw e;
        }
    }
    public AuthResponse login(AuthenticationRequest request) {
        // Önce kullanıcıyı DB'de bulalım
        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        // Şifre doğru mu diye kontrol edelim (Security'nin kendi kontrolü)
        // Not: Normalde AuthenticationManager kullanılır ama şimdilik manuel yapalım
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Hatalı şifre!");
        }

        // Her şey tamamsa yeni token üretip gönderelim
        var token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }
    }
