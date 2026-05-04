package main;

abstract class IngredienteDecorator implements Hamburguer {
    protected Hamburguer hamburguer;

    public IngredienteDecorator(Hamburguer hamburguer) {
        this.hamburguer = hamburguer;
    }
}
