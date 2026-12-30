package model;

public class ReducereGrup implements Reducere{
    public static final int MINIM_BILETE=4;

    @Override
    public boolean seAplica(Cos cos) {
        if(cos.numarBilete()>=MINIM_BILETE)
            return true;
        return false;
    }

    @Override
    public double calculeazaReducere(Cos cos) throws ExceptieDateInvalide{
        double subtotal=cos.calculeazaSubtotal();
        return 0.10 * subtotal;
    }

    @Override
    public String descriere(){
        return "Reducere grup (minimum " + MINIM_BILETE + " bilete): -10% ";
    }
}
