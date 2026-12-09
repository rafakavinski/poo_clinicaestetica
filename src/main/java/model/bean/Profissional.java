package model.bean;

import java.util.Objects;

/** Bean da tabela profissional: guarda os dados de um profissional da clínica. */
public class Profissional {
    private int id;
    private String nome;
    private String especialidade;
    private String telefone;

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

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    // toString: texto que aparece quando o objeto é mostrado no combo, lista ou tabela
    public String toString() {
        return nome;
    }

    /* equals e hashCode servem para comparar objetos de Profissional (por id)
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
        Profissional outro = (Profissional) obj;
        return this.id == outro.id;
    }

    @Override
    // hashCode: acompanha o equals, usando o mesmo campo (id)
    public int hashCode() {
        return Objects.hash(id);
    }
}
