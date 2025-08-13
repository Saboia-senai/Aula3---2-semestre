package aula3;

public class ExemploCarro {
	public static void main(String[] args) {
		
	Carro carro1 = new Carro();
	Carro carro2 = new Carro();
	Carro carro3 = new Carro();
	Carro carro4 = new Carro();
	
    carro1.setModelo("Ferrari");
    carro1.setCor("Amarelo");
    carro1.setVelocidadeMaxima(320);
    carro1.setAno(2016);
    
  System.out.println();
  
    carro2.setModelo("Corsa");
    carro2.setCor("Cinza");
    carro2.setVelocidadeMaxima(160);
    carro2.setAno(2004);
    
    System.out.println();
    
    carro3.setModelo("Opala");
    carro3.setCor("Azul");
    carro3.setVelocidadeMaxima(220);
    carro3.setAno(1978);
    
    System.out.println();
    
    carro4.setModelo("Mobi");
    carro4.setCor("Branco");
    carro4.setVelocidadeMaxima(140);
    carro4.setAno(2015);

    System.out.println(carro1.getModelo());
    System.out.println(carro1.getCor());
    System.out.println(carro1.getVelocidadeMaxima());
    System.out.println(carro1.getAno());
    
    
    System.out.println(carro2.getModelo());
    System.out.println(carro2.getCor());
    System.out.println(carro2.getVelocidadeMaxima());
    System.out.println(carro2.getAno());
    
    System.out.println(carro3.getModelo());
    System.out.println(carro3.getCor());
    System.out.println(carro3.getVelocidadeMaxima());
    System.out.println(carro3.getAno());
    
    System.out.println(carro4.getModelo());
    System.out.println(carro4.getCor());
    System.out.println(carro4.getVelocidadeMaxima());
    System.out.println(carro4.getAno());

}
}