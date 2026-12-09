package model.bean;

import java.util.Objects;

/** Bean (classe modelo) da tabela cliente: guarda os dados de um cliente. */
public class Cliente {
    // Atributos
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String cpf;

    // Métodos getters e setters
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    /* equals e hashCode servem para comparar objetos de Cliente (por id)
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
        Cliente outro = (Cliente) obj;
        return this.id == outro.id;
    }

    @Override
    // hashCode: acompanha o equals, usando o mesmo campo (id)
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    // toString: texto que aparece quando o objeto é mostrado no combo, lista ou tabela
    public String toString() {
        return nome;
    }
}
