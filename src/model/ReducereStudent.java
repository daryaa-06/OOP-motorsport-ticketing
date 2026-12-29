package model;

public class ReducereStudent implements Reducere{
    private Client client;

    public ReducereStudent(Client client){
        this.client=client;
    }

    @Override
    public boolean seAplica(Cos cos) {
        return client.isStudent();
    }

    @Override
    public double calculeazaReducere(Cos cos) throws ExceptieDateInvalide{
        double subtotal=cos.calculeazaSubtotal();
        return 0.15 * subtotal;
    }

    @Override
    public String descriere(){
        return "Reducere student: -15% ";
    }
}
