/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.uc15.Tools;

import br.com.senac.uc15.Class.Agendamento;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author crist
 */
public class AgendamentoDAO {
    public static void cadastrar(Agendamento a){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            em.persist(a);
            em.getTransaction().commit();
        }catch(Exception e){
            System.out.println("-----------------------\n\n Não foi possivel cadastrar: "+e.getMessage()+"\n\n---------------------");
            em.getTransaction().rollback();
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static List<Agendamento> getAgendamento(){
        EntityManager em = JPAUtil.getEntityManager();
        List<Agendamento> lista = new ArrayList<Agendamento>();
        try{
            Query retorno = em.createQuery("select a from Agendamento a");
            lista = retorno.getResultList();
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel retornar resultados: "+ e.getMessage() + "\n\n-----------------------");
            lista = null;
        }finally{
            JPAUtil.closeEntityManager();
        }
        return lista;
    }
    
    public static void excluir(int id){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            
            if(!em.find(Agendamento.class, id).getStatus().equals(Agendamento.Status.CONCLUIDO)){
            em.createQuery("delete from Agendamento a where a.id = :id")
            .setParameter("id", id)
            .executeUpdate();
            
            em.getTransaction().commit();
            }else{
                JOptionPane.showMessageDialog(null, "Não é possivel cancelar agendamentos concluidos");
                em.getTransaction().rollback();
            }
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel excluir: "+ e.getMessage() + "\n\n-----------------------");
            em.getTransaction().rollback();
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static void atualizarStatus(int id){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            
            Agendamento a = em.find(Agendamento.class, id);
            a.setStatus(Agendamento.Status.CONCLUIDO);
            
            em.getTransaction().commit();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Não é possivel concluir agendamento");
            em.getTransaction().rollback();
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static List<Agendamento> pesquisaDinamica(String st){
        EntityManager em = JPAUtil.getEntityManager();
        List<Agendamento> lista;
        try{
            lista = em.createQuery("select a from Agendamento a where lower(a.Cliente.nome) like :txt "
                    + "or lower(a.profissional.nome) like :txt "
                    + "or lower(a.servico.nome) like :txt or cast(a.data as string) like :txt "
                    + "or cast(a.horario as string) like :txt "
                    + "or lower(cast(a.status as string)) like :txt").setParameter("txt","%"+ st +"%").getResultList();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Não é encontrar agendamento" + e.getMessage());
            lista = null;
        }finally{
            JPAUtil.closeEntityManager();
        }
        return lista;
    }
}
