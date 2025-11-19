public class actividadCarlos {
	private String numeroCuenta;
	private String titular;
	private double saldo;

	public actividadCarlos(String numeroCuenta, String titular, double saldo) {
		this.numeroCuenta = numeroCuenta;
		this.titular = titular;
		this.saldo = saldo;
	}

	public String getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(String numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public void depositar(double monto) {
		if (monto <= 0) {
			System.out.println("El monto a depositar debe ser mayor que 0.");
			return;
		}
		saldo += monto;
	}

	public boolean retirar(double monto) {
		if (monto <= 0) {
			System.out.println("El monto a retirar debe ser mayor que 0.");
			return false;
		}
		if (saldo >= monto) {
			saldo -= monto;
			return true;
		} else {
			System.out.println("Fondos insuficientes para retirar " + monto + ". Saldo actual: " + saldo);
			return false;
		}
	}

	public void mostrarDatos() {
		System.out.println("Número de cuenta: " + numeroCuenta);
		System.out.println("Titular: " + titular);
		System.out.println("Saldo: " + saldo);
	}

	public static void main(String[] args) {
		actividadCarlos cuenta = new actividadCarlos("12345", "Juan Pérez", 1000.0);
		System.out.println("-- Datos iniciales --");
		cuenta.mostrarDatos();

		System.out.println("\n-- Depositando 250.0 --");
		cuenta.depositar(250.0);
		cuenta.mostrarDatos();

		System.out.println("\n-- Retirando 500.0 --");
		cuenta.retirar(500.0);
		cuenta.mostrarDatos();

		System.out.println("\n-- Intentando retirar 1000.0 (debe fallar si fondos insuficientes) --");
		boolean ok = cuenta.retirar(1000.0);
		System.out.println("Retiro exitoso: " + ok);
		cuenta.mostrarDatos();
	}
}

