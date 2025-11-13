public class personaje{

    private String nombre;
    private int poder;
    private int vida;
    //constructor

    public personaje(String nombre, int poder, int vida){
        this.nombre=nombre;
        this.poder=poder;
        this.vida=vida;
    }
    public void atacar(personaje enemigo){

        System.out.println(nombre + " ataca " + enemigo.nombre + " le ha cuasado " + poder + " de daño ");
        enemigo.vida-=poder;
        if (enemigo.vida < 0) {
            enemigo.vida= 0;

            
        }

    
    }public void mostrarEstado(){
        System.out.println(nombre + " tiene " + vida + " puntos de vida ");
    }
    public boolean estaVivo(){
        boolean estaVivo;

        if (vida > 0) {
            estaVivo = true;
        
            
        } else {
            estaVivo = false;

        }
        return estaVivo;

    }
    public String getNombre(){
        return nombre;
    }  
  
      public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public int getPoder(){
        return poder;

    }public void setPoder(int poder){
        this.poder=poder;
    }
    public int getVida(){
        return vida;
    }
    public void setVida(int vida){
        this.vida=vida;
        
    }
}  
    



    

    
