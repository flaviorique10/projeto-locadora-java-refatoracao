package locadora;

public class Locacao {
	   private Alugavel veiculo;
	   private int diasAlugado;
	 
	   public Locacao(Alugavel veiculo, int diasAlugado) {
	      this.veiculo = veiculo;
	      this.diasAlugado = diasAlugado;
	   }
	 
	   public Alugavel getVeiculo() {
	      return veiculo;
	   }
	 
	   public int getDiasAlugado() {
	      return diasAlugado;
	   }

	   public double valorDeUmaLocacao() {
		return veiculo.getValorDaLocacao(getDiasAlugado());
	}

	public int getPontosDeAlugadorFrequente() {
		return veiculo.getPontosDeAlugadorFrequente(getDiasAlugado());
	}
}
