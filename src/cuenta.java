public class Cuenta {
    private String numero;
    private String titular;
    private float saldo;

    // Constructor
    public Cuenta(String numero, String titular, float saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    // --- Métodos Getter y Setter ---
    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    // --- Lógica de Negocio ---

    // Método para ingresar dinero (Aquí está la validación que pediste)
    public void ingresar(float cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad; // Es lo mismo que poner: saldo = saldo + cantidad;
            System.out.println("Ingreso exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("No se puede ingresar montos negativos o cero");
        }
    }

    // Método para retirar dinero
    public void retirar(float cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede retirar montos negativos");
        } else {
            if (saldo >= cantidad) {
                saldo = saldo - cantidad;
                System.out.println("Se retiro correctamente");
                System.out.println("Su nuevo saldo es: " + saldo);
            } else {
                System.out.println("No puede retirar la cantidad");
                System.out.println("Saldo insuficiente");
                System.out.println("Saldo actual: " + getSaldo());
            }
        }
    }
}