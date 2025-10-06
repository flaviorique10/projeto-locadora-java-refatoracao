package locadora;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Cliente {
	private String nome;
	private List<Locacao> carrosAlugados = new ArrayList<Locacao>();

	public Cliente(String nome) {
		this.nome = nome;
	}

	public String getNome() {
		return nome;
	}

	public void adicionaLocacao(Locacao locacao) {
		carrosAlugados.add(locacao);
	}

	public double valorTotal() {
		double valorTotal = 0.0;
		Iterator<Locacao> locacoes = carrosAlugados.iterator();
		while (locacoes.hasNext()) {
			Locacao cada = locacoes.next();
			valorTotal += cada.valorDeUmaLocacao();
		}
		return valorTotal;
	}

	public int getPontosTotaisDeAlugadorFrequente() {
		int pontosDeLocadorFrequente = 0;
		Iterator<Locacao> locacoes = carrosAlugados.iterator();
		while (locacoes.hasNext()) {
			Locacao cada = locacoes.next();
			pontosDeLocadorFrequente += cada.getPontosDeAlugadorFrequente();
		}
		return pontosDeLocadorFrequente;
	}

	public String extrato() {
		final String fimDeLinha = System.getProperty("line.separator");		
		int sequencia = 0;

		Iterator<Locacao> locacoes = carrosAlugados.iterator();
		String resultado = "Registro de Loca��es de " + getNome() + fimDeLinha;
		resultado += String.format("Seq Automovel             Ano  Diarias   Valor Pago" + fimDeLinha);
		resultado += String.format("=== ==================== ===== ========= ===========" + fimDeLinha);

		while (locacoes.hasNext()) {
			Locacao cada = locacoes.next();		
			double valorCorrente = cada.valorDeUmaLocacao();					

			// mostra valores para esta locação
			sequencia++;
			resultado += String.format("%02d. %-20s  %4d    %2d     R$ %8.2f" + fimDeLinha, sequencia,
					cada.getVeiculo().getDescricao(), cada.getVeiculo().getAno(), cada.getDiasAlugado(), valorCorrente);			
		} // while

		// adiciona rodapé
		resultado += "====================================================" + fimDeLinha;
		resultado += String.format("Valor Acumulado em di�rias............:  R$ %8.2f" + fimDeLinha, valorTotal());
		resultado += "Voce acumulou " + getPontosTotaisDeAlugadorFrequente() +
				" pontos de locador frequente";

		return resultado;
	}
}