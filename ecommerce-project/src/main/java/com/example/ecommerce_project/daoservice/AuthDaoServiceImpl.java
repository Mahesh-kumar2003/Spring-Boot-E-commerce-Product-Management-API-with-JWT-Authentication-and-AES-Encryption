package com.example.ecommerce_project.daoservice;

import com.example.ecommerce_project.entity.UserEntity;
import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.ResourceNotFoundException;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.AuthRequest;
import com.example.ecommerce_project.model.AuthResponse;
import com.example.ecommerce_project.repository.UserRepository;
import com.example.ecommerce_project.security.JwtUtil;
import org.springframework.dao.DataAccessException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthDaoServiceImpl implements AuthDaoService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;
    private AuthenticationManager authManager;

    public AuthDaoServiceImpl(UserRepository userRepo,PasswordEncoder passwordEncoder,JwtUtil jwtUtil,AuthenticationManager authManager ){
        this.userRepo=userRepo;
        this.authManager=authManager;
        this.jwtUtil=jwtUtil;
        this.passwordEncoder=passwordEncoder;
    }

    @Override
    public AuthResponse Register(AuthRequest model, Locale locale) {
        try {
            // Validations
            if (model.getUsername() == null || model.getUsername().isEmpty()) {
                throw new ResourceNotFoundException("Username should not be empty");
            }
            if (model.getEmail() == null || model.getEmail().isEmpty()) {
                throw new ResourceNotFoundException("Email should not be empty");
            }
            if (model.getPassword() == null || model.getPassword().isEmpty()) {
                throw new ResourceNotFoundException("Password should not be empty");
            }
            if (userRepo.existsByUsername(model.getUsername())) {
                throw new ResourceNotFoundException("Username already exists");
            }
            if (userRepo.existsByEmail(model.getEmail())) {
                throw new ResourceNotFoundException("Email already exists");
            }

            UserEntity user = new UserEntity();
            user.setUsername(model.getUsername());
            user.setEmail(model.getEmail());
            user.setPassword(passwordEncoder.encode(model.getPassword())); // BCrypt
            userRepo.save(user);

            return AuthResponse.builder()
                    .success(true)
                    .message("User registered successfully")
                    .build();

        }catch (DataAccessException e){
            throw new CustomSqlException(e.getMessage());
        }catch (Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public AuthResponse Login(AuthRequest model, Locale locale) {
        try {
            // Validate
            if (model.getUsername() == null || model.getUsername().isEmpty()) {
                throw new ResourceNotFoundException("Username should not be empty");
            }
            if (model.getPassword() == null || model.getPassword().isEmpty()) {
                throw new ResourceNotFoundException("Password should not be empty");
            }

            // Authenticate
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            model.getUsername(), model.getPassword()));

            // Generate tokens
            String token        = jwtUtil.generateToken(model.getUsername());
            String refreshToken = jwtUtil.generateRefreshToken(model.getUsername());

            UserEntity user = userRepo.findByUsername(model.getUsername())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("User not found"));

            return AuthResponse.builder()
                    .success(true)
                    .message("Login successful")
                    .token(token)
                    .refreshToken(refreshToken)
                    .role(user.getRole())
                    .build();

        }catch (BadCredentialsException e) {
            throw new ResourceNotFoundException("Invalid username or password");
        }catch (DataAccessException e){
            throw new CustomSqlException(e.getMessage());
        }catch (Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public AuthResponse Logout(AuthRequest model, Locale locale) {
        // Stateless JWT — client simply discards the token
        // For server-side invalidation, maintain a token blacklist in Redis
        return AuthResponse.builder()
                .success(true)
                .message("Logged out successfully")
                .build();
    }

    @Override
    public AuthResponse Refresh(AuthRequest model, Locale locale) {
        try {
            if (model.getRefreshToken() == null || model.getRefreshToken().isEmpty()) {
                throw new ResourceNotFoundException("Refresh token should not be empty");
            }
            if (!jwtUtil.validateToken(model.getRefreshToken())) {
                throw new ResourceNotFoundException("Invalid or expired refresh token");
            }

            String username  = jwtUtil.extractUsername(model.getRefreshToken());
            String newToken  = jwtUtil.generateToken(username);
            String newRefresh = jwtUtil.generateRefreshToken(username);

            return AuthResponse.builder()
                    .success(true)
                    .message("Token refreshed successfully")
                    .token(newToken)
                    .refreshToken(newRefresh)
                    .build();

        }catch (DataAccessException e){
            throw new CustomSqlException(e.getMessage());
        }catch (Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }


}

