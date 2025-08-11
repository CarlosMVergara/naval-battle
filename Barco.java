/**
 * Barco
 */
public class Barco {

    private String nombre;
    private int cordenadax;
    private int cordenaday;
    private int[][] tablero;
    private int[][] espacio;

    public Barco(int filas, int columnas){
        tablero = new int[10][10];
        espacio = new int[filas][columnas];
    }

    public void setNombre(String nombre){
        this.nombre = nombre;

    }

    public void agregar(Barco barco){
        for(int i=0; i<tablero.length;i++){
            System.out.println();
            for (int j = 0; j < tablero[0].length; j++) {
              
                if (tablero[i][j]==0) {
                   
                }
                System.out.print(" " + tablero[i][j]);
            }
        }
    }
    
}