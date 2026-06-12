package com.example.ecommerce_project.service;

import com.example.ecommerce_project.daoservice.AuthDaoService;
import com.example.ecommerce_project.exceptions.CustomException;
import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.AuthRequest;
import com.example.ecommerce_project.model.AuthResponse;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthDaoService authDaoService;

    public AuthServiceImpl(AuthDaoService authDaoService){
        this.authDaoService=authDaoService;
    }

    @Override
    public AuthResponse Register(AuthRequest model, Locale locale) {
        try{
            return authDaoService.Register(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public AuthResponse Login(AuthRequest model, Locale locale) {
        try{
            return authDaoService.Login(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public AuthResponse Logout(AuthRequest model, Locale locale) {
        try{
            return authDaoService.Logout(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public AuthResponse Refresh(AuthRequest model, Locale locale) {
        try{
            return authDaoService.Refresh(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }
}
