/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.uc15.Tools;

import br.com.senac.uc15.Class.Agendamento;
import br.com.senac.uc15.Class.Clientes;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author crist
 */
public class ClientesDAO {
    public static void cadastrar(Clientes c){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
        }catch(Exception e){
            System.out.println("-----------------------\n\n"+e.getMessage()+"\n\n---------------------");
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static List<Clientes> getClientes(){
        EntityManager em = JPAUtil.getEntityManager();
        List<Clientes> lista = new ArrayList<Clientes>();
        try{
            Query retorno = em.createQuery("select c from Clientes c");
            lista = retorno.getResultList();
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel retornar resultados: "+ e.getMessage() + "\n\n-----------------------");
            lista = null;
        }finally{
            JPAUtil.closeEntityManager();
            return lista;
        }
    }
    
    public static Clientes getClientes(int id){
        EntityManager em = JPAUtil.getEntityManager();
        Clientes c;
        try{
            Query retorno = em.createQuery("select c from Clientes c where c.id = :id");
            retorno.setParameter("id", id);
            c = (Clientes) retorno.getSingleResult();
        }catch(Exception e){
            System.out.println("-------------------\n\nNão é possivel retornar resultados: "+ e.getMessage() + "\n\n-----------------------");
            c = null;
        }finally{
            JPAUtil.closeEntityManager();
        }
        return c;
    }
    
    public static void atualizaClientes(Clientes cli){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            em.getTransaction().begin();
            
            Clientes c = em.find(Clientes.class, cli.getId());
            c.setNome(cli.getNome());c.setEmail(cli.getEmail());
            c.setTelefone(cli.getTelefone());c.setDetalhes(cli.getDetalhes());
            
            em.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "Cliente atualizado com sucesso!");
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Cliente não foi atualizado: " + e.getMessage());
            em.getTransaction().rollback();
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
    
    public static void excluir(int id){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            List<Agendamento> lista = em.createQuery("select a from Agendamento a where a.Cliente.id = :id")
                    .setParameter("id", id).getResultList();
            
            em.getTransaction().begin();
            
            if(lista.isEmpty()){
                
                if(JOptionPane.showConfirmDialog(null, "Deseja realmente excluir?",
                        "Confirmação", JOptionPane.YES_NO_OPTION) == 0){
                em.createQuery("delete from Clientes c where c.id = :id")
                    .setParameter("id", id).executeUpdate();
                em.getTransaction().commit();
                JOptionPane.showMessageDialog(null, "Cliente excluido com sucesso!");
                }
            
            }else{
                
                if(JOptionPane.showConfirmDialog(null, 
                    "Este Cliente esta em agendamento\n Ao excluir também excluirá os agendamentos\n "
                            + "Deseja realmente excluir?", "Atenção", JOptionPane.YES_NO_OPTION) == 0){
                    
                    
                    em.createQuery("delete from Agendamento a where a.Cliente.id = :id")
                    .setParameter("id", id).executeUpdate();
                    
                    em.createQuery("delete from Clientes c where c.id = :id")
                    .setParameter("id", id).executeUpdate();
                    em.getTransaction().commit();
                    JOptionPane.showMessageDialog(null, "Cliente excluido com sucesso!");
                }
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Cliente não excluido: " + e.getMessage());
            em.getTransaction().rollback();
        }finally{
            JPAUtil.closeEntityManager();
        }
    }
}
