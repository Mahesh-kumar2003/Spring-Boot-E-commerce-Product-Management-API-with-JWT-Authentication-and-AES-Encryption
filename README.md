Spring Boot E-Commerce Product Management API

A secure and scalable REST API built using Java and Spring Boot for managing products in an e-commerce platform. 
The application follows a layered architecture and includes authentication, authorization, encryption, exception handling, pagination, sorting, filtering, and database integration.

Project Overview

This project demonstrates the development of a production-style backend application using Spring Boot and industry-standard best practices.
The API allows administrators to manage products securely while protecting sensitive information through JWT-based authentication and AES encryption.

Key Features

User Registration & Login
JWT Authentication & Authorization
AES Encryption for Sensitive Data Protection
Product Management (Create, Update, View, Delete)
Pagination, Sorting & Filtering
Global Exception Handling
DTO-Based Request & Response Models
Spring Data JPA Integration
MySQL Database Connectivity
Clean Layered Architecture
RESTful API Design

APIs Implemented

Authentication APIs
Register User
Login User
Generate JWT Token

Product APIs
Create Product
Update Product
Get Product By ID
View Products
Delete Product

Advanced Features
Pagination
Sorting
Search/Filtering
Validation
Exception Handling

🔒Security Features
JWT-based authentication
Role-based authorization
Password encryption
AES data encryption
Secure API endpoints

What I Learned
Through this project, I gained hands-on experience with:

Spring Boot Application Development
REST API Design
Spring Security & JWT
AES Encryption Techniques
Exception Handling
Database Design with JPA & Hibernate
Layered Architecture
API Testing using Postman

Project Goal
The goal of this project was to build a secure and scalable backend system that demonstrates real-world enterprise development practices using Spring Boot and modern security standards.

Project Architecture
Frontend / Postman
         │
         ▼
    Spring Boot API
         │
 ┌───────┼────────┐
 ▼       ▼        ▼
Security AES     Validation
(JWT) Encryption
         │
         ▼
   Service Layer
         │
         ▼
 Repository Layer
         │
         ▼
      MySQL 
