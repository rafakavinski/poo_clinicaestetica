package model.bean;

import java.sql.Timestamp;
import java.util.ArrayList;

/** Bean da tabela agendamento. Liga um Cliente a um Profissional e guarda uma lista de Procedimentos (N:N). */
public class Agendamento {
    private int id;
    private Timestamp dataHora; // data e hora (coluna TIMESTAMP do MySQL)
    private String status;
    private Cliente cliente;           // Associação com a classe Cliente
    private Profissional profissional; // Associação com a classe Profissional
    private ArrayList<Procedimento> procedimentos = new ArrayList<>(); // Associação muitos para muitos

    // Getters e setters: servem para ler (get) e alterar (set) os atributos privados
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Timestamp getDataHora() {
        return dataHora;
    }

    public void setDataHora(Timestamp dataHora) {
        this.dataHora = dataHora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public ArrayList<Procedimento> getProcedimentos() {
        return procedimentos;
    }

    public void setProcedimentos(ArrayList<Procedimento> procedimentos) {
        this.procedimentos = procedimentos;
    }
}
