package model.bean;

import java.util.Objects;

/** Bean da tabela categoria_procedimento (ex.: Facial, Corporal). */
public class CategoriaProcedimento {
    private int id;
    private String nome;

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

    // Texto exibido no JComboBox
    @Override
    // toString: texto que aparece quando o objeto é mostrado no combo, lista ou tabela
    public String toString() {
        return nome;
    }

    /* equals e hashCode servem para comparar a Categoria do procedimento
       (na TelaProcedimento) com os objetos do combobox de Categoria */
    @Override
    // equals: diz quando dois objetos são o mesmo (aqui, quando têm o mesmo id)
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CategoriaProcedimento outra = (CategoriaProcedimento) obj;
        return this.id == outra.id;
    }

    @Override
    // hashCode: acompanha o equals, usando o mesmo campo (id)
    public int hashCode() {
        return Objects.hash(id);
    }
}
