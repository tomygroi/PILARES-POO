public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\n");
        Vehiculo miMoto = new Moto("Honda", "CBR600RR", 600);  
        miMoto.Arrancar();
        System.out.println("\n");
        Vehiculo miAuto = new Auto("Toyota", "Corolla", 132);
        miAuto.Arrancar();
    }
}  