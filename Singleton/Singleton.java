package Singleton;

public final class Singleton{
    private static Singleton instance = null;

    private int x;
    private int y;
    private String author = "Inconnu";

    private Singleton(){
        super();
    }

    private Singleton(int x, int y){
        this.x = x;
        this.y = y;
    }
    private Singleton( int x, int y, String author){
        this.x = x;
        this.y = y;
        this.author = author;
    }

    public static Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        }
        return instance;
    }

    public static Singleton getInstance(int x, int y){
        if(instance == null){
            instance = new Singleton(x, y);
        }
        return instance;
    }

    public static Singleton getInstance(int x, int y, String author){
        if (instance == null){
            instance = new Singleton(x,y,author);
        }
        return instance;

    }



    public int somme(int x, int y){
        return x + y;
    }
    public float moyenne(int x, int y){
        return (x + y) / 2.0f;
    }

    public void afficher(){
        if (author == "Inconnu") {
            System.out.println("je suis x et ma valeur est  = " + x + ", je suis  y et ma valeur est  = " + y);
            
        }
        System.out.println("je suis x et ma valeur est  = " + x + ", je suis  y et ma valeur est  = " + y + ", mon auteur est " + author);
    }   

    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Clonage de Singleton n'est pas autorisé");
    }
}