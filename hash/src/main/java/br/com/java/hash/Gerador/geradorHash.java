package br.com.java.hash;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class geradorHash {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String senha = "123456";
        String hash = encoder.encode(senha);

        System.out.println(hash);
    }
}