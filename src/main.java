public class main{
    public static void main(String[] args) {
    Carro c1 = new Carro("Civic", "Preto");
    Carro c2 = new Carro("Linea", "Branco");

    c1.acelerar(50);
    c1.frear(20);

    c2.acelerar(80);
    c2.frear(70);

    System.out.println("\nInformações finais:");
    System.out.println(c1.getModelo() + "está a " + c1.getVelocidade() + "km/h");
    System.out.println(c2.getModelo() + "está a " + c2.getVelocidade() + "km/h");
    }
}
