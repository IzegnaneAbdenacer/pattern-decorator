package boissons;

public class Test {
    public static void main(String[] args) {
        Boisson boisson;
        boisson = new Espresso();
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

    }
}
