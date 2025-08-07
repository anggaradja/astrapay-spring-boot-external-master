# Spring Boot Astrapay Base Project - Assessment
Berikut adalah Base Project untuk aplikasi Spring Boot, yang sesuai dengan konvensi yang digunakan pada Astrapay.
#### Author Information:  
- Arthur Purnama
- Anton Rifco Susilo

## Package Structure - Yang telah dikembangkan
```
com.astrapay
├── configuration          # Konfigurasi global aplikasi
│   └── ExampleConfig.java
│
├── controller             # REST Controller
│   ├── advice             # Global Exception Handling
│   │   └── ExampleAdvice.java
│   └── ExampleController.java
│
├── dto                    # Data Transfer Object untuk request & response
│   └── ExampleDto.java
│
├── entity                 # Entity JPA (masih kosong)
│   └── .gitignore
│
├── enums                  # Enum untuk constant (masih kosong)
│   └── .gitignore
│
├── exception              # Custom Exception class
│   └── ExampleException.java
│
├── repository             # Spring Data JPA repository (masih kosong)
│   └── .gitignore
│
├── security               # Konfigurasi keamanan (masih kosong)
│   └── .gitignore
│
├── service                # Business Logic / Service Layer
│   └── ExampleService.java
│
├── validator              # Validasi manual atau custom (masih kosong)
│   └── .gitignore
│
└── AstrapayBaseExternal.java  # Main class annotated with @SpringBootApplication

```


## Resources Structure
```
resources
 +- application.properties
```

## Langkah-langkah:
1. Buka di browser:
	https://github.com/anggaradja/astrapay-spring-boot-external-master
2. Klik tombol <> Code (warna hijau).
3. Klik Download ZIP.
4. Ekstrak ZIP-nya di komputer kamu.
5. Buka folder hasil ekstrak di IDE (seperti VS Code, IntelliJ, dsb).
6. Buka File di VS Code
7. Klik File > Open Folder > astrapay-spring-boot-external-master
8. Buka Terminal / Cmd pada VS Code
9. cd astrapay-spring-boot-external-master
10. Jalankan, mvn clean install > mvn spring-boot:run
11. Setelah, Success
12. Akses di, http://localhost:8000/example/hello
13. Untuk menampilkan contoh data, http://localhost:8000/example/hello?name=Hafiizh&description=Hei

## Tentang

1. Aplikasi ini merupakan, Backend dengan menggunakan framework Java Spring Boot
