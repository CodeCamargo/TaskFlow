/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.uc15.Tools;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *
 * @author crist
 */
public class JPAUtil {
    private static final String PERSISTENCE_UNIT = "UC15-PU";
    
    private static EntityManager em;
    private static EntityManagerFactory fabrica;
    
    public static EntityManager getEntityManager(){
    if(fabrica == null || !fabrica.isOpen())
        fabrica = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
    
    if(em == null || !em.isOpen())
        em = fabrica.createEntityManager();
    
    return em;
    }
    
    public static void closeEntityManager(){
        if(em.isOpen() && em != null){
            em.close();
            fabrica.close();
        }
    }
}
