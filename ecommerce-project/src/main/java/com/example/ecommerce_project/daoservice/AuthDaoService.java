package com.example.ecommerce_project.daoservice;


import com.example.ecommerce_project.model.AuthRequest;
import com.example.ecommerce_project.model.AuthResponse;

import java.util.Locale;

public interface AuthDaoService {

    AuthResponse Register (AuthRequest model, Locale locale);

    AuthResponse Login(AuthRequest model, Locale locale);

    AuthResponse Logout(AuthRequest model, Locale locale);

    AuthResponse Refresh(AuthRequest model, Locale locale);
}
