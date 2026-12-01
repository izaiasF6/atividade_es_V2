package padroes.projeto.strategy;

public class FreteEconomico implements EstrategiaFrete {

    @Override
    public int calcularPrazoDiasUteis() {
        return 8;
    }

    @Override
    public double calcularCusto(double distanciaKm) {
        return 5.00 + 0.80 * distanciaKm;
    }

    @Override
    public String descricao() {
        return "Entrega econômica";
    }
}