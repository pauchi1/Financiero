package com.krakedev.financiero.TestJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestDepositar {

	private Banco banco;
	private Cuenta cuenta;

	@BeforeEach
	public void setUp() {
		banco = new Banco();
		Cliente cliente = new Cliente("1723456789", "Carlos", "Pérez");
		cuenta = banco.crearCuenta(cliente);
	}

	@Test
	public void testDepositoValido() {
		boolean resultado = banco.depositar(150.50, cuenta);

		assertTrue(resultado);
		assertEquals(150.50, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testDepositosAcumulados() {
		assertTrue(banco.depositar(100.0, cuenta));
		assertTrue(banco.depositar(50.0, cuenta));

		assertEquals(150.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testMontoCeroNoValido() {
		boolean resultado = banco.depositar(0.0, cuenta);

		assertFalse(resultado);
		assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testMontoNegativoNoValido() {
		boolean resultado = banco.depositar(-25.0, cuenta);

		assertFalse(resultado);
		assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testCuentaNulaNoValida() {
		boolean resultado = banco.depositar(100.0, null);

		assertFalse(resultado);
	}
}
