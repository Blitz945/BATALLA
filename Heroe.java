public class Heroe extends personaje {
    public Heroe(String nombre,int poder, int vida){
     super(nombre, poder, vida);//llama al contructor de personajes

        
    }    
     public void combioRespiracion(){    
      setPoder(getPoder() + 20);
      System.out.println(getNombre()+ " aumento su poder y ahora tiene " + getPoder());
      setVida(getVida() + 15);
      System.out.println(getNombre()+ " Aumento su vida y ahora tiene " + getVida());
    }    
  //poder especial del heroe
    public void poderdeCorteprofundo(personaje enemigo){
        enemigo.setVida(enemigo.getVida() - 45);
        System.out.println(getNombre() + " realiza su tecnica especial y le quita 45 de vida a " +  enemigo.getNombre()); 
        
    }
    
        
    
}
