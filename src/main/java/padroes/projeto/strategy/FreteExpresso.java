package padroes.projeto.strategy;

public class FreteExpresso implements EstrategiaFrete {

    @Override
    public int calcularPrazoDiasUteis() {
        return 2;
    }

    @Override
    public double calcularCusto(double distanciaKm) {
        return 15.00 + 2.50 * distanciaKm;
    }

    @Override
    public String descricao() {
        return "Entrega expressa";
    }
}