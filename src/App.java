
public class App {
public static void main(String[] args) {
    System.out.print("Introduzca un número entero mayor que 1: ");
    int max =Integer.parseInt(System.console().readLine());
    int contador =0;
    int suma = 0;
    int siguiente = 0;
    while(siguiente<=max){
        siguiente = 3;
        suma+=siguiente;
        System.out.print(siguiente+" ");
    }
    System.out.printf("Desde 1 hasta %d hay %d múltiplos de %d y suman %d.", max, contador, 3, suma);
    
}
}