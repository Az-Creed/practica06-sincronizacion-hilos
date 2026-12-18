package view;

import controller.HiloDocente;
import model.DocenteRegistro;

/**
 * Clase principal - Práctica 06: Sincronización de hilos y bloqueos.
 * Universidad Politécnica Salesiana - Computación
 */
public class Main {

	private static final int NUM_DOCENTES = 5;

	public static void main(String[] args) {
		Object lockImpresion = new Object();
		VistaConsola vista = new VistaConsola(lockImpresion);
		HiloDocente[] hilos = new HiloDocente[NUM_DOCENTES];

		for (int i = 0; i < NUM_DOCENTES; i++) {
			DocenteRegistro registro = new DocenteRegistro("DOCENTE " + (i + 1));
			hilos[i] = new HiloDocente(registro, vista);
			hilos[i].start();
		}

		// Bloqueo/espera controlada para asegurar que todos los docentes finalicen
		for (int i = 0; i < NUM_DOCENTES; i++) {
			try {
				hilos[i].join();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Hilo interrumpido: " + hilos[i].getName());
			}
		}

		System.out.println("Todos los hilos de docentes han finalizado correctamente.");
	}
}
