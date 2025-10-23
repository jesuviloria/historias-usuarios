package com.codeup.services;

public class UsuarioService {

    public boolean autenticar(String user, char[] password) {

        var pass = String.valueOf(password);
        return "admin".equals(user) && "1234".equals(pass);
    }
}