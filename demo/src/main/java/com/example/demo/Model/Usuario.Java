package com.example.demo.Model;

public class Usuario {
    private Long id;
    private Strig nombre;
    private String email;
    private String password;

    //constructor vacío
    public Usuario() {
    }

    //constructor con parámetros
    public Usuario(
        Long id, 
        String nombre, 
        String email, 
        String password) 
        {

    //getters and setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getnombre() {
        return nombre;
    }
    public void setnombre(String nombre) {
        this nombre = nombre;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return getPassword;
    }
    public void setPassword()

}
}