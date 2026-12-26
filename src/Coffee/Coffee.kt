package Coffee

import SugarLevel
import Temperature

abstract class Coffee(
   protected  val sugarLevel: SugarLevel ,
   protected  val temperature: Temperature ,
) {
    init {

    }

   open fun totalPrice(
    ) : Double {
        var price: Double
        when (temperature) {
            Temperature.Hot -> price = 0.2
            Temperature.Cold -> price = 0.4
        }
        when (sugarLevel.sugarLevel) {
            in 1..5 -> price += 0.02
            in 6..10 -> price += 0.1
        }
        return price
    }

}