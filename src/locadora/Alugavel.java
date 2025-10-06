package locadora;

public interface Alugavel {
    public String getDescricao();
    public int getAno();
    public double getValorDaLocacao(int diasAlugado);
    public int getPontosDeAlugadorFrequente(int diasAlugado);
}
