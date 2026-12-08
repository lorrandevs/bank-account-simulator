package teste;

import dominio.Estudante;
import dominio.ImpressoraEstudante;

public class EstudanteTeste01 {
    static void main() {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();

         estudante01.nome = "Junior";
         estudante01.idade = 18;
         estudante01.sexo = 'M';

         estudante02.nome = "Valeria";
         estudante02.idade = 20;
         estudante02.sexo = 'F';

         impressora.imprime(estudante01);
         impressora.imprime(estudante02);


         //POO Parâmetros tipo referência

    }
}
