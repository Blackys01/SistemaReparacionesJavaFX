package com.sistema.reparaciones;
import org.mindrot.jbcrypt.BCrypt; //import para encriptar la contraseña
public class EncriptarPassword {

    public String generarHash(String password){
        return BCrypt.hashpw(password,BCrypt.gensalt());
    }
    public boolean verificarpassword(String password, String hash){
        return BCrypt.checkpw(password,hash);



    }
}
