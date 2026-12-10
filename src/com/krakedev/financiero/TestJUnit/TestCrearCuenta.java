package com.krakedev.financiero.TestJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestCrearCuenta {

	private Banco banco;
	private Cliente cliente;

	@BeforeEach
	public void setUp() {
		banco = new Banco();
		cliente = new Cliente("1723456789", "Carlos", "Pérez");
	}

	@Test
	public void testCrearCuentaAhorrosCorrectamente() {
		Cuenta cuenta = banco.crearCuenta(cliente);

		assertNotNull(cuenta);
		assertEquals("A", cuenta.getTipo());
		assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
		assertEquals(cliente, cuenta.getPropietario());
	}

	@Test
	public void testIncrementoCodigoUnicoEntreCuentas() {
		Cuenta cuenta1 = banco.crearCuenta(cliente);
		Cuenta cuenta2 = banco.crearCuenta(cliente);

		assertNotNull(cuenta1.getId());
		assertNotNull(cuenta2.getId());
		assertEquals(false, cuenta1.getId().equals(cuenta2.getId()));
	}
}
