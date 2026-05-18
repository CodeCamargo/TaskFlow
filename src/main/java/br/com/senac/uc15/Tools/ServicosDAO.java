/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.uc15.Tools;

import br.com.senac.uc15.Class.Agendamento;
import br.com.senac.uc15.Class.Servicos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author crist
 */
public class ServicosDAO {
    
    public static void cadastrar(Servicos s){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            em.persist(s);
            em.getTransaction().commit();
        }catch(Exception e){
            System.out.println("-----------------------\n\n"+e.getMessage()+"\n\n---------------------");
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static List<Servicos> getServicos(){
        EntityManager em = JPAUtil.getEntityManager();
        List<Servicos> lista = new ArrayList<Servicos>();
        try{
            Query retorno = em.createQuery("select s from Servicos s");
            lista = retorno.getResultList();
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel retornar resultados: "+ e.getMessage() + "\n\n-----------------------");
            lista = null;
        }finally{
            JPAUtil.closeEntityManager();
        }
        return lista;
    }
    
    public static Servicos getServicos(int id){
        EntityManager em = JPAUtil.getEntityManager();
        Servicos sr;
        try{
            Query retorno = em.createQuery("select s from Servicos s where s.id = :id");
            retorno.setParameter("id", id);
            sr = (Servicos) retorno.getSingleResult();
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel retornar resultados: "+ e.getMessage() + "\n\n-----------------------");
            sr = null;
        }finally{
            JPAUtil.closeEntityManager();
        }
        return sr;
    }
    
    public static void atualizaServicos(Servicos sr){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            
            Servicos s = em.find(Servicos.class, sr.getId());
            s.setNome(sr.getNome());
            s.setDescricao(sr.getDescricao());
            s.setPreco(sr.getPreco());
            
            em.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Servico atualizado com sucesso!");
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Servico não foi atualizado: " + e.getMessage());
            em.getTransaction().rollback();
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static void excluir(int id){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            List<Agendamento> lista = em.createQuery("select a from Agendamento a where a.servico.id = :id")
                    .setParameter("id", id).getResultList();
            
            em.getTransaction().begin();
            
            if(lista.isEmpty()){
                if(JOptionPane.showConfirmDialog(null, "Deseja realmente excluir?",
                        "Confirmação", JOptionPane.YES_NO_OPTION) == 0){
                em.createQuery("delete from Servicos s where s.id = :id")
                    .setParameter("id", id).executeUpdate();
                em.getTransaction().commit();
                JOptionPane.showMessageDialog(null, "Serviço excluido com sucesso!");
                }
            }else{
                if(JOptionPane.showConfirmDialog(null, 
                    "Este Serviço esta em agendamento\n Ao excluir também excluirá os agendamentos\n "
                            + "Deseja realmente excluir?", "Atenção", JOptionPane.YES_NO_OPTION) == 0){
                    
                    
                    em.createQuery("delete from Agendamento a where a.servico.id = :id")
                        .setParameter("id", id).executeUpdate();
                    
                    em.createQuery("delete from Servicos s where s.id = :id")
                        .setParameter("id", id).executeUpdate();
                    em.getTransaction().commit();
                    JOptionPane.showMessageDialog(null, "Serviço excluido com sucesso!");
                }
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Serviço não excluido: " + e.getMessage());
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
}
