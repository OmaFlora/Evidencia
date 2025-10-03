import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Doctor doctor = new Doctor();
        Patient patient = new Patient();
        Appointment appointment = new Appointment();

        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n--------- Menú de Opciones ---------");
            System.out.println("1. Gestionar citas");
            System.out.println("2. Gestionar pacientes");
            System.out.println("3. Gestionar doctores");
            System.out.println("4. Guardar y salir");
            System.out.print("Elige una opción: ");

            try {
                option = scanner.nextInt();
                System.out.println("\n------------------------------------");
                scanner.nextLine();

                switch (option) {
                    case 1:
                        appointment.start();
                        break;
                    case 2:
                        patient.start();
                        break;
                    case 3:
                        doctor.start();
                        break;
                    case 4:
                        patient.save();
                        doctor.save();
                        appointment.save();
                        break;
                    default:
                        System.out.println("Opción inválida. Por favor, elige un número del 1 al 4.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                scanner.nextLine();
                option = 0;
            }

        } while (option != 4);
    }
}