public class Gerente extends Funcionario {
    //Atributo especifico do gerente
    private String departamento;

    //Contrutor da classe gerente classe filha)
    public Gerente(String nome, double salario, String departamento){
        //super é referência a classe mâe
        super(nome, salario);
        this.departamento = departamento;
    }
    //Metodo especifico do gerente
    public void aprovarVerba(){
        System.out.println("O gerente " + this.nome + " do departamento " + this.departamento + " aprovou a verba!");
    }
}
