/**
 * Classe Questao
 * Representa uma pergunta do quiz, com 5 alternativas e a resposta correta.
 * A resposta correta é guardada como letra: 'A', 'B', 'C', 'D' ou 'E'.
 */
public class Questao {

    private String pergunta;
    private String alternativaA;
    private String alternativaB;
    private String alternativaC;
    private String alternativaD;
    private String alternativaE;
    private char respostaCorreta;

    // Construtor: recebe todos os dados da questão de uma vez
    public Questao(String pergunta, String alternativaA, String alternativaB,
                    String alternativaC, String alternativaD, String alternativaE,
                    char respostaCorreta) {
        this.pergunta = pergunta;
        this.alternativaA = alternativaA;
        this.alternativaB = alternativaB;
        this.alternativaC = alternativaC;
        this.alternativaD = alternativaD;
        this.alternativaE = alternativaE;
        this.respostaCorreta = respostaCorreta;
    }

    // Getters simples para acessar os dados da questão
    public String getPergunta() {
        return pergunta;
    }

    public String getAlternativaA() {
        return alternativaA;
    }

    public String getAlternativaB() {
        return alternativaB;
    }

    public String getAlternativaC() {
        return alternativaC;
    }

    public String getAlternativaD() {
        return alternativaD;
    }

    public String getAlternativaE() {
        return alternativaE;
    }

    public char getRespostaCorreta() {
        return respostaCorreta;
    }

    // Mostra a pergunta e as 5 alternativas formatadas no console
    public void exibirQuestao(int numero) {
        System.out.println(numero + ") " + pergunta);
        System.out.println("   A) " + alternativaA);
        System.out.println("   B) " + alternativaB);
        System.out.println("   C) " + alternativaC);
        System.out.println("   D) " + alternativaD);
        System.out.println("   E) " + alternativaE);
    }
}
