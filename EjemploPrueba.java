
public class EjemploPrueba {
    public static void main(String[] args) {
        System.out.println("Prueba V1 (Iterativa) de 5: " + Factorial.calcular(5));
    }
}

class Factorial {
    public static long calcular(int n) {
       long res = 1;
        for (int i = 1; i <= n; i++) {
            res *= i;
        }
        return res;
    }
}
