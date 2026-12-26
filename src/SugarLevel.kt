
@JvmInline
value class SugarLevel(val sugarLevel : Int ) {
        init {
            require( sugarLevel in 1..10)
        }
}