/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.uc15.Tools;

import br.com.senac.uc15.Class.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;


/**
 *
 * @author crist
 */
public class UsuarioDAO {
    
    public static void cadastrar(Usuario u){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            em.persist(u);
            em.getTransaction().commit();
        }catch(Exception e){
            System.out.println("----------------------\n\nErro ao Cadastrar: " + e.getMessage() + "\n\n-----------------------------");
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static Usuario getUsuario(String login){
        EntityManager em = JPAUtil.getEntityManager();
        Usuario u = null;
        
        try{
            Query retorno = em.createQuery("select u from Usuario u where u.login = :login");
            retorno.setParameter("login", login);
            
            u = (Usuario) retorno.getSingleResult();
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel retornar resultados: "+ e.getMessage() + "\n\n-----------------------");
            u = null;
        }finally{
            JPAUtil.closeEntityManager();
        }
        return u;
    }
}
