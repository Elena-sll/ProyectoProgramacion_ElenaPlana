package Programas;
public class Main {

    public static void main(String[] args) {

        // 1) Crear cuenta
        Cuenta c1 = new Cuenta("ES1234567890", 100f);

        // 2) Mostrar
        System.out.println("=== Estado inicial ===");
        c1.mostrarCuenta();

        // 3) Ingresar
        System.out.println("\n=== Ingreso 50 ===");
        c1.ingresarDinero(50f);
        c1.mostrarCuenta();

        // 4) Extraer
        System.out.println("\n=== Extracción 20 ===");
        c1.extraerDinero(20f);
        c1.mostrarCuenta();

        // 5) (Opcional) Pruebas para ver excepciones (útil en Debug)
        // Descomenta para comprobar:
        /*
        c1.ingresarDinero(-10f);   // Debe lanzar excepción
        c1.extraerDinero(9999f);   // Debe lanzar excepción
        */
    }
}
