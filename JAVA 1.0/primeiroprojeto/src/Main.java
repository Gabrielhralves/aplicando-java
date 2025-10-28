
public class Main {
    public static void main(String[] args) {
        System.out.println("Esse é o screen match");
        System.out.println("Filme: Top Gun Maverick");

        int anoDeLancamento = 2022;
        System.out.println("Ano de lancamendo: "  + anoDeLancamento);

        double nota = 8.1;
        boolean incluidoNoPlano = true;

        double media = (8.0 + 9.5+ 4.7) / 3;
        System.out.println(media);

        String sinopse;

        sinopse = """
                Filme muito bom
                Indicado ao oscar
                Ano do lancamento:
                """ + anoDeLancamento;
        System.out.println(sinopse);

        int classificacao = (int) (media / 2);
        System.out.println(classificacao);





    }
}