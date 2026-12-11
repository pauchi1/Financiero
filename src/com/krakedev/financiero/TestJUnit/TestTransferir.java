package com.krakedev.financiero.TestJUnit;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestTransferir {

	private Banco banco;
	private Cuenta cuentaOrigen;
	private Cuenta cuentaDestino;

	@BeforeEach
	void setUp() {
		banco = new Banco();
		Cliente cliente1 = new Cliente("1723456789", "Carlos", "Pérez");
		Cliente cliente2 = new Cliente("0987654321", "Lucía", "Gómez");

		cuentaOrigen = banco.crearCuenta(cliente1);
		cuentaDestino = banco.crearCuenta(cliente2);

		banco.depositar(300.0, cuentaOrigen);
		banco.depositar(50.0, cuentaDestino);
	}

	@Test
	void deberiaTransferirMontoValidoEntreCuentas() {
		boolean resultado = banco.transferir(120.0, cuentaOrigen, cuentaDestino);

		assertAll(
			() -> assertTrue(resultado),
			() -> assertEquals(180.0, cuentaOrigen.getSaldoActual(), 0.0001),
			() -> assertEquals(170.0, cuentaDestino.getSaldoActual(), 0.0001)
		);
	}

	@Test
	void deberiaFallarCuandoSaldoOrigenEsInsuficiente() {
		boolean resultado = banco.transferir(500.0, cuentaOrigen, cuentaDestino);

		assertAll(
			() -> assertFalse(resultado),
			() -> assertEquals(300.0, cuentaOrigen.getSaldoActual(), 0.0001),
			() -> assertEquals(50.0, cuentaDestino.getSaldoActual(), 0.0001)
		);
	}

	@ParameterizedTest
	@ValueSource(doubles = { 0.0, -20.0 })
	void deberiaFallarConMontosCeroONegativos(double montoInvalido) {
		boolean resultado = banco.transferir(montoInvalido, cuentaOrigen, cuentaDestino);

		assertAll(
			() -> assertFalse(resultado),
			() -> assertEquals(300.0, cuentaOrigen.getSaldoActual(), 0.0001),
			() -> assertEquals(50.0, cuentaDestino.getSaldoActual(), 0.0001)
		);
	}

	@Test
	void deberiaFallarCuandoAlgunaCuentaEsNula() {
		assertAll(
			() -> assertFalse(banco.transferir(50.0, null, cuentaDestino)),
			() -> assertFalse(banco.transferir(50.0, cuentaOrigen, null)),
			() -> assertEquals(300.0, cuentaOrigen.getSaldoActual(), 0.0001),
			() -> assertEquals(50.0, cuentaDestino.getSaldoActual(), 0.0001)
		);
	}

	@Test
	void deberiaFallarCuandoOrigenYDestinoSonLaMismaCuenta() {
		boolean resultado = banco.transferir(50.0, cuentaOrigen, cuentaOrigen);

		assertAll(
			() -> assertFalse(resultado),
			() -> assertEquals(300.0, cuentaOrigen.getSaldoActual(), 0.0001)
		);
	}
}