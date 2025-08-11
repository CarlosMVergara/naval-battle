import java.util.Stack;
/**
 * Main
 */
public class Main {
    private MiPila pila;
    public static void main(String[] args) {
        MiPila pila = new MiPila(4);
        pila.saberPila();
        pila.pop();

        Barco acorazado = new Barco(2,1);
        Barco destructor = new Barco(2,2);
        Barco submarino = new Barco(3,1);

        submarino.agregar(submarino);


        pila.push(acorazado);
        pila.saberPila();
        pila.push(submarino);
        pila.saberPila();
        pila.push(destructor);
        pila.push(acorazado);
        pila.saberPila();
        pila.push(acorazado);
        pila.saberPila();

        pila.pop();
        pila.pop();
        pila.pop();
        pila.pop();


    }
}