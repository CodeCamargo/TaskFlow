/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.uc15.Tools;

import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author crist
 */
public class Cripto {
    public static String cript(String Senha){
        String hash = BCrypt.hashpw(Senha, BCrypt.gensalt());
        return hash;
    }
    public static boolean descript(String Senha, String hash){
        return BCrypt.checkpw(Senha, hash);
    }
}
