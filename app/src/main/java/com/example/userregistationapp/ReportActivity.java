package com.example.userregistationapp;
//Importações de componentes de UI, intenção e a biblioteca ROOM
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.room.Room;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class ReportActivity extends AppCompatActivity {
    //Campo de texto onde os dados do bancos serão exibidos
    private TextView textViewReport;

    @Override
    protected void onCreate(Bundle saveInstanceState){
        super.onCreate(saveInstanceState);
        //define o layout XML dessa tela de relatorio
        setContentView(R.layout.activity_report);
        //mapeamento do textView do XML para o java
        textViewReport = findViewById(R.id.textViewReport);
        //Encontra o botão e define o clique para voltar

        Button btnVoltar = findViewById(R.id.btnVoltar);
        //o botãom de retorno ultilizando expressao lambda
        btnVoltar.setOnClickListener(v->voltarParaCadastro());

        /*
          Conexão com o banco de dados
          1 - Cria uma Instancia do banco "user-database"
          2 - .allowMainThreadQueries(): serve para liberar operações de consulta feitas em Threads da UI.
          Por padrão, ROOM proibe isso. o correto seria fazer consultas em threads separadas
         */

        UserDatabase db = Room.databaseBuilder(getApplicationContext(), UserDatabase.class,"user-database").allowMainThreadQueries().build();

        //Ontem o objeto DAO que contem as queries SQL
        UserDao userDao = db.userDao();
        //Recupera todo os usuarios salvos no DB e armazena todos em uma lista
        List<User> userlist = userDao.getAllUsers();

        //StringBuilder:forma eficiente de construir uma String longa dentro de um laço (loop)
        StringBuilder report = new StringBuilder();

        // loop "for-each" para percorrer cada objeto User dentro da lista reparada
        for (User user : userlist){
            report.append("Nome: ").append(user.getName()).append("\n").append("CPF:").append(user.getCpf()).append("\n\n");
        }

        //exibe o relatorio final montado na TextView da tela
        textViewReport.setText(report.toString());

    }
    //metodo responsavel pela navegação entre as telas do app
    public void voltarParaCadastro(){
        //Intenção para abrir a tela de cadastro
        Intent intent = new Intent(ReportActivity.this, MainActivity.class);
        startActivity(intent);
        finish();//fecha a tela de relatorio para nao acumular na ficha de tarefas

    }

}
