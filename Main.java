public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("070854", "David Buendia", 500000);

        cuenta.mostrarDatos();
        cuenta.depositar(200000);
        cuenta.retirar(100000);
        cuenta.retirar(800000);
        cuenta.mostrarDatos();
    }
}
