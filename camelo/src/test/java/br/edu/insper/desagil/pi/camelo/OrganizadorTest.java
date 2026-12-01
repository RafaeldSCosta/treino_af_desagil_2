package br.edu.insper.desagil.pi.camelo;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class OrganizadorTest {
    Organizador o;

    @Test
    void folgado(){
        Data referencia= mock(Data.class);
        when(referencia.timestamp()).thenReturn(20);

        Data d10= mock(Data.class);
        when(d10.timestamp()).thenReturn(10);
        Data d20= mock(Data.class);
        when(d20.timestamp()).thenReturn(20);
        Data d30= mock(Data.class);
        when(d30.timestamp()).thenReturn(30);
        Data d40= mock(Data.class);
        when(d40.timestamp()).thenReturn(40);

        Tarefa t1= mock(Tarefa.class);
        when(t1.getInicio()).thenReturn(null);
        when(t1.getFim()).thenReturn(null);

        Tarefa t2= mock(Tarefa.class);
        when(t2.getInicio()).thenReturn(d10);
        when(t2.getFim()).thenReturn(null);

        Tarefa t3= mock(Tarefa.class);
        when(t3.getInicio()).thenReturn(null);
        when(t3.getFim()).thenReturn(d10);

        Tarefa t4= mock(Tarefa.class);
        when(t4.getInicio()).thenReturn(d10);
        when(t4.getFim()).thenReturn(d20);

        Tarefa t5= mock(Tarefa.class);
        when(t5.getInicio()).thenReturn(d20);
        when(t5.getFim()).thenReturn(d30);

        Tarefa t6= mock(Tarefa.class);
        when(t6.getInicio()).thenReturn(d30);
        when(t6.getFim()).thenReturn(d40);

        List<Tarefa> tarefas= List.of(t1, t2, t3, t4, t5, t6);
        o= new OrganizadorFolgado(referencia, tarefas);
        assertEquals(30, o.proximaTarefa().getFim().timestamp());

    }

    @Test
    void empolgado(){

        Data referencia= mock(Data.class);
        when(referencia.timestamp()).thenReturn(20);

        Data d10= mock(Data.class);
        when(d10.timestamp()).thenReturn(10);
        Data d20= mock(Data.class);
        when(d20.timestamp()).thenReturn(20);
        Data d30= mock(Data.class);
        when(d30.timestamp()).thenReturn(30);
        Data d40= mock(Data.class);
        when(d40.timestamp()).thenReturn(40);

        Tarefa t1= mock(Tarefa.class);
        when(t1.getInicio()).thenReturn(null);
        when(t1.getFim()).thenReturn(null);

        Tarefa t2= mock(Tarefa.class);
        when(t2.getInicio()).thenReturn(d10);
        when(t2.getFim()).thenReturn(null);

        Tarefa t3= mock(Tarefa.class);
        when(t3.getInicio()).thenReturn(null);
        when(t3.getFim()).thenReturn(d10);

        Tarefa t4= mock(Tarefa.class);
        when(t4.getInicio()).thenReturn(d10);
        when(t4.getFim()).thenReturn(d20);

        Tarefa t5= mock(Tarefa.class);
        when(t5.getInicio()).thenReturn(d20);
        when(t5.getFim()).thenReturn(d30);

        Tarefa t6= mock(Tarefa.class);
        when(t6.getInicio()).thenReturn(d30);
        when(t6.getFim()).thenReturn(d40);

        List<Tarefa> tarefas= List.of(t1, t2, t3, t4, t5, t6);
        o= new OrganizadorEmpolgado(referencia, tarefas);
        assertEquals(10, o.proximaTarefa().getFim().timestamp());


    }
}
