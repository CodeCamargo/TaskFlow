/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.uc15.Tools;

import br.com.senac.uc15.Class.Agendamento;
import br.com.senac.uc15.Class.Profissionais;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author crist
 */
public class ProfissionaisDAO {
    public static void cadastrar(Profissionais p){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
        }catch(Exception e){
            System.out.println("-----------------------\n\n"+e.getMessage()+"\n\n---------------------");
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static List<Profissionais> getProfissionais(){
        EntityManager em = JPAUtil.getEntityManager();
        List<Profissionais> lista = new ArrayList<Profissionais>();
        try{
            Query retorno = em.createQuery("select p from Profissionais p");
            lista = retorno.getResultList();
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel retornar resultados: "+ e.getMessage() + "\n\n-----------------------");
            lista = null;
        }finally{
            JPAUtil.closeEntityManager();
            return lista;
        }
    }
    
    public static Profissionais getProfissionais(int id){
        EntityManager em = JPAUtil.getEntityManager();
        Profissionais p;
        try{
            Query retorno = em.createQuery("select p from Profissionais p where p.id = :id");
            retorno.setParameter("id", id);
            p = (Profissionais) retorno.getSingleResult();
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel retornar resultados: "+ e.getMessage() + "\n\n-----------------------");
            p = null;
        }finally{
            JPAUtil.closeEntityManager();
        }
        return p;
    }
    
    public static void atualizaProfissionais(Profissionais pro){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            
            Profissionais p = em.find(Profissionais.class, pro.getId());
            p.setNome(pro.getNome());p.setEmail(pro.getEmail());
            p.setTelefone(pro.getTelefone());p.setCargo(pro.getCargo());
            p.setInicio(pro.getInicio());p.setFim(pro.getFim());
            
            em.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Profissional atualizado com sucesso!");
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Profissional não foi atualizado: " + e.getMessage());
            em.getTransaction().rollback();
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static void excluir(int id){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            List<Agendamento> lista = em.createQuery("select a from Agendamento a where a.profissional.id = :id")
                    .setParameter("id", id).getResultList();
            
            em.getTransaction().begin();
            
            if(lista.isEmpty()){
                
                if(JOptionPane.showConfirmDialog(null, "Deseja realmente excluir?",
                        "Confirmação", JOptionPane.YES_NO_OPTION) == 0){
                em.createQuery("delete from Profissionais p where p.id = :id")
                    .setParameter("id", id).executeUpdate();
                em.getTransaction().commit();
                JOptionPane.showMessageDialog(null, "Profissional excluido com sucesso!");
                }
            
            }else{
                
                if(JOptionPane.showConfirmDialog(null, 
                    "Este Profissional esta em agendamento\n Ao excluir também excluirá os agendamentos\n "
                            + "Deseja realmente excluir?", "Atenção", JOptionPane.YES_NO_OPTION) == 0){
                    
                    
                    em.createQuery("delete from Agendamento a where a.profissional.id = :id")
                    .setParameter("id", id).executeUpdate();
                    
                    em.createQuery("delete from Profissionais p where p.id = :id")
                    .setParameter("id", id).executeUpdate();
                    em.getTransaction().commit();
                    JOptionPane.showMessageDialog(null, "Profissional excluido com sucesso!");
                }
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Profissional não excluido: " + e.getMessage());
            em.getTransaction().rollback();
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
}
