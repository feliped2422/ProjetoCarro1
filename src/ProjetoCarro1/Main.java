package ProjetoCarro1;

public class Main {
    public static void main(String[] args) {

        ProjetoCarro carro1 = new ProjetoCarro("Toyota", "Corolla", 2020);
        ProjetoCarro carro2 = new ProjetoCarro("Honda", "Civic", 2019);

        System.out.println("Informações do Carro 1:");
        carro1.mostrarInformacoes();
        carro1.ligarCarro();

        System.out.println("\nInformações do Carro 2:");
        carro2.mostrarInformacoes();
        carro2.ligarCarro();

        carro2.setMarca("Chevrolet");
        carro2.setModelo("Onix");
        carro2.setAno(2023);

        System.out.println("\nInformações modificadas do Carro 2:");
        carro2.mostrarInformacoes();
        carro2.ligarCarro();
    }
}
