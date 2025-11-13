public class Battle {
    public static void main(String[] args) {
        Heroe myHeroe = new Heroe("Tanjiro", 15, 200);
        Villano Elvillano = new  Villano("Enmu", 30, 255);
        System.out.println("=========================================================");
        System.out.println("Comienza la  batalla entre " + myHeroe.getNombre() + " y " + Elvillano.getNombre());
        System.out.println();
        myHeroe.atacar(Elvillano);
        myHeroe.atacar(Elvillano);
        System.out.println();
        Elvillano.atacar(myHeroe);
        Elvillano.atacar(myHeroe);
        myHeroe.atacar(Elvillano);
        System.out.println();
        Elvillano.atacar(myHeroe);
        Elvillano.atacar(myHeroe);
        System.out.println();
        System.out.println("Estado de tanjiro");
        myHeroe.mostrarEstado();
        System.out.println("Tajiro cambia de su respiracion  de  aire a agua para  aumentar su poder en la pelea");
        myHeroe.combioRespiracion();
        System.out.println();
        myHeroe.atacar(Elvillano);
        myHeroe.atacar(Elvillano);
        System.out.println();
        Elvillano.atacar(myHeroe);
        Elvillano.atacar(myHeroe);
        myHeroe.mostrarEstado();
        myHeroe.poderdeCorteprofundo(Elvillano);
        myHeroe.poderdeCorteprofundo(Elvillano);
        Elvillano.mostrarEstado();
        System.out.println();
        System.out.println("Estado de "+ Elvillano.getNombre());
        System.out.println("Enmu busca gente a su alrededor para devorar su sangre");
        Elvillano.consumeSangre();
        System.out.println();
        System.out.println(myHeroe.getNombre()+"cambia a respiracion de rayo");
        myHeroe.combioRespiracion();
        System.out.println();
        myHeroe.poderdeCorteprofundo(Elvillano);
        Elvillano.mostrarEstado();
        Elvillano.tecnicaDesangre();
        Elvillano.atacar(myHeroe);
        myHeroe.mostrarEstado();
        System.out.println();
        System.out.println("====RESULTADO FINAL====");
        myHeroe.mostrarEstado();
        Elvillano.mostrarEstado();
        System.out.println();
        if (myHeroe.estaVivo()&& !Elvillano.estaVivo()) {
            System.out.println(myHeroe.getNombre() + " ha ganado la batalla");
            
        }else if (Elvillano.estaVivo()&& !myHeroe.estaVivo()) {
            System.out.println(Elvillano.getNombre() + " ha ganado la batalla");
            
        }else{
            System.out.println("siguen luchando");
        }





    }  



}
