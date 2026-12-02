/**
 * Classe Cabecalho
 * Responsável apenas por exibir as informações iniciais do trabalho
 * (faculdade, aluno, professor e tema) quando o programa começa.
 */
public class Cabecalho {

    // Método estático: pode ser chamado direto como Cabecalho.exibir()
    public static void exibir() {
        System.out.println("==============================================");
        System.out.println("           QUIZ - PROGRAMACAO JAVA");
        System.out.println("==============================================");
        System.out.println("Faculdade : UniFan");
        System.out.println("Aluno     : Italo Gabriel");
        System.out.println("Professor : Breno");
        System.out.println("Curso     : Engenharia de Software");
        System.out.println("Periodo   : 2o periodo");
        System.out.println("Tema      : Programacao Java");
        System.out.println("==============================================");
        System.out.println();
    }
}
