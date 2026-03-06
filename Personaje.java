public class Personaje {
    private String nombre;
    private int edad;
    private String raza;
    private int nivel;
    static int totalPersonajes = 0;

    public Personaje() {
        totalPersonajes++;
    }

    public Personaje(String nombre, int edad, String raza, int nivel) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.nivel = nivel;
        totalPersonajes++;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad + ", Raza: " + raza + ", Nivel: " + nivel);
    }

    public void saludar() {
        System.out.println("El personaje " + nombre + " saluda al reino");
    }

    public void subirNivel() {
        nivel++;
    }

    public void entrenar() {
        nivel += 2;
    }

    public String getNombre() {
         return nombre; }
    public void setNombre(String nombre) {
         this.nombre = nombre; }

    public int getEdad() { 
        return edad; }
    public void setEdad(int edad) {
         this.edad = edad; }

    public String getRaza() { 
        return raza; }
    public void setRaza(String raza) {
         this.raza = raza; }

    public int getNivel() {
         return nivel; }
    public void setNivel(int nivel) {
         this.nivel = nivel; }
}