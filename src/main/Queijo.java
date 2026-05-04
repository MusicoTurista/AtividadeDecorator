package main;

public class Queijo extends IngredienteDecorator{
    public Queijo(Hamburguer hamburguer) {
        super(hamburguer);
    }

    public float getPreco() {
        return hamburguer.getPreco() + 5;
    }

    public String getDescricao() {
        return hamburguer.getDescricao() + ", queijo";
    }
}
