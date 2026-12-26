package Coffee

import SugarLevel
import Temperature


class Latte
    ( milkType: MilkType,
            sugarLevel: SugarLevel,
            temperature : Temperature,
) : MilkTypeCoffee(milkType, sugarLevel , temperature )
{
    init {
        println("You have ordered Latte successfully \n" +
                "Milk : $milkType \n" +
                "Sugar Level : $sugarLevel \n" +
                "Temperature : $temperature\n" +
                "total Price : ${totalPrice()}$" )
    }

    override fun totalPrice(): Double {
        //added 1.3 bcuz Latte base price is 1.3 dollar
        return super.totalPrice()+ 1.3
    }

}