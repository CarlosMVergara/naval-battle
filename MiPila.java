// import javax.management.ConstructorParameters;

/**
 * MiPila
 */

 //pila tiene tope, maximo, arreglo
public class MiPila {
    private int tope;
    private int max;
    private Barco[] puerto;

    public MiPila(int t){
        puerto= new Barco[t];
        max=t;
        tope= -1;
    }

    public int saberPila(){
        int estatus = -1;
        if (tope==-1){
           System.out.println("La pila está vacía");
        } else if(tope==max-1){
            System.out.println("La pila está llena");
            estatus = 1;
        } else if (tope<max-1){
            System.out.println("La pila aun tiene espacios");
            estatus =0;
        }

        return estatus;
    }

    public void pop(){
        if (tope==-1){
            System.out.println("Underflow La pila está vacía ");
        }else{
            puerto[tope]=null;
            tope=-1;

        }
    }
    
    public void push(Barco x){
        if (tope==max-1){
            System.out.println("Overflow, la pila está llena");
        }else {
            tope++;
            puerto[tope]= x;
            

        }
    }

}