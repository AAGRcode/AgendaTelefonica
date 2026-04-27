package ec.edu.ups.agenda;
import ec.edu.ups.agenda.clases.OperadoraTelefonica;
import ec.edu.ups.agenda.clases.Persona;
import ec.edu.ups.agenda.clases.Telefono;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author AAGR
 */
public class AgendaTelefonica {
    public static void main(String[] args) {
        ArrayList<Persona> contactos = new ArrayList<>();
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("MENU: ");
            System.out.println("1. Registrar Contactos");
            System.out.println("2. Registrar Operadoras");
            System.out.println("3. Registrar Telefonos");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\nRegistrar Contacto");
                    String continuar = "N";

                    do {
                        Persona persona = new Persona();

                        System.out.print("Ingrese la cedula: ");
                        String cedula = sc.nextLine();
                        persona.setCedula(cedula);

                        System.out.print("Ingrese el nombre completo: ");
                        String nombre = sc.nextLine();
                        persona.setNombre(nombre);

                        System.out.print("Ingrese el año de nacimiento: ");
                        int anio = sc.nextInt();
                        System.out.print("Ingrese el mes (1-12): ");
                        int mes = sc.nextInt();
                        System.out.print("Ingrese el dia: ");
                        int dia = sc.nextInt();
                        sc.nextLine();

                        Date fechaNacimiento = new Date(anio - 1900, mes - 1, dia);
                        persona.setFechaNacimiento(fechaNacimiento);

                        contactos.add(persona);

                        System.out.print("Desea ingresar otro contacto? (S/N): ");
                        continuar = sc.nextLine();

                    } while (continuar.equalsIgnoreCase("S"));
                    System.out.println("\nLista de Contactos Registrados");
                    for (Persona p : contactos) {
                        System.out.println(p);
                    }
                    break;
                case 2:
                    System.out.println("\nRegistrar Contacto");
                    String continuar1 = "N";
                    do {
                        System.out.print("Ingrese el código de la operadora: ");
                        int codigo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Ingrese el nombre de la operadora: ");
                        String nombre = sc.nextLine();

                        OperadoraTelefonica operadora = new OperadoraTelefonica();
                        operadora.setCodigo(codigo);
                        operadora.setNombre(nombre);
                        operadoras.add(operadora);

                        System.out.print("Desea ingresar otra operadora? (S/N): ");
                        continuar1 = sc.nextLine();

                    } while (continuar1.equalsIgnoreCase("S"));

                    System.out.println("\nLista de Operadoras Registradas");
                    for (OperadoraTelefonica op : operadoras) {
                        System.out.println(op);
                    }
                    break;
                case 3:
                    System.out.println("");
                    break;
                case 4:
                    System.out.println("Programa finalizado");
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
            }

        } while (opcion != 4);
    }
}

            
//        Date fechaDeNacimientoUno = new Date(100, 0, 15);
//        Persona personaUno = new Persona("010101", "Pepito Perez", fechaDeNacimientoUno);
//        OperadoraTelefonica operadoraUno = new OperadoraTelefonica(1, "Claro");
//        
//        Telefono telefonoUno = new Telefono(991275411, "Movil", personaUno, operadoraUno);
//        System.out.println("Datos del telefono uno: " + telefonoUno);
//        
//        ArrayList<OperadoraTelefonica> operadoras = new ArrayList();
//        Scanner sc = new Scanner(System.in);
//        String continuar = "N";
//        do{
//            System.out.println("Ingresa el codigo de la operadora: ");
//            int codigo = sc.nextInt();
//            System.out.println("Ingresa el nombre de la operadora: ");
//            String nombre = sc.next();
//            System.out.println("Desea ingresar otra operadora? (S/N)");
//            continuar = sc.next();
//            
//            OperadoraTelefonica operadora = new OperadoraTelefonica();
//            operadora.setCodigo(codigo);
//            operadora.setNombre(nombre);
//            operadoras.add(operadora);
//        }while(continuar.equalsIgnoreCase("S"));
//        
//        for(OperadoraTelefonica operadorita : operadoras){
//            System.out.println(operadorita);
//        }
//        System.out.println("DATOS DEL TELEFONO:");
//        System.out.println("Numero: " + telefonoUno.getNumero());
//        System.out.println("Tipo: " + telefonoUno.getTipo());
//        
//        System.out.println("");
//        System.out.println("DATOS DE LA PERSONA:");
//        System.out.println("Cedula: " + telefonoUno.getUnaPersona().getCedula());
//        System.out.println("Nombre: " + telefonoUno.getUnaPersona().getNombre());
//        System.out.println("Fecha Nacimiento: " + telefonoUno.getUnaPersona().getFechaNacimiento());
//
//        System.out.println("");
//        System.out.println("DATOS DE LA OPERADORA:");
//        System.out.println("Codigo: " + telefonoUno.getUnaOperadora().getCodigo());
//        System.out.println("Nombre: " + telefonoUno.getUnaOperadora().getNombre());


    /*

MENU
1. REGISTRAR CONTACTOS (implementar)
2. REGISTRAR OPERADORAS (implementar)
3. REGISTRAR TELEFONOS (no implementar)
4. SALIR

Subir a Github (enlace publicado en teams)
*/
