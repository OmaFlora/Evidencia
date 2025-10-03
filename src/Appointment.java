import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Appointment {
    private final Map<String, String> appointmentList;
    private final String fileName = "appointments.txt";

    Doctor doctor = new Doctor();
    Patient patient = new Patient();

    public Appointment() {
        this.appointmentList = new HashMap<>();
        doctor.load();
        patient.load();
        this.load();
    }

    public void start() {
        int option;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("\n---------- Gestion de Citas --------");
            System.out.println("1. Crear cita nueva");
            System.out.println("2. Lista de citas");
            System.out.println("3. Eliminar cita");
            System.out.println("4. Salir y guardar");
            System.out.print("Elige una opción: ");
            try {
                option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {
                    case 1:
                        String idDoctor;
                        String idPatient;

                        System.out.print("Escriba la fecha de la cita: ");
                        String date = scanner.nextLine();
                        System.out.print("Escriba el motivo de la cita: ");
                        String reason = scanner.nextLine();

                        if (!doctor.emptyDoctor() && !patient.emptyPatient()){
                            doctor.list();
                            System.out.print("Escriba el identificador del doctor: ");
                            idDoctor = scanner.nextLine();
                            patient.list();
                            System.out.print("Escriba el identificador del paciente: ");
                            idPatient = scanner.nextLine();
                        } else  {
                            return;
                        }

                        createAppointment(date, reason, doctor.getDoctor(idDoctor), patient.getPatient(idPatient));

                        System.out.println("\n------------------------------------");
                        break;
                    case 2:
                        list();
                        System.out.println("\n------------------------------------");
                        break;
                    case 3:
                        list();
                        System.out.println("Escriba el identificador de la cita que desee eliminar: ");
                        String number = scanner.nextLine();
                        delete(number);
                        System.out.println("\n------------------------------------");
                        break;
                    case 4:
                        System.out.println("Guardando citas en el archivo...");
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
                String[] parts = line.split(":", 5);
                if (parts.length == 5) {
                    String idAppointment = parts[0].trim();
                    String appointmentDate = parts[1].trim();
                    String appointmentReason = parts[2].trim();
                    String appointmentIdDoctor = parts[3].trim();
                    String appointmentIdPatient = parts[4].trim();
                    String text = appointmentDate + " : " + appointmentReason + " : " + appointmentIdDoctor+" : " + appointmentIdPatient;
                    this.appointmentList.put(idAppointment, text);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Lista de citas no encontrada. Se creará una nueva");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, String> entry : this.appointmentList.entrySet()) {
                writer.write(entry.getKey() + " : " + entry.getValue() + "\n");
            }
            System.out.println("Cambios guardados en el archivo '" + fileName + "' correctamente");
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public void createAppointment(String date, String reason, String idDoctor, String idPatient) {
        String idNumber;
        if (appointmentList.isEmpty()){
            idNumber = "1";
        }   else {
            String[] lastIndex = appointmentList.keySet().toString().split(",");
            lastIndex[0] = lastIndex[0].replace('[',' ');
            lastIndex[lastIndex.length - 1] = lastIndex[lastIndex.length - 1].replace(']', ' ');
            int prevId = Integer.parseInt(lastIndex[lastIndex.length - 1].trim()) + 1;
            idNumber = Integer.toString(prevId);
        }
        String text = date + " : " + reason + " : " + idDoctor + " : " + idPatient;
        appointmentList.put(idNumber, text);
        System.out.println("Cita añadida correctamente");
    }

    public void list() {
        if (appointmentList.isEmpty()) {
            System.out.println("La lista está vacía");
            return;
        }
        System.out.println("Citas:");
        for (Map.Entry<String, String> entry : appointmentList.entrySet()) {
            String[] name = entry.getValue().split(":", 4);
            System.out.println("Cita No: " + entry.getKey() + " - Se cita al Paciente " + name[3].trim() + " con el Doctor " + name[2].trim() + " por " + name[1].trim() + " el dia " + name[0].trim());
        }
    }

    public void delete(String number) {
        if (appointmentList.containsKey(number)) {
            String removed = appointmentList.remove(number);
            String[] removedName = removed.split(":", 4);
            System.out.println("Cita del Paciente '" + removedName[3].trim() + "' eliminada correctamente");
        } else {
            System.out.println("El identificador de la cita no se encontró en la lista. No se pudo eliminar.");
        }
    }
}
