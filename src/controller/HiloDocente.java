package controller;

import model.DocenteRegistro;
import view.VistaConsola;

/**
 * Hilo que representa a un docente registrando 10 notas sobre 10
 * para cada uno de los 30 estudiantes.
 * Aplica sincronización para evitar mezcla de salida en consola.
 */
public class HiloDocente extends Thread {

	private final DocenteRegistro registro;
	private final VistaConsola vista;

	public HiloDocente(DocenteRegistro registro, VistaConsola vista) {
		super(registro.getNombreDocente());
		this.registro = registro;
		this.vista = vista;
	}

	@Override
	public void run() {
		double[][] matriz = registro.getMatriz();
		int[] recuperaciones = registro.getTrabajosRecuperacion();

		for (int estudiante = 0; estudiante < DocenteRegistro.NUM_ESTUDIANTES; estudiante++) {
			for (int notaIdx = 0; notaIdx < DocenteRegistro.NUM_NOTAS; notaIdx++) {
				double nota = generarNota();
				// Regla de negocio: si alguna nota <= 2, se solicita un nuevo trabajo y se registra una nueva nota
				while (nota <= 2.0) {
					recuperaciones[estudiante]++;
					nota = generarNota();
				}
				matriz[estudiante][notaIdx] = nota;
			}
		}

		registro.calcularEstadisticas();
		vista.imprimirReporteDocente(registro);
	}

	private double generarNota() {
		return Math.round((Math.random() * 10.0) * 10.0) / 10.0;
	}

	public DocenteRegistro getRegistro() {
		return registro;
	}
}
