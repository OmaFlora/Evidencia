import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Doctor {
    private final Map<String, String> doctorsList;
    private final String fileName = "doctors.txt";

    public Doctor() {
        this.doctorsList = new HashMap<>();
        this.load();
    }

    public void start() {
        int option;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("\n-------- Gestion de Doctores -------");
            System.out.println("1. Crear registro nuevo");
            System.out.println("2. Lista de doctores");
            System.out.println("3. Eliminar doctor");
            System.out.println("4. Salir y guardar");
            System.out.print("Elige una opción: ");
            try {
                option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {
                    case 1:
                        System.out.print("Escriba el nombre del Doctor: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Escriba la especialidad del Doctor: ");
                        String especialidad = scanner.nextLine();

                        createDoctor(nombre, especialidad);

                        System.out.println("\n------------------------------------");
                        break;
                    case 2:
                        list();
                        System.out.println("\n------------------------------------");
                        break;
                    case 3:
                        list();
                        System.out.println("Escriba el Identificador del Doctor que desee eliminar: ");
                        String number = scanner.nextLine();

                        delete(number);

                        System.out.println("\n------------------------------------");
                        break;
                    case 4:
                        System.out.println("Guardando lista de Doctores en el archivo...");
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
                String[] parts = line.split(":", 3);
                if (parts.length == 3) {
                    String idNumber = parts[0].trim();
                    String name = parts[1].trim();
                    String speciality = parts[2].trim();
                    String title = name + " : " + speciality;
                    this.doctorsList.put(idNumber, title);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Lista de Doctores no encontrada. Se creará una nueva");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, String> entry : this.doctorsList.entrySet()) {
                writer.write(entry.getKey() + " : " + entry.getValue() + "\n");
            }
            System.out.println("Cambios guardados en el archivo '" + fileName + "' correctamente");
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public void createDoctor(String name, String speciality) {
        String idNumber;
        if (doctorsList.isEmpty()){
            idNumber = "1";
        }   else {
            String[] lastIndex = doctorsList.keySet().toString().split(",");
            lastIndex[0] = lastIndex[0].replace('[',' ');
            lastIndex[lastIndex.length - 1] = lastIndex[lastIndex.length - 1].replace(']', ' ');
            int prevId = Integer.parseInt(lastIndex[lastIndex.length - 1].trim()) + 1;
            idNumber = Integer.toString(prevId);
        }
        String title = name + " : " + speciality;
        doctorsList.put(idNumber, title);
        System.out.println("Doctor añadido correctamente");
    }

        public void list() {
            if (doctorsList.isEmpty()) {
                System.out.println("La lista está vacía");
                return;
            }
            System.out.println("Lista de Doctores:");
            for (Map.Entry<String, String> entry : doctorsList.entrySet()) {
                String[] name = entry.getValue().split(":", 2);
                System.out.println(" Id: " + entry.getKey() + " - Dr. " + name[0].trim() + " especialista en " + name[1].trim());
            }
        }

    public void delete(String number) {
        if (doctorsList.containsKey(number)) {
            String removed = doctorsList.remove(number);
            String[] removedName = removed.split(":", 0);
            System.out.println("Doctor '" + removedName[0].trim() + "' eliminado correctamente");
        } else {
            System.out.println("El identificador del doctor no se encontró en la lista. No se pudo eliminar.");
        }
    }

    public String getDoctor(String idDoctor) {
        String[] id = doctorsList.get(idDoctor).split(":", 0);
        return id[0].trim();
    }

    public boolean emptyDoctor() {
        System.out.println("No hay registros de doctores");
        return doctorsList.isEmpty();
    }
}
