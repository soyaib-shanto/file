Restricted File Sharing System (Backend Only)
Overview":

This project is a secure, backend-only file sharing system built with Spring Boot.
It extends the concepts from Module-22 (Secure File Sharing Service) and Module-23 (Custom Authentication).

The system ensures that:

Only authenticated and email-verified users can upload files
Files are not publicly accessible
Each file has one permanent download link
Files can be shared only with selected, registered, and verified users
Unauthorized access is strictly blocked

Tech Stack:

Java 17
Spring Boot
Spring Security 6.5
JWT (JSON Web Token)
Spring Data JPA
H2 In-Memory Database
Java Mail Sender
Maven

Authentication Flow:

User registers with email & password
A verification link is sent via email
Verification token is valid for 10 minutes
Only verified users can log in
On successful login, a JWT token is issued
JWT is required for all protected endpoints

File Sharing Rules:

Only authenticated & verified users can upload files
Files are stored on the server and never deleted
Each file has one unique download token
Same download link is used for all shared users
File owner can share files only with verified users
Only explicitly shared users can download the file

API Endpoints =>
Authentication:
Method	Endpoint	Description
POST	/auth/register	Register a new user
GET	/auth/verify?token=	Verify email
POST	/auth/login	Login and get JWT

File Operations:
Method	Endpoint	Description
POST	/files/upload	Upload file (JWT required)
POST	/files/share	Share file with another user
GET	/files/download/{token}	Download file (restricted)

Testing (Summary):
Register user → /auth/register
Verify email → /auth/verify
Login → /auth/login (copy JWT)
Upload file → /files/upload
Share file → /files/share
Download file → /files/download/{token}

All protected requests require:
Authorization: Bearer <JWT_TOKEN>

Database Configuration:
H2 In-Memory Database
Data resets on application restart

H2 Console:
http://localhost:8080/h2
JDBC URL: jdbc:h2:mem:filedb
Username: sa
Password: (empty)


