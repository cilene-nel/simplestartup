package com.city.simplestartup;
public class Startup {

    private int[] locationCells;
    private int numOfHits = 0;

    public void setLocationCells(int[] locs){
        locationCells = locs;

    }

    public String checkYourself (int guess){

        String result = "miss";

        for (int cell : locationCells){
            
            if (guess == cell){
                
                result = "hit";
                numOfHits++;
                break;//sai do loop
            }

        }

        if (numOfHits == locationCells.length){            
            result = "kill";        
        }

        System.out.println(result);

        return result;

    }
}
    

    
    
    
    
    //###################################  código de preparação - cp
    //############## declaração de variáveis de instância
    // declare um array para armazenar os locais das células, nome "locationCells"
    // declare um int para armazenar o número de acertos, nome "numOfHits"=0

    
    //############## declarações de método
    // declare um método checkYourself() que receba um int para o palpite dos usuários (l, 3, etc)
    // que verifique esse palpite e retorne o resultado representando um "acertou", "errou" ou "abateu"
    //
    // declare um método setter setLocationCells() que receba um array int que armazene os três locais 
    // das células como ints(2,3,4)


     //############## lógica do método
    // método string checkYourself(int userGess)
    // obtem o palpite do usuário como um parâmetro int
    // repete isso com cada uma das células de locais no array int
    //      compara o palpite do usuário com as células de locais
    //      se o palpite estiver correto
                /*    incrementa o número de acertos
                se o número de acertos for 3
                    retorna kill
                se não
                    retorna hit 
            se não estiver correto
                retorna miss
            fim do se */
    // fim da repetição
    // fim do método

     /*    método void setLocationCells(in[] cellLocations)
            get - recupera a localização com um parâmetro array do tipo int
            assign - atribui a localização passada como um parâmetro à variável instância da localização
 */

