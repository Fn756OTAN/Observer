public class Main{
    public static void main(String[] Args){
        EjemploObservavble observable = new EjemploObservavble();
        observable.addObserver(new EjemploObserver());
        observable.addObserver(new Ejemplo2Observer());
        observable.notifyObserver();

        observable.addObserver(new Ejemplo3Observer());

        observable.notifyObserver();
    }
}