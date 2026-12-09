package com.berserker.decorator;

/** Decorator: agrega características a una prenda sin modificar la clase base. */
public class PruebaDecorator {
    interface Prenda { String descripcion(); double precio(); }
    static class Camiseta implements Prenda {
        public String descripcion() { return "Camiseta deportiva"; }
        public double precio() { return 299.0; }
    }
    abstract static class DecoradorPrenda implements Prenda {
        protected final Prenda prenda;
        DecoradorPrenda(Prenda prenda) { this.prenda = prenda; }
    }
    static class Estampado extends DecoradorPrenda {
        Estampado(Prenda prenda) { super(prenda); }
        public String descripcion() { return prenda.descripcion() + " con estampado"; }
        public double precio() { return prenda.precio() + 80.0; }
    }
    static class EmpaquePremium extends DecoradorPrenda {
        EmpaquePremium(Prenda prenda) { super(prenda); }
        public String descripcion() { return prenda.descripcion() + " y empaque premium"; }
        public double precio() { return prenda.precio() + 35.0; }
    }
    public static void main(String[] args) {
        Prenda pedido = new EmpaquePremium(new Estampado(new Camiseta()));
        System.out.println(pedido.descripcion());
        System.out.printf("Total: $%.2f%n", pedido.precio());
    }
}