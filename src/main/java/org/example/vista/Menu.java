package org.example.vista;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import org.example.dao.AlumnoDAO;
import org.example.dao.ProfesorDAO; // Importamos el nuevo DAO
import org.example.modelo.Alumno;
import org.example.modelo.Profesor; // Importamos el nuevo Modelo

public class Menu {
    static AlumnoDAO alumnoDAO = new AlumnoDAO();
    static ProfesorDAO profesorDAO = new ProfesorDAO(); // DAO de Profesores
    static BufferedReader leer;

    public Menu() {
        super();
    }

    // ================= MÓDULO ALUMNOS =================
    private static void inscribir() throws IOException {
        Alumno alumno = new Alumno(); // Buena práctica: instanciar localmente para evitar sobreescribir datos anteriores
        System.out.print("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.print("Curp: ");
        alumno.setCurp(leer.readLine());
        System.out.print("Número de Expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("Grupo: ");
        alumno.setGrupo(leer.readLine());
        System.out.print("Promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));
        alumnoDAO.inscribirAlumno(alumno);
    }

    private static void mostrarAlumnos() {
        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumno();
        System.out.println("========== LISTA DE ALUMNOS ==========");
        for(Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
    }

    private static void actualizarALumno() {}
    private static void bajaAlumno() {}
    private static void buscarAlumno() {}


    // ================= MÓDULO PROFESORES =================
    private static void registrarProfesor() throws IOException {
        Profesor profesor = new Profesor();
        System.out.println("=== Registro de Nuevo Profesor ===");
        System.out.print("Nombre: ");
        profesor.setNombre(leer.readLine());
        System.out.print("Curp: ");
        profesor.setCurp(leer.readLine());
        System.out.print("Número de Empleado: ");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.print("Departamento: ");
        profesor.setDepartamento(leer.readLine());
        System.out.print("Salario: ");
        profesor.setSalario(Double.parseDouble(leer.readLine()));

        profesorDAO.registrarProfesor(profesor);
    }

    private static void mostrarProfesores() {
        ArrayList<Profesor> profesores = profesorDAO.extraerProfesores();
        System.out.println("========== LISTA DE PROFESORES ==========");
        if(profesores.isEmpty()) {
            System.out.println("No hay profesores registrados.");
        } else {
            for(Profesor prof : profesores) {
                System.out.println(prof);
            }
        }
    }


    // ================= VISTA PRINCIPAL =================
    public static void menu() throws IOException {
        int salir = 0;

        do {
            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("1.- Inscribir Alumno");
            System.out.println("2.- Mostrar Alumnos");
            System.out.println("3.- Registrar Profesor"); // Nueva opción
            System.out.println("4.- Mostrar Profesores");   // Nueva opción
            System.out.println("5.- Actualizar Alumno");
            System.out.println("6.- Dar de baja Alumno");
            System.out.println("7.- Buscar Alumno");
            System.out.println("8.- Salir");
            System.out.println("====================================");
            System.out.print("Elige tu Opción: ");

            try {
                salir = Integer.parseInt(leer.readLine());
                switch (salir) {
                    case 1:
                        inscribir();
                        break;
                    case 2:
                        mostrarAlumnos();
                        break;
                    case 3:
                        registrarProfesor();
                        break;
                    case 4:
                        mostrarProfesores();
                        break;
                    case 5:
                        actualizarALumno();
                        break;
                    case 6:
                        bajaAlumno();
                        break;
                    case 7:
                        buscarAlumno();
                        break;
                    case 8:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción Inválida");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número válido.");
                salir = 0; // Evita que se rompa el ciclo si meten texto
            }
        } while(salir != 8);
    }

    static {
        leer = new BufferedReader(new InputStreamReader(System.in));
    }
}