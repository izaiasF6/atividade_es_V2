package padroes.projeto.strategy;

public class Main {
    public static void main(String[] args) {

        CalculadoraFrete app = new CalculadoraFrete();
        double distancia = 18.0;

        // Estratégia 1: entrega padrão
        System.out.println("=== Opção 1 ===");
        app.setEstrategia(new FretePadrao());
        app.calcularFrete(distancia);

        System.out.println();

        // Estratégia 2: entrega econômica
        System.out.println("=== Opção 2 ===");
        app.setEstrategia(new FreteEconomico());
        app.calcularFrete(distancia);

        System.out.println();

        // Estratégia 3: entrega expressa
        System.out.println("=== Opção 3 ===");
        app.setEstrategia(new FreteExpresso());
        app.calcularFrete(distancia);
    }
}
