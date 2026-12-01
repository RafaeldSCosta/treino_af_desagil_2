package br.edu.insper.desagil.pi.camelo;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TarefaTest {
    Tarefa t;

    @Test
    void constroi(){
        t= new Tarefa("desagil");
        assertEquals("desagil", t.getTitulo());
        assertNull(t.getInicio());
        assertNull(t.getFim());
        assertEquals(List.of(), t.getTags());
    }

    @Test
    void mudaTitulo(){
        t= new Tarefa("desagil");
        t.setTitulo("robcomp");
        assertEquals("robcomp", t.getTitulo());
    }

    @Test
    void naoAgenda(){
        t= new Tarefa("nova");
        Data inicio= mock(Data.class);
        when(inicio.timestamp()).thenReturn(100);
        Data fim= mock(Data.class);
        when(fim.timestamp()).thenReturn(0);
        assertThrows(IllegalArgumentException.class, () -> t.agenda(inicio, fim));
    }

    @Test
    void agenda(){
        t= new Tarefa("nova");
        Data inicio= mock(Data.class);
        when(inicio.timestamp()).thenReturn(0);
        Data fim= mock(Data.class);
        when(fim.timestamp()).thenReturn(100);
        t.agenda(inicio,fim);

        assertEquals(inicio, t.getInicio());
        assertEquals(fim, t.getFim());
    }

    @Test
    void tags(){
        t= new Tarefa("tarefa");
        t.adiciona("a");
        t.adiciona("b");
        t.adiciona("c");
        t.remove(1);
        assertEquals(List.of("a","c"), t.getTags());
    }
}
