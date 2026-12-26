package Coffee

import SugarLevel
import Temperature

abstract class MilkTypeCoffee(
    val milkType : MilkType,
    sugarLevel : SugarLevel,
    temperature: Temperature,
) : Coffee(sugarLevel, temperature) {
      override fun totalPrice(): Double {
       var price = super.totalPrice()
        when(
            milkType
        ){
            MilkType.Half -> price += 0
            MilkType.Full -> price += 0.3
        }
         return price
    }
}