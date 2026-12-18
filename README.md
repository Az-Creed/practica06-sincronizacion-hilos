# Práctica 06: Sincronización de hilos y bloqueos

**Universidad Politécnica Salesiana (UPS) – Quito, Ecuador**  
**Carrera:** Computación  
**Asignatura:** Programación Aplicada  
**Estudiante:** Alessandro Montesinos  
**Docente:** Ing. Daniel Díaz MSc  

## Estructura MVC
- `src/model/DocenteRegistro.java`: Matriz `[30][12]` por docente, cálculo de promedios, estados (`APROBADO`, `SUSPENSO`, `REPROBADO`) y porcentajes.
- `src/controller/HiloDocente.java`: Hilo (`Thread`) que registra 10 notas sobre 10 para 30 estudiantes y solicita nuevo trabajo cuando una nota es `<= 2.0`.
- `src/view/VistaConsola.java`: Impresión sincronizada (`synchronized`) por docente en consola.
- `src/view/Main.java`: Creación, ejecución concurrente y espera (`join()`) de los 5 hilos docentes.

## Ejecución
Importar en Eclipse como *Existing Projects into Workspace* y ejecutar `view.Main`.
