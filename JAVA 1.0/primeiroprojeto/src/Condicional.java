public class Condicional {
    public static void main(String[] args) {

        int anoDeLancamento = 1990;
        double nota = 8.1;
        boolean incluidoNoPlano = true;
        String tipoDePlano = "plus";

            if (anoDeLancamento >= 2022){
                System.out.println("lançamento que os clientes estao curtindo");
            }else{
                System.out.println("filme retro que vale a pena assistir");
            }

            if (incluidoNoPlano && tipoDePlano.equals("plus")){
                System.out.println("filme liberado");
            }else {
                System.out.println("Deve renovar o plano");
            }


    }

}
