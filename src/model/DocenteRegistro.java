package model;

/**
 * Modelo que almacena la matriz [30][12] de un docente:
 * - Columnas 0..9: 10 notas sobre 10
 * - Columna 10: promedio sobre 100
 * - Columna 11: código de estado (1=APROBADO, 2=SUSPENSO, 3=REPROBADO)
 */
public class DocenteRegistro {

	public static final int NUM_ESTUDIANTES = 30;
	public static final int NUM_NOTAS = 10;

	private final String nombreDocente;
	private final double[][] matriz; // [30][12]
	private final int[] trabajosRecuperacion;
	private double promedioTotal;
	private int aprobados;
	private int suspensos;
	private int reprobados;

	public DocenteRegistro(String nombreDocente) {
		this.nombreDocente = nombreDocente;
		this.matriz = new double[NUM_ESTUDIANTES][12];
		this.trabajosRecuperacion = new int[NUM_ESTUDIANTES];
	}

	public int determinarEstado(double promedio) {
		if (promedio >= 70.0) {
			return 1; // APROBADO
		} else if (promedio >= 65.0 && promedio < 70.0) {
			return 2; // SUSPENSO
		} else {
			return 3; // REPROBADO
		}
	}

	public String getTextoEstado(int codigo) {
		switch (codigo) {
		case 1:
			return "APROBADO";
		case 2:
			return "SUSPENSO";
		default:
			return "REPROBADO";
		}
	}

	public void calcularEstadisticas() {
		double sumaPromedios = 0.0;
		aprobados = 0;
		suspensos = 0;
		reprobados = 0;

		for (int i = 0; i < NUM_ESTUDIANTES; i++) {
			double sumaNotas = 0.0;
			for (int j = 0; j < NUM_NOTAS; j++) {
				sumaNotas += matriz[i][j];
			}
			// 10 notas sobre 10 -> promedio sobre 100 equivale a la suma de las 10 notas
			double promedioSobre100 = sumaNotas;
			matriz[i][10] = promedioSobre100;
			int estado = determinarEstado(promedioSobre100);
			matriz[i][11] = estado;
			sumaPromedios += promedioSobre100;

			if (estado == 1) {
				aprobados++;
			} else if (estado == 2) {
				suspensos++;
			} else {
				reprobados++;
			}
		}

		this.promedioTotal = sumaPromedios / NUM_ESTUDIANTES;
	}

	public String getNombreDocente() {
		return nombreDocente;
	}

	public double[][] getMatriz() {
		return matriz;
	}

	public int[] getTrabajosRecuperacion() {
		return trabajosRecuperacion;
	}

	public double getPromedioTotal() {
		return promedioTotal;
	}

	public int getAprobados() {
		return aprobados;
	}

	public int getSuspensos() {
		return suspensos;
	}

	public int getReprobados() {
		return reprobados;
	}

	public double getPorcentajeAprobados() {
		return (aprobados * 100.0) / NUM_ESTUDIANTES;
	}

	public double getPorcentajeSuspensos() {
		return (suspensos * 100.0) / NUM_ESTUDIANTES;
	}

	public double getPorcentajeReprobados() {
		return (reprobados * 100.0) / NUM_ESTUDIANTES;
	}
}
