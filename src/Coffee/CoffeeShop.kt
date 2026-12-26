package Coffee

import CupTypes
import SugarLevel
import Temperature

class CoffeeShop(
) {
    init {
    }

    fun order(
        coffeeOrder: CoffeeOrder
    ): Coffee {
        return when (coffeeOrder) {

            is CappuccinoOrder -> Cappuccino(
                coffeeOrder.milkType,
                coffeeOrder.sugarLevel,
                coffeeOrder.temperature
            )

            is EspressoOrder -> Espresso(
                shot = coffeeOrder.shot,
                temperature = coffeeOrder.temperature,
                sugarLevel = coffeeOrder.sugarLevel
            )

            is LatteOrder -> Latte(
                coffeeOrder.milkType,
                coffeeOrder.sugarLevel,
                coffeeOrder.temperature)
        }
    }

}

