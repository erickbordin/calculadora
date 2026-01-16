package br.com.cod3r.calc.modelo;
@FunctionalInterface
public interface MemoriaObserver {
	
	public void valorAlterado(String novoValor);
	
}
