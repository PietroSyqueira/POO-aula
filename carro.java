package POO;

public class carro {
	String Marca;
	String cor;
	String Aro;
	String Ano;
	String nome;
	
	public String getMarca() {
		return Marca;
	}
	public void setMarca(String Marca) {
		this.Marca = Marca;
	}
	public String getCor () {
		return cor;
	}
	public void setCor(String Cor) {
		this.cor = Cor;
	}
	public String getAro() {
		return Aro;
	}
	public void setAro(String Aro) {
		this.Aro = Aro;
	}
	public String getAno() {
		return Aro;
	}
	public void setAno (String Ano) {
		this.Ano = Ano;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String acelerar() {
		return "Acelerando";
		}
		public String estacionar() {
		return "Estacionando";
		}
		public String acionarLimpador() {
		return "Limpador ligado";
		}
		public int acionarTurbo() {
		return 125;
		}


}
