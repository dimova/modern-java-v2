package com.modernjava.unnamedvariables;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UnnamedVariablesTest {

	@Test
	void demonstrateExceptionHandlingPrintsParsedIntegersForValidAndInvalidValues() {
		PrintStream originalOut = System.out;
		ByteArrayOutputStream output = new ByteArrayOutputStream();
		System.setOut(new PrintStream(output));

		try {
			UnnamedVariables.demonstrateExceptionHandling();
		} finally {
			System.setOut(originalOut);
		}

		String consoleOutput = output.toString();
		assertAll(
				() -> assertTrue(consoleOutput.contains("=== Multiple Unnamed Variables ===")),
				() -> assertTrue(consoleOutput.contains("Failed to parse: divide")),
				() -> assertTrue(consoleOutput.contains("Parsed integers: [123, null, 10]"))
		);
	}

	@Test
	void demonstrateExceptionHandlingDoesNotThrowWhenInputContainsInvalidNumber() {
		PrintStream originalOut = System.out;
		ByteArrayOutputStream output = new ByteArrayOutputStream();
		System.setOut(new PrintStream(output));

		Throwable thrown = null;
		try {
			UnnamedVariables.demonstrateExceptionHandling();
		} catch (Throwable t) {
			thrown = t;
		} finally {
			System.setOut(originalOut);
		}

		assertFalse(thrown != null);
	}
}