package main;

public class Bacon extends IngredienteDecorator {
    public Bacon(Hamburguer hamburguer) {
        super(hamburguer);
    }

    public float getPreco() {
        return hamburguer.getPreco() + 3;
    }

    public String getDescricao() {
        return hamburguer.getDescricao() + ", bacon";
    }
}
