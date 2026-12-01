package br.edu.insper.desagil.pi.camelo;

import java.util.List;

public class OrganizadorFolgado extends Organizador {
    public OrganizadorFolgado(Data data, List<Tarefa> tarefas) {
        super("Folgado", data, tarefas);
    }

    @Override
    public boolean aceita(Tarefa tarefa) {
        if (tarefa.getInicio() != null && tarefa.getInicio().timestamp() >= getData().timestamp()) {
            return true;
        } else {
            return false;
        }
    }
}
