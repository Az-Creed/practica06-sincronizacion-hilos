package view;

import model.DocenteRegistro;

/**
 * Vista encargada de imprimir las tablas de cada docente de forma sincronizada.
 */
public class VistaConsola {

	private final Object lockImpresion;

	public VistaConsola(Object lockImpresion) {
		this.lockImpresion = lockImpresion;
	}

	public void imprimirReporteDocente(DocenteRegistro registro) {
		synchronized (lockImpresion) {
			System.out.println("========================================================================================================================");
			System.out.println(registro.getNombreDocente());
			System.out.println("========================================================================================================================");
			System.out.printf("%-14s", "ESTUDIANTE");
			for (int n = 1; n <= DocenteRegistro.NUM_NOTAS; n++) {
				System.out.printf("%-7s", "NOTA" + n);
			}
			System.out.printf("%-10s %-12s %-10s%n", "PROMEDIO", "ESTADO", "RECUP.");

			double[][] m = registro.getMatriz();
			int[] rec = registro.getTrabajosRecuperacion();

			for (int i = 0; i < DocenteRegistro.NUM_ESTUDIANTES; i++) {
				System.out.printf("%-14s", "estudiante" + (i + 1));
				for (int j = 0; j < DocenteRegistro.NUM_NOTAS; j++) {
					System.out.printf("%-7.1f", m[i][j]);
				}
				int estadoCod = (int) m[i][11];
				System.out.printf("%-10.1f %-12s %-10d%n", m[i][10], registro.getTextoEstado(estadoCod), rec[i]);
			}

			System.out.println();
			System.out.printf("Promedio total:   %.2f/100%n", registro.getPromedioTotal());
			System.out.printf("%% de Aprobados:   %.2f%%%n", registro.getPorcentajeAprobados());
			System.out.printf("%% de Suspensos:   %.2f%%%n", registro.getPorcentajeSuspensos());
			System.out.printf("%% de Reprobados:  %.2f%%%n", registro.getPorcentajeReprobados());
			System.out.println("************************************************************************************************************************");
			System.out.println();
		}
	}
}
