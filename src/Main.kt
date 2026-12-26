import Coffee.Cappuccino
import Coffee.CappuccinoOrder
import Coffee.Coffee
import Coffee.CoffeeOrder
import Coffee.CoffeeShop
import Coffee.CoffeeTypes
import Coffee.MilkType

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


fun main() {
        val coffeeShop : CoffeeShop = CoffeeShop()
        val coffeeOrder : Coffee = coffeeShop.order(
            CappuccinoOrder(
                milkType = MilkType.Full,
                sugarLevel = SugarLevel(10),
                temperature = Temperature.Hot,
                cup = CupTypes.Glass
            )
        )

}
