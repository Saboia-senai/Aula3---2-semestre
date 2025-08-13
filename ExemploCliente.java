package aula3;

public class ExemploCliente {

	public static void main(String[] args) {
		Cliente cliente1 = new Cliente();
		Cliente cliente2 = new Cliente();

		cliente1.setNome("Juca-bala");
        
        cliente1.setId(122132513);

        cliente1.setTelefone("1540028922");
        
        cliente1.setCpf("11111111111");
        
        cliente1.setRG("58-698.488-0");
        
        cliente2.setNome("Isadora");
        
        cliente2.setId(123456789);

        cliente2.setTelefone("1540028922");
       
        cliente2.setCpf("22222222222");
        ;
        cliente2.setRG("48-764.129-x");

        System.out.println(cliente1.getNome());
        System.out.println(cliente1.getId());
        System.out.println(cliente1.getTelefone());
        System.out.println(cliente1.getCpf());
        System.out.println(cliente1.getRG());
        
        System.out.println();
        
        System.out.println(cliente2.getNome());
        System.out.println(cliente2.getId());
        System.out.println(cliente2.getTelefone());
        System.out.println(cliente2.getCpf());
        System.out.println(cliente2.getRG());

	}

}
