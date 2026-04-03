package com.example.userregistationapp;

//O Data Access Object é o componete que serve oara persistencia de dados. serve para definir
//operações que podem ser feitas no banco de dados com relação a entidade user

//inporta as notaçoes do Room necessarias para definir o DAO

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

//importa a classe list do java para retornar uma lista de usuarios
import java.util.List;

@Dao
public interface UserDao {
    //Método para inserir um usuario na tabela do Banco de Dados
    // A anotação @insert informa que este metodo dever ser usado para inserir dado

    @Insert
    void insert(User user);

    //Método para buscar todo os usuarios cadastrados no Banco de Dados
    // A anotação @Query permite definir uma consulta SQL personalizada

    @Query("SELECT * FROM user")
    List<User> getAllUsers();

}
