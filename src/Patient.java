import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Patient {
    private final Map<String, String> patientList;
    private final String fileName = "patients.txt";

    public Patient() {
        this.patientList = new HashMap<>();
        this.load();
    }

    public void start() {
        int option;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("\n------- Gestion de Pacientes -------");
            System.out.println("1. Crear registro nuevo");
            System.out.println("2. Lista de pacientes");
            System.out.println("3. Eliminar paciente");
            System.out.println("4. Salir y guardar");
            System.out.print("Elige una opción: ");
            try {

                option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {
                    case 1:
                        System.out.print("Escriba el nombre del paciente: ");
                        String nombre = scanner.nextLine();
                        createPatient(nombre);
                        System.out.println("\n------------------------------------");
                        break;
                    case 2:
                        list();
                        System.out.println("\n------------------------------------");
                        break;
                    case 3:
                        list();
                        System.out.println("Escriba el identificador del paciente que desee eliminar: ");
                        String number = scanner.nextLine();
                        delete(number);
                        System.out.println("\n------------------------------------");
                        break;
                    case 4:
                        System.out.println("Guardando lista de pacientes en el archivo...");
                        save();
                        System.out.println("\n------------------------------------");
                        break;
                    default:
                        System.out.println("Opción inválida. Por favor, elige un número del 1 al 4");
                        System.out.println("\n------------------------------------");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número");
                System.out.println("\n------------------------------------");
                scanner.nextLine();
                option = 0;
            }
        } while (option != 4);
    }

    public void load() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    String idNumber = parts[0].trim();
                    String name = parts[1].trim();
                    this.patientList.put(idNumber, name);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Lista de pacientes no encontrada. Se creará una nueva");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, String> entry : this.patientList.entrySet()) {
                writer.write(entry.getKey() + " : " + entry.getValue() + "\n");
            }
            System.out.println("Cambios guardados en el archivo '" + fileName + "' correctamente");
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public void createPatient(String name) {
        String idNumber;
        if (patientList.isEmpty()){
            idNumber = "1";
        }   else {
            String[] lastIndex = patientList.keySet().toString().split(",");
            lastIndex[0] = lastIndex[0].replace('[',' ');
            lastIndex[lastIndex.length - 1] = lastIndex[lastIndex.length - 1].replace(']', ' ');
            int prevId = Integer.parseInt(lastIndex[lastIndex.length - 1].trim()) + 1;
            idNumber = Integer.toString(prevId);
        }
        patientList.put(idNumber, name);
        System.out.println("Paciente añadido correctamente");
    }

    public void list() {
        if (patientList.isEmpty()) {
            System.out.println("La lista está vacía");
            return;
        }
        System.out.println("Lista de Pacientes:");
        for (Map.Entry<String, String> entry : patientList.entrySet()) {
            System.out.println(" Id: " + entry.getKey() + " - Paciente " + entry.getValue());
        }
    }

    public void delete(String number) {
        if (patientList.containsKey(number)) {
            String removed = patientList.remove(number);
            String[] removedName = removed.split(":", 0);
            System.out.println("Paciente '" + removedName[0].trim() + "' eliminado correctamente");
        } else {
            System.out.println("El identificador del paciente no se encontró en la lista. No se pudo eliminar.");
        }
    }

    public String getPatient(String idPatient) {
        String[] id = patientList.get(idPatient).split(":", 0);
        return id[0].trim();
    }

    public boolean emptyPatient() {
        System.out.println("No hay registros de pacientes");
        return patientList.isEmpty();
    }
}
