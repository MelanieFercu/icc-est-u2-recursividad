public class App {
    public static void main(String[] args) throws Exception {
        //runEjemplo1();
        //runEjemplo2();
        //runEjemplo3();
        runEjemplo4();
    }

    /**
     * Metodo para validar un texto palindromo
     */
    private static void runEjemplo4(){
        String texto = "radar";
        boolean res = isPalindromo(texto, 0, texto.length() - 1);
        System.out.println("El texto es palindromo: " + (res ? "Si" : "No"));
    }
    

    private static boolean isPalindromo(String texto, int inicio, int fin) {
        //Caso base
        if(inicio >= fin){
            return true;
        }
        if(texto.charAt(inicio) != texto.charAt(fin)){
            return false;
        }
        return isPalindromo(texto, inicio + 1, fin - 1);
        
    }

    /**
     *Maximo de un arreglo
     */
    private static void runEjemplo3(){
        int[] arr = new int[] { 10, 9, 5, 6, 3, 11, 22, 4};
        int indice = 0;
        int max = maximo(arr, indice);
        System.out.println("El numero maximo del arreglo es: " + max);
    }

    private static int maximo(int[] arr, int indice) {
        if (arr == null || arr.length == 0){
            throw new IllegalAccessError("Arreglo no debe estar vacio");
        }
        if (indice == arr.length - 1){
            return arr[indice];
        }
        int maxRestante = maximo(arr, indice + 1);
        return Math.max(arr[indice], maxRestante);
    }

    /**
     * Contar los digitos
     * Vamos a llamar a met recursivo
     * contarDigitos(num)
     * 7351 -> 4
     */
    private static void runEjemplo2(){
        int numero = 7351;
        int respuesta = contarDigitos(numero);
        System.out.println("El total de digitos del numero es: " + numero + " es: " + respuesta);
    }
    private static int contarDigitos(int numero) {
        if (numero >= 0 && numero < 10){
            return 1;
        } 
        return 1 + contarDigitos(numero/10);


    }




    /**
     * Suma de enteros consecutivos
     * Vamos a llamar a met recursivo
     * sumaEnteros(num)
     * 5 -> 5+4+3+2+1= 15
     */
    private static void runEjemplo1(){
        int numero = 5;
        int respuesta = sumaEnteros(numero);
        System.out.println("La suma de enteros del numero " + numero + " es: " + respuesta);
    }

    private static int sumaEnteros(int numero) {
        if (numero == 1){
            return 1;
        } else {
            int respuesta = numero + sumaEnteros(numero - 1);
            System.out.println(respuesta);
            return respuesta;
        }
    }
}
