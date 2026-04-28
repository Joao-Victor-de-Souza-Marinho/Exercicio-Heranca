public class Empresa {
    public static void main(String[] args) {
        // Instâciando a classe em objetos
        Gerente gerente = new Gerente("Ana Silva", 7500.0, "Finaceiro");
        Desenvolvedor dev = new Desenvolvedor("João Victor", 5000.0, "Java");

        System.out.println("----- Dados do Gerente-----");
        System.out.println("Nome: " + gerente.getNome());
        gerente.trabalhar();
        gerente.aprovarVerba();

        System.out.println("-----Dados do Desenvolvedor-----");
        System.out.println("Nome: " + dev.getNome());
        dev.trabalhar();
        dev.programar();
    }
}