package Desafios;

public class Missão_Naruto {

    public static void main(String[] args) {
        // Ninja 1
        String nomeNinja1 = "Naruto Uzumaki";
        int idade1 = 16;
        String missao = "Encontrar o bandido";
        String statusDaMissao = "Em andamento";
        char nivelDaMissao = 'A';

        //Verificar nivel da missao e idade do ninja
        if (idade1 < 15) {
            if (nivelDaMissao == 'D' || nivelDaMissao == 'C') {
                statusDaMissao = "Concluido";
            } else {
                statusDaMissao = "Não concluido";
            }
        } else {
            statusDaMissao = "Concluido";
        }

        System.out.println("_______________________________");

        System.out.println("Nome do Ninja: "+ nomeNinja1);
        System.out.println("Idade do ninja: "+ idade1);
        System.out.println("Missao desginada: "+ missao);
        System.out.println("nivel da Missao: "+ nivelDaMissao);
        System.out.println("StatusDaMissao: "+ statusDaMissao);

        System.out.println("_______________________________");
        //Ninja 2
        String nomeNinja2 = "Sasuke Uchiha";
        int idade2 = 16;
        String missao2 = "Reconhecimento da Aldeia";
        String statusDaMissao2 = "Em andamento";
        char nivelDaMissao2 = 'S';

        if (idade2 < 15) {
            if (nivelDaMissao2 == 'D' || nivelDaMissao2 == 'C') {
                statusDaMissao2 = "Concluido";
            } else {
                statusDaMissao2 = "Não concluido";
            }
        } else {
            statusDaMissao2 = "Concluido";
        }


        System.out.println("Nome do Ninja: "+ nomeNinja2);
        System.out.println("Idade do ninja: "+ idade2);
        System.out.println("Missao desginada: "+ missao2);
        System.out.println("nivel da Missao: "+ nivelDaMissao2);
        System.out.println("StatusDaMissao: "+ statusDaMissao2);

        System.out.println("_______________________________");

        //Ninja 3
        String nomeNinja3 = "Sakura Haruno";
        int idade3 = 8;
        String missao3 = "Curar feridos da Guerra";
        String statusDaMissao3 = "Concluído";
        char nivelDaMissao3 = 'D';

        if (idade3 < 15) {
            if (nivelDaMissao3 == 'D' || nivelDaMissao == 'C') {
                statusDaMissao3 = "Concluido";
            } else {
                statusDaMissao3 = "Não concluido";
            }
        } else {
            statusDaMissao3 = "Concluido";
        }


        System.out.println("Nome do Ninja: "+ nomeNinja3);
        System.out.println("Idade do ninja: "+ idade3);
        System.out.println("Missao desginada: "+ missao3);
        System.out.println("nivel da Missao: "+ nivelDaMissao3);
        System.out.println("StatusDaMissao: "+ statusDaMissao3);

        System.out.println("_______________________________");







    }
}
