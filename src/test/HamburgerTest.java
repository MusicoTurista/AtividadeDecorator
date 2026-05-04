package test;

import main.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HamburgerTest {
    Hamburguer hamburguer;

    @BeforeEach
    void setUp(){
        hamburguer = new HamburguerSimples();
    }
    @Test
    public void deveRetornar25ParaHamburgerSimples(){
        assertEquals(25, hamburguer.getPreco());
    }
    @Test
    public void deveRetornarHamburgerSimples(){
        assertEquals("Hamburguer simples", hamburguer.getDescricao());
    }

    @Test
    public void deveRetornar30araHamburgerComQueijo(){
        hamburguer = new Queijo(hamburguer);
        assertEquals(30, hamburguer.getPreco());
    }
    @Test
    public void deveRetornarHamburgerComQueijo(){
        hamburguer = new Queijo(hamburguer);
        assertEquals("Hamburguer simples, queijo", hamburguer.getDescricao());
    }

    @Test
    public void deveRetornar28araHamburgerComBacon(){
        hamburguer = new Bacon(hamburguer);
        assertEquals(28, hamburguer.getPreco());
    }
    @Test
    public void deveRetornarHamburgerComBacon(){
        hamburguer = new Bacon(hamburguer);
        assertEquals("Hamburguer simples, bacon", hamburguer.getDescricao());
    }

    @Test
    public void deveRetornar33araHamburgerComQueijoEBacon(){
        hamburguer = new Queijo(hamburguer);
        hamburguer = new Bacon(hamburguer);
        assertEquals(33, hamburguer.getPreco());
    }
    @Test
    public void deveRetornarHamburgerComQueijoEBacon(){
        hamburguer = new Queijo(hamburguer);
        hamburguer = new Bacon(hamburguer);
        assertEquals("Hamburguer simples, queijo, bacon", hamburguer.getDescricao());
    }
}
