package com.example.ecommerce_project.aop;

import com.example.ecommerce_project.model.AuthRequest;
import com.example.ecommerce_project.model.CategoryRequest;
import com.example.ecommerce_project.model.ProductRequest;
import com.example.ecommerce_project.security.AESUtil;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.lang.reflect.Method;

@Aspect
@Component
public class EncryptionAspect {

    @Around("execution(* com.example.ecommerce_project.controller.*.*(..))")
    public Object encryptDecrypt(ProceedingJoinPoint joinPoint) throws Throwable {

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        // Get method parameter types
        MethodSignature signature  = (MethodSignature) joinPoint.getSignature();
        Method method              = signature.getMethod();
        Class<?>[] parameterTypes  = method.getParameterTypes();
        Object[] args              = joinPoint.getArgs();

        // Request Decryption
        for (int i = 0; i < args.length; i++) {

            // Handle ProductRequest
            if (args[i] instanceof ProductRequest request) {
                String encryptedData = request.getData();
                if (encryptedData != null && !encryptedData.isEmpty()) {
                    String decryptedJson   = AESUtil.decrypt(encryptedData);
                    Class<?> parameterType = parameterTypes[i];
                    args[i] = mapper.readValue(decryptedJson, parameterType);
                }
            }

            // Handle CategoryRequest
            else if (args[i] instanceof CategoryRequest request) {
                String encryptedData = request.getData();
                if (encryptedData != null && !encryptedData.isEmpty()) {
                    String decryptedJson   = AESUtil.decrypt(encryptedData);
                    Class<?> parameterType = parameterTypes[i];
                    args[i] = mapper.readValue(decryptedJson, parameterType);
                }
            }

            // Handle AuthRequest
            else if (args[i] instanceof AuthRequest request) {
                String encryptedData = request.getData();
                if (encryptedData != null && !encryptedData.isEmpty()) {
                    String decryptedJson   = AESUtil.decrypt(encryptedData);
                    Class<?> parameterType = parameterTypes[i];
                    args[i] = mapper.readValue(decryptedJson, parameterType);
                }
            }
        }

        // Call controller
        Object response = joinPoint.proceed(args);

        // Response Encryption
        if (response instanceof ResponseEntity<?> entity) {
            Object body            = entity.getBody();
            String responseJson    = mapper.writeValueAsString(body);
            String encryptedResponse = AESUtil.encrypt(responseJson);
            return ResponseEntity.ok(encryptedResponse);
        }

        return response;
    }
}