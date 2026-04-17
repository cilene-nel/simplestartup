package com.city.simplestartup;

public class SimpleStartupTesDrive{

    public static void main(String[] args){
        
        Startup dot = new Startup();
        
        
        int[] locations = {2,3,4};

        dot.setLocationCells(locations);

        int userGuess=2;
        
        String result = dot.checkYourself(userGuess);
        
        String testResult = "failed";

        if (result.equals("hit")){
            testResult = "passed";
        }

        //System.out.println(testResult);

        System.out.println(testResult);
    }    

}




/* Código de preparação teste

MÉTODO String chechYourself(int userGuess)

OBTEM o plalpite do usuário como um parâmetro int

REPETE isso com cada uma das células de locais no array int

    COMPARA o palpite do usuário com a regra de locais

    SE o palpite do usuário estiver correto

        INCREMENTA o número de acertos

        VERIFICA se foi a última célula de local:

        SE o número de acertos for 3, RETORNA kill como resultado

        SE NÃO for abateu, RETORNA hit

        fim do SE
    SE NÃO estiver correto, RETORNA miss

    fim do SE
fim  da REPETIÇÃO

fim do MÉTODO */

/* O que deve ser testado:
1. instancie o objeto SimpleStartup
2. atribua um local a ele (array de 3 ints como {2,3,4}
3. crie um int para representar um palpite do usuário {2,0, etc}
4. invoque o método checkYourself() passando a ele um  falso palpite do usuário
5. exiba o resultado para ver se está correto {aprovado ou reprovado}
 */


