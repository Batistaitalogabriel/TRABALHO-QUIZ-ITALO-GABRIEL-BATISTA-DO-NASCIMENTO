import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Classe Main
 * Classe principal do programa. Monta a lista de questões,
 * aplica o quiz pelo console e mostra o resultado final.
 */
public class Main {

    public static void main(String[] args) {

        // Exibe o cabeçalho com os dados do trabalho
        Cabecalho.exibir();

        // Scanner para ler as respostas digitadas pelo usuário
        Scanner scanner = new Scanner(System.in);

        // Lista com as 15 questões do quiz (usando ArrayList)
        List<Questao> questoes = new ArrayList<Questao>();

        questoes.add(new Questao(
                "O que é uma variável em Java?",
                "Um espaço na memória para armazenar um valor",
                "Um tipo de laço de repetição",
                "Um comando para imprimir na tela",
                "Uma classe do Java",
                "Um tipo de banco de dados",
                'A'));

        questoes.add(new Questao(
                "Qual das opções abaixo é um tipo de dado primitivo em Java?",
                "ArrayList",
                "int",
                "Scanner",
                "String[]",
                "Main",
                'B'));

        questoes.add(new Questao(
                "Para que serve a estrutura 'if' em Java?",
                "Para declarar uma classe",
                "Para criar um objeto",
                "Para tomar uma decisão com base em uma condição",
                "Para importar uma biblioteca",
                "Para ler dados do teclado",
                'C'));

        questoes.add(new Questao(
                "Qual estrutura de repetição é mais usada quando já sabemos quantas vezes o laço deve repetir?",
                "if",
                "switch",
                "while",
                "for",
                "try",
                'D'));

        questoes.add(new Questao(
                "O laço 'while' repete um bloco de código enquanto:",
                "uma condição for falsa",
                "uma condição for verdadeira",
                "o programa terminar",
                "uma variável for declarada",
                "um método for chamado",
                'B'));

        questoes.add(new Questao(
                "O que é um array em Java?",
                "Uma estrutura que armazena um único valor",
                "Um tipo de método",
                "Uma estrutura que armazena vários valores de tamanho fixo",
                "Um comando de repetição",
                "Uma forma de ler dados do console",
                'C'));

        questoes.add(new Questao(
                "Qual a principal vantagem do ArrayList em relação ao array comum?",
                "O ArrayList não pode armazenar números",
                "O ArrayList tem tamanho fixo",
                "O ArrayList pode mudar de tamanho automaticamente",
                "O ArrayList só existe em outras linguagens",
                "O ArrayList não aceita objetos",
                'C'));

        questoes.add(new Questao(
                "O que é uma classe em Java?",
                "Um valor numérico",
                "Um molde/modelo usado para criar objetos",
                "Um tipo de laço de repetição",
                "Um comando de impressão",
                "Um erro de compilação",
                'B'));

        questoes.add(new Questao(
                "O que é um objeto em Java?",
                "Uma instância criada a partir de uma classe",
                "Um tipo de variável primitiva",
                "Um comando para repetir código",
                "Um arquivo .java vazio",
                "Um tipo de comentário",
                'A'));

        questoes.add(new Questao(
                "O que é um método em Java?",
                "Um tipo de variável",
                "Um bloco de código que executa uma ação e pode ser chamado",
                "Um tipo de dado primitivo",
                "Um comando exclusivo do Scanner",
                "Um arquivo de configuração",
                'B'));

        questoes.add(new Questao(
                "Qual é a principal função de um construtor em uma classe?",
                "Deletar objetos da memória",
                "Imprimir mensagens no console",
                "Inicializar os atributos quando um objeto é criado",
                "Repetir um bloco de código",
                "Importar outras classes",
                'C'));

        questoes.add(new Questao(
                "Para que serve a classe Scanner em Java?",
                "Para desenhar gráficos na tela",
                "Para ler dados digitados pelo usuário no console",
                "Para conectar com banco de dados",
                "Para criar arquivos PDF",
                "Para compilar o programa",
                'B'));

        questoes.add(new Questao(
                "O que o comando System.out.println() faz?",
                "Lê um valor digitado pelo usuário",
                "Declara uma nova classe",
                "Exibe uma mensagem no console e pula para a próxima linha",
                "Cria um novo objeto",
                "Encerra o programa",
                'C'));

        questoes.add(new Questao(
                "Qual dos operadores abaixo é um operador de comparação em Java?",
                "=",
                "+",
                "==",
                "&&",
                "%",
                'C'));

        questoes.add(new Questao(
                "O que significa POO (Programação Orientada a Objetos)?",
                "Um paradigma baseado em classes e objetos",
                "Uma forma de programar apenas com laços de repetição",
                "Um tipo de banco de dados",
                "Uma biblioteca externa do Java",
                "Um tipo de variável primitiva",
                'A'));

        // Contador de respostas corretas
        int acertos = 0;

        // Percorre todas as questões usando for
        for (int i = 0; i < questoes.size(); i++) {

            Questao questaoAtual = questoes.get(i);

            System.out.println();
            questaoAtual.exibirQuestao(i + 1);
            System.out.print("Sua resposta (A/B/C/D/E): ");

            String entrada = scanner.nextLine().trim().toUpperCase();
            char respostaUsuario = entrada.isEmpty() ? ' ' : entrada.charAt(0);

            // Verifica se a resposta está correta usando if
            if (respostaUsuario == questaoAtual.getRespostaCorreta()) {
                System.out.println("Resposta correta!");
                acertos++;
            } else {
                System.out.println("Resposta errada. A alternativa correta era: "
                        + questaoAtual.getRespostaCorreta());
            }
        }

        // Cálculo da porcentagem de acertos
        double porcentagem = (acertos / (double) questoes.size()) * 100;

        // Exibe o resultado final
        System.out.println();
        System.out.println("==============================================");
        System.out.println("              RESULTADO FINAL");
        System.out.println("==============================================");
        System.out.println("Questoes corretas : " + acertos);
        System.out.println("Total de questoes : " + questoes.size());
        System.out.printf("Porcentagem de acertos: %.2f%%%n", porcentagem);
        System.out.println();
        System.out.println("Obrigado por participar do Quiz de Programacao Java!");

        scanner.close();
    }
}
