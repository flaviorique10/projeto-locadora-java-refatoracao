package locadora;

public class Luxo extends Classificacao {
    @Override
    public int getCodigoDoPreco() {
        return Automovel.LUXO;
    }

    @Override
    public double getValorDaLocacao(int diasAlugado) {
        double valorDaLocacao = diasAlugado * 200;
        if (diasAlugado > 4) {
            valorDaLocacao *= 0.9; // Aplica 10% de desconto
        }
        return valorDaLocacao;
    }

    @Override
    public int getPontosDeAlugadorFrequente(int diasAlugado) {
        return (diasAlugado > 2) ? 3 : 1;
    }
}
