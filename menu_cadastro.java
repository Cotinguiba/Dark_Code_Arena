import static java.lang.IO.*;

void main() {

    List<String> cadastro = new LinkedList<>();

    String opcao;

    do {
        println("===== SISTEMA DE CADASTRO DE ALUNOS =====");
        println("1 - Cadastrar aluno");
        println("2 - Listar alunos");
        println("3 - Buscar aluno pelo nome");
        println("4 - Remover aluno");
        println("5 - Sair");

        opcao = readln("Digite a opcao desejada: ");

        if (opcao.equals("1")){
            println("Cadastrar aluno: ");
        //TODO Criar cadastro
        }

        if (opcao.equals("2")){
            print("Listar alunos");
        //TODO Criar lista
        }

        if (opcao.equals("3")){
            println("Buscar aluno: ");
            print("Insira o nome do aluno: ");
        //TODO Criar busca
        }

        if (opcao.equals("4")){
            println("Remover aluno");
            print("Nome do aluno: ");
        }
    }
    
}