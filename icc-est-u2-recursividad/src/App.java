public class App {
    public static void main(String[] args) throws Exception {
        runEjemplo(1);
    }

    /**
     * Suma de enteros consecutivos
     * Vamos a llamar a met recursivo
     * sumaEnteros(num)
     * 5 -> 5+4+3+2+1= 15
     */


    
    private static void runEjemplo(int i){
        int numero = 5;
        int respuesta = sumaEnteros(numero);
        System.out.println("La suma de enteros del numero " + numero + " es: " + respuesta);
    }

    private static int sumaEnteros(int numero) {
        if (numero == 1){
            return 1;
        } else {
            return numero + sumaEnteros(numero - 1);
        }
    }
}
