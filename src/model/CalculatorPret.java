package model;

//calculeaza pretul curent al unui loc, in functie de gradul de ocupare al
// tribunei si de ziua aleasa
public class CalculatorPret {

    public static double factorZi(String zi) throws ExceptieDateInvalide{
        if(zi.equals("Vineri"))
            return 0.5;
        else if(zi.equals("Sambata"))
            return 0.7;
        else if(zi.equals("Duminica"))
            return 1.0;
        else
            throw new ExceptieDateInvalide("Ziua "+zi+" nu face parte din programul cursei!");
    }
    public static double pretCurent(Tribuna t){
        //pragurile pretului dinamic, in functie de gradul de ocupare
        if(t.getGradOcupare()<=0.5)
            return t.getPretInitial();
        else if(t.getGradOcupare()>0.5 && t.getGradOcupare()<=0.8)
            return t.getPretInitial()*1.2;
        return t.getPretInitial()*1.5;
    }
    public static double pretCurent(Tribuna t,String zi) throws ExceptieDateInvalide{
        return pretCurent(t)*factorZi(zi);
    }
    public static double pretWeekend(Tribuna t) throws  ExceptieDateInvalide{
        // biletul pentru intreg weekend-ul va avea o reducere(20%) fata de 3 zile luate separat
        double pretTotal=pretCurent(t,"Vineri")+ pretCurent(t,"Sambata")+ pretCurent(t,"Duminica");

        return pretTotal-0.2*pretTotal;
    }
}
