package br.edu.insper.desagil.pi.camelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Organizador {
    private String nome;
    private Data data;
    private List<Tarefa> tarefas;


    public Organizador(String nome, Data data, List<Tarefa> tarefas) {
        this.nome = nome;
        this.data = data;
        this.tarefas = tarefas;
    }

    public String getNome(){
        return nome;
    }

    public Data getData() {
        return data;
    }

    public abstract boolean aceita(Tarefa tarefa);

    public List<Tarefa> tarefasValidas(){
        List<Tarefa> validas= new ArrayList<>();
        for (Tarefa tarefa : tarefas){
            if (aceita(tarefa) && tarefa.getFim() != null){
                validas.add(tarefa);
            }
        }
        return validas;
    }

    public Tarefa proximaTarefa(){
        int menor= Integer.MAX_VALUE;
        Tarefa proxima= null;
        for (Tarefa tarefa : tarefasValidas()){
            if (tarefa.getFim().timestamp() < menor){
                menor= tarefa.getFim().timestamp();
                proxima = tarefa;
            }

        }
        return proxima;
    }
}
