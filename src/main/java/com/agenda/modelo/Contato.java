package com.agenda.modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

//JAVABEAN -> atributos privados, gets e sets, construtor vazio, toString
@Entity // Define que a classe será uma tabela no banco de dados
@Table(name = "contatos") // Define um nome para a tabela diferente do nome da classe
public class Contato {
    @Id // Define o primeiro atributo como chave primaria (primary key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Define o primeiro atributo para gerar valor unico
    private long id;
    @Column(nullable = false, length = 100) //"Column" serve para definir funções para as colunas do BD.
    private String nome;
    @Column(unique = true)
    private String email;

    @OneToMany(mappedBy ="contato", cascade = CascadeType.ALL)
    private List<Endereco> enderecos = new ArrayList();

    public Contato() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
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

    public List<Endereco> getEndereco() {
        return enderecos;
    }

    public void setEndereco(List<Endereco> endereco) {
        this.enderecos = endereco;
    }

    public void adicionarEndereco(Endereco endereco){
        enderecos.add(endereco);
    }

    @Override
    public String toString() {
        return "Contato{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", enderecos=" + enderecos +
                '}';
    }
}
