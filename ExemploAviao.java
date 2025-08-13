package aula3;

public class ExemploAviao {

	public static void main(String[] args) {
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();
		
		aviao1.setCapacidade(200);
		aviao1.setCor("Branco");
		aviao1.setModelo("Airbus");
		aviao1.setTamanho("Médio");
		
		System.out.println(aviao1.getCapacidade());
		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getTamanho());
		System.out.println();
		
		
		aviao2.setCapacidade(450);
		aviao2.setCor("Laranja");
		aviao2.setModelo("Boeing");
		aviao2.setTamanho("Grande");
		
		System.out.println(aviao2.getCapacidade());
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getTamanho());
		System.out.println();
		
		
		aviao3.setCapacidade(300);
		aviao3.setCor("Azul");
		aviao3.setModelo("Embraer");
		aviao3.setTamanho("Médio");
		
		System.out.println(aviao3.getCapacidade());
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.getTamanho());
		System.out.println();
		
		
		aviao4.setCapacidade(150);
		aviao4.setCor("Preto");
		aviao4.setModelo("Bombardier");
		aviao4.setTamanho("Pequeno");
		
		System.out.println(aviao4.getCapacidade());
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.getTamanho());
		}
		}