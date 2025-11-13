public class Villano extends personaje {
    public Villano(String nombre,int poder,int vida){
        super(nombre, poder, vida);

    }
    public void consumeSangre(){
        setVida(getVida() + 25);
        setPoder(getPoder() + 15);
        System.out.println("Ha consumido sangre");
        System.out.println("Vida actual: " + getVida());
        System.out.println("Poder actual: " + getPoder());
    }
        
        

    
    public void  tecnicaDesangre(){
        setPoder(getPoder() + 30);
        setVida(getVida() - 10);
        System.out.println("El villano usa la técnica de desangre (+30 poder, -10 vida)");
    }

    
        
}
