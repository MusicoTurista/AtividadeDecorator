package main;

abstract class IngredienteDecorator {
    protected Hamburguer hamburguer;

    public IngredienteDecorator(Hamburguer hamburguer) {
        this.hamburguer = hamburguer;
    }
}
