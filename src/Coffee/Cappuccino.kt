package Coffee

import SugarLevel
import Temperature

class Cappuccino(
    milkType : MilkType,
    sugarLevel : SugarLevel,
    temperature : Temperature,
) : MilkTypeCoffee(
    milkType, sugarLevel , temperature
) {

    init {
        println("You have ordered Cappuccino successfully.\n" +
                "Milk : $milkType\n" +
                "Sugar level : $sugarLevel\n" +
                "Temperature : $temperature\n" +
                "total price : ${totalPrice()}$")
    }

    override fun totalPrice(): Double {
        //added three bcuz Cappuccino base price is three dollar
        return super.totalPrice() + 3
    }

}