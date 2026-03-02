package Programas;
public class Cuenta {

    private String numeroCuenta;
    private float saldo;

    public Cuenta(String numeroCuenta, float saldo) {
        if (numeroCuenta == null || numeroCuenta.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de cuenta no puede estar vacío");
        }
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }

        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void ingresarDinero(float importe) {
        if (importe <= 0) {
            throw new IllegalArgumentException("El importe a ingresar debe ser mayor que 0");
        }
        saldo += importe;
    }

    public void extraerDinero(float importe) {
        if (importe <= 0) {
            throw new IllegalArgumentException("El importe a extraer debe ser mayor que 0");
        }
        if (importe > saldo) {
            throw new IllegalArgumentException("No se puede extraer más dinero del saldo disponible");
        }
        saldo -= importe;
    }

    public void mostrarCuenta() {
        System.out.println("Numero de cuenta: " + numeroCuenta);
        System.out.println("Saldo: " + saldo);
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de cuenta no puede estar vacío");
        }
        this.numeroCuenta = numeroCuenta;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }
        this.saldo = saldo;
    }
}
