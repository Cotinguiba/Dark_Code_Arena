//2 - Sistema de Aprovação de Aluno
//Crie um programa que leia a nota de um aluno (de 0 a 10).
//O programa deverá verificar:
//Se a nota for maior ou igual a 7 → mostrar "Aluno aprovado"
//.
//Se a nota estiver entre 5 e 6.9 → mostrar "Aluno em recuperação"
//.
//
//Se a nota for menor que 5 → mostrar "Aluno reprovado"
//.

import static java.lang.IO.*;

void main() {

    float nota = Float.parseFloat(readln("Informe a nota do aluno: "));

    if (nota >= 7){
        println("Aluno aprovado");
    } else if (nota >= 5) {
        println("Aluno em recuperação");
    }else{
        println("Aluno reprovado");
    }
}