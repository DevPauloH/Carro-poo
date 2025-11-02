public class Carro {

    private String modelo;
    private String Cor;
    private int velocidade;

    public Carro(String modelo, String cor){
        this.modelo = modelo;
        this.cor = cor;
        this.velocidade = 0;
    }

    public void acelerar(int incremento){
        velocidade += incremento;
        System.out.println(modelo + " acelerou para " + velocidade + " km/h");
    }

    public void frear(int decremento){
        velocidade -= decremento;
        if(velocidade < 0) velocidade = 0;
        System.out.println(modelo + " reduzir para " + velocidade + " km/h");
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return Cor;
    }

    public int getVelocidade() {
        return velocidade;
    }
}