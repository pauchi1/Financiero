package com.krakedev.financiero.servicios;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {

	private int ultimoCodigo = 1000;
	
	public Banco() {
		
	}

	public int getUltimoCodigo() {
		return ultimoCodigo;
	}

	public void setUltimoCodigo(int ultimoCodigo) {
		this.ultimoCodigo = ultimoCodigo;
	}
	
	public Cuenta crearCuenta(Cliente cliente) {
		String codigoStr = ultimoCodigo + "";
		ultimoCodigo++;

		Cuenta cuenta = new Cuenta(codigoStr);
		cuenta.setTipo("A");
		cuenta.setPropietario(cliente);

		return cuenta;
	}
	
	public boolean depositar(double monto, Cuenta cuenta) {
		if (monto > 0 && cuenta != null) {
			double nuevoSaldo = cuenta.getSaldoActual() + monto;
			cuenta.setSaldoActual(nuevoSaldo);
			return true;
		} else {
			return false;
		}
	}
	
	public boolean retirar(double monto, Cuenta cuenta) {
		if (monto > 0 && cuenta != null && monto <= cuenta.getSaldoActual()) {
			double nuevoSaldo = cuenta.getSaldoActual() - monto;
			cuenta.setSaldoActual(nuevoSaldo);
			return true;
		} else {
			return false;
		}
	}
	
	public boolean transferir(double monto, Cuenta origen, Cuenta destino) {
		if (origen == null || destino == null || origen == destino) {
			return false;
		}

		boolean retiroExitoso = retirar(monto, origen);
		if (!retiroExitoso) {
			return false;
		}

		boolean depositoExitoso = depositar(monto, destino);
		if (!depositoExitoso) {
			depositar(monto, origen);
			return false;
		}

		return true;
	}
}
