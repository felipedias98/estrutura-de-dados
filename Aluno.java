public class Aluno{
    String nome;
    String semestre;
    String sala;
    String curso;
    double [] notas;
    Endereco endereco;
    public void apresentar(){
        System.out.println("O nome do Aluno é "+ this.nome + " está no "
        + this.semestre+", na sala : "+this.sala+
        ", a média é "+((notas[0]+notas[1]+notas[2]+notas[3])/4) + " e está no curso :" + this.curso);
        System.out.println("E mora no endereço :"+ endereco.rua+" Bairro :" + endereco.bairro + " CEP : "+ endereco.cep + " Cidade : "+ endereco.cidade);
    }
} 