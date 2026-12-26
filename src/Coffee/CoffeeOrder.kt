package Coffee

import CupTypes
import SugarLevel
import Temperature

sealed interface CoffeeOrder {
    val sugarLevel: SugarLevel
    val temperature: Temperature
    val cup: CupTypes
}

data class CappuccinoOrder(
    val milkType : MilkType,
    override val sugarLevel: SugarLevel,
    override val temperature: Temperature ,
    override val cup: CupTypes,
) : CoffeeOrder

data class LatteOrder(
    val milkType : MilkType,
    override val sugarLevel: SugarLevel,
    override val temperature: Temperature ,
    override val cup: CupTypes,
): CoffeeOrder

data class EspressoOrder(
    val shot : Shot,
    override val sugarLevel: SugarLevel,
    override val temperature: Temperature,
    override val cup: CupTypes,

): CoffeeOrder