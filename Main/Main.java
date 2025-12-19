package Main;
import Singleton.Singleton;

public class Main {
    public static void main(String[] args) {
        Singleton singleton1 = Singleton.getInstance(5, 10, "IDRISS TAGNY");
        singleton1.afficher();

        Singleton singleton2 = Singleton.getInstance(20, 30);
        singleton2.afficher();

        System.out.println("Somme de 3 et 7 : " + singleton1.somme(3, 7));
        System.out.println("Moyenne de 4 et 8 : " + singleton1.moyenne(4, 8));

        System.out.println("singleton1 et singleton2 sont-ils identiques ? " + (singleton1 == singleton2));
    }
}
