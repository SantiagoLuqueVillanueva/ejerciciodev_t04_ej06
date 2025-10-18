public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Cálculo del timpo de caída de un objeto.");
        double h = Double.parseDouble(System.console().readLine("Introduzca la altura (en metros) desde la que cae el objeto: "));
        System.out.printf("El objeto tarda %.2f a segundos en caer.", Math.sqrt((2*h) / 9.81));
    }
}
