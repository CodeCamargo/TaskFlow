/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.uc15.Class;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "id_clientes")
    private Clientes Cliente;
    @ManyToOne
    @JoinColumn(name = "id_profissionais")
    private Profissionais profissional;
    @ManyToOne
    @JoinColumn(name = "id_servicos")
    private Servicos servico;
    private LocalDate data;
    private int horario;
    @Enumerated(EnumType.STRING)
    private Status status;
    public enum Status{
        AGENDADO("Agendado"),
        CONCLUIDO("Concluído");
        
        private String descricao;
        
        Status(String descricao){
        this.descricao = descricao;
    }
        public String getDescricao(){
            return descricao;
        }
    }

    public Agendamento(Clientes Cliente, Profissionais profissional, Servicos servico, LocalDate data, int horario) {
        this.Cliente = Cliente;
        this.profissional = profissional;
        this.servico = servico;
        this.data = data;
        this.horario = horario;
        this.status = status.AGENDADO;
    }
    
    public Agendamento(){}
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Clientes getCliente() {
        return Cliente;
    }

    public void setCliente(Clientes Cliente) {
        this.Cliente = Cliente;
    }

    public Profissionais getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissionais profissional) {
        this.profissional = profissional;
    }

    public Servicos getServico() {
        return servico;
    }

    public void setServico(Servicos servico) {
        this.servico = servico;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getHorario() {
        return horario;
    }

    public void setHorario(int horario) {
        this.horario = horario;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

}
