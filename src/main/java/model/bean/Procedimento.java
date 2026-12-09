package model.bean;

import java.util.Objects;

/** Bean da tabela procedimento. Tem uma CategoriaProcedimento (associação 1 para muitos). */
public class Procedimento {
    private int id;
    private String nome;
    private String descricao;
    private int duracaoMinutos;
    private double preco;
    private CategoriaProcedimento categoria; // Associação com a classe CategoriaProcedimento

    // Getters e setters: servem para ler (get) e alterar (set) os atributos privados
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    // Get e set do atributo da associação
    public CategoriaProcedimento getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaProcedimento categoria) {
        this.categoria = categoria;
    }

    // Usado futuramente em listas/combos (ex.: Agendamento)
    @Override
    // toString: texto que aparece quando o objeto é mostrado no combo, lista ou tabela
    public String toString() {
        return nome;
    }

    /* equals e hashCode servem para comparar objetos de Procedimento (por id)
       com os itens dos combobox/listas das telas */
    @Override
    // equals: diz quando dois objetos são o mesmo (aqui, quando têm o mesmo id)
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Procedimento outro = (Procedimento) obj;
        return this.id == outro.id;
    }

    @Override
    // hashCode: acompanha o equals, usando o mesmo campo (id)
    public int hashCode() {
        return Objects.hash(id);
    }
}
