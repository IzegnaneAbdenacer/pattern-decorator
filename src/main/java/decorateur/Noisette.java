package decorateur;

import boissons.Boisson;

public class Noisette extends DecorateurBoisson{

    public Noisette(Boisson boisson){
        super(boisson);
    }
    @Override
    public String getDescription() {
        return boisson.getDescription() + "A la noisette";
    }

    @Override
    public double cout() {
        return 1.9 + boisson.cout();
    }
}
