package locadora;

public class Automovel implements Alugavel {
	  public static final int BASICO = 0;   // Carros hatch
	  public static final int FAMILIA = 1;  // Carros Sedan ou SUV b�sico
	  public static final int LUXO = 2;     // Carros padr�o luxo

	  private String descricao;
	  private String placa;
	  private int ano; // Ano de fabricacao
	  private Classificacao classificacao;
	  
	  public Automovel(String descricao, int ano, String placa, int codigoDoPreco) {
	    this.descricao = descricao;
	    this.placa = placa;
	    this.ano = ano;
	    setCodigoDoPreco(codigoDoPreco);
	  }
	 
	  public String getDescricao() {
	    return descricao;
	  }
	  
	  public String getPlaca() {
	    return placa;
	  }
	  
	  public int getAno() {
	    return ano;
	  }
	 
	  public int getCodigoDoPreco() {
	    return classificacao.getCodigoDoPreco();
	  }
	 
	  public void setCodigoDoPreco(int codigoDoPreco) {
	    switch (codigoDoPreco) {
	      case BASICO:
	        this.classificacao = new Basico();
	        break;
	      case FAMILIA:
	        this.classificacao = new Familia();
	        break;
	      case LUXO:
	        this.classificacao = new Luxo();
	        break;
	      default:
	        throw new IllegalArgumentException("Código de preço incorreto");
	    }
	  }

	  public double getValorDaLocacao(int diasAlugado) {
		return classificacao.getValorDaLocacao(diasAlugado);
	}

	public int getPontosDeAlugadorFrequente(int diasAlugado) {
		return classificacao.getPontosDeAlugadorFrequente(diasAlugado);
	}
}
