package Coffee

import SugarLevel
import Temperature

class Espresso(
     private val shot : Shot ,
     sugarLevel : SugarLevel ,
    temperature : Temperature,
) : Coffee(sugarLevel , temperature) {
    init{
        println("You have ordered Espresso successfully! \n" +
                "shot : $shot\n" +
                "Sugar Level : $sugarLevel\n" +
                "Temperature : $temperature\n" +
                "total price : ${totalPrice()}$")

    }

    override fun totalPrice(): Double {
            //added 2 bcuz Espresso base price is 2 dollar
        var price = super.totalPrice()+2

        when(shot){
            Shot.Single -> price += 0.0
            Shot.Double -> price += 1
        }
        return price
    }
}