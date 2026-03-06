public class Main {
    public static void main(String[] args) {
        PedirDatos pd = new PedirDatos();
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Crear Mago");
            System.out.println("2. Crear Guerrero");
            System.out.println("3. Mostrar total de personajes");
            System.out.println("4. Salir");
            opcion = pd.pedirEntero("Elige una opción: ");

            switch(opcion) {
                case 1:
                    String nombreM = pd.pedirCadna("Nombre: ");
                    int edadM = pd.pedirEntero("Edad: ");
                    pd.pedirCadna(""); 
                    String razaM = pd.pedirCadna("Raza: ");
                    int nivelM = pd.pedirEntero("Nivel: ");
                    pd.pedirCadna(""); 
                    String tipoMagia = pd.pedirCadna("Tipo de magia: ");
                    int mana = pd.pedirEntero("Mana: ");

                    Mago mago = new Mago(nombreM, edadM, razaM, nivelM, tipoMagia, mana);
                    mago.mostrarInfo();
                    mago.saludar();
                    mago.lanzarhechizo();
                    mago.mostrarMana();
                    break;

                case 2:
                    String nombreG = pd.pedirCadna("Nombre: ");
                    int edadG = pd.pedirEntero("Edad: ");
                    pd.pedirCadna(""); 
                    String razaG = pd.pedirCadna("Raza: ");
                    int nivelG = pd.pedirEntero("Nivel: ");
                    pd.pedirCadna(""); 
                    String arma = pd.pedirCadna("Arma: ");
                    int fuerza = pd.pedirEntero("Fuerza: ");

                    Guerrero guerrero = new Guerrero (nombreG, edadG, razaG, nivelG, arma, fuerza);
                    guerrero.mostrarInfo();
                    guerrero.saludar();
                    guerrero.atacar();
                    guerrero.entrenarFuerza();
                    guerrero.mostrarFuerza();
                    break;

                case 3:
                    System.out.println("Total de personajes creados: " + Personaje.totalPersonajes);
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while(opcion != 4);
    }
}