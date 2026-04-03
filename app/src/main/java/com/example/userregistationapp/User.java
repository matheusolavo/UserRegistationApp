package com.example.userregistationapp;

//Importa anotações do Room necessarios para mapear esta classe como uma entidade do banco de dados
import androidx.room.Entity;
import androidx.room.PrimaryKey;


@Entity
public class User {

    //Define o campo 'id' como chave primaria da tabela e configura para ser gerado automaticamente
    @PrimaryKey(autoGenerate = true)
    private  int id;

    //Campos que representam as colunas da tabeka para armazenar os dados do usuario
    private String name; //nome do usuario
    private String cpf; // cpf do usuario
    private String email; // email do usuario
    private String phone; //Fone do usuario

    // Construtor da classe que sera usado para criar novo objeto User
    public User(String name, String cpf, String email, String phone){
        this.name = name;
        this.cpf = cpf;
        this.email = email;
        this.phone = phone;
    }

    // Métodos getter e setter para acessar e modificar os dados do objeto User

    //Retorna o ID do Usuario
    public int getId(){return id;}

    //Define o ID do usuario (usado pelo Room para preencher automaticamente)
    public void setId(int id){this.id = id;}

    //Retorna o nome do Usuario
    public  String getName(){return name;}

    //retorna o CPf do usuario

    public String getCpf(){return cpf;}

    //retorna o email do usuario
    public String getEmail(){return email;}

    //retorna o phone do usuario

    public String getPhone(){return phone;}
}
