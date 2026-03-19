public class Auto extends Vehiculo {
    private int caballosDeFuerza;

    public Auto(String marca, String modelo, int caballosDeFuerza) {
        super(marca, modelo);
        this.marca = marca;
        this.modelo = modelo;
        this.caballosDeFuerza = caballosDeFuerza;
    }
    @Override
    public void Arrancar() {
        System.out.println("El auto " + marca + " " + modelo + " con " + caballosDeFuerza + " caballos de fuerza ha arrancado.");
    } 
}