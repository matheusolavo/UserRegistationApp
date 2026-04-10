package com.example.userregistationapp;

//Importa as anotaçoes e classes da biblioteca room e do android
import android.content.Context;//classe que representa o contexto da aplicação que é necessario para acessar recursos

import androidx.room.Database;//anotação para marcar a classe como um banco de dados room
import androidx.room.Room;
import androidx.room.RoomDatabase;//classes base que representa o BD
/*
anotação @database define que a classe representa o banco de dado room
ela especifica as esmtidade (tabelas)que o banco ira conter e a versão do BD
 */
@Database(entities = {User.class},version = 1)
public abstract class UserDatabase extends RoomDatabase {
    //instancia unica (singleton) do BD

    private static UserDatabase instance;
    //Método abstrado que sera implementado pela Room
    //Serve para acessar as operações do BD definidas na UserDao
    public abstract UserDao userDao();

    //método que retorna a instancia do BD
    //o Uso do 'synchronized' garante que apenas uma thread possa acessar ese metodo por vez, evitando que duas instancia do BD sejam criadas acidentalmente
    //fallbackToDestructiveMigration - se houver mudança de versão e não houver migração, o BD sera recriado do zero
    public static synchronized UserDatabase getInstance(Context context) {
        //verificar se ja exite uma instancia de BD
        if (instance == null) {
            //cria a instancia do bd uisando room
            instance = Room.databaseBuilder(context.getApplicationContext(), UserDatabase.class, "user-database").fallbackToDestructiveMigration().allowMainThreadQueries().build();
        }
        //retorna a instancia criada
        return instance;
    }


}
