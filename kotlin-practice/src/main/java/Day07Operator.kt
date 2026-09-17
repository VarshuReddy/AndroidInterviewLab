/**
 * Function overloading
 * Same function name, different parameter lists:
 *
 * Operator overloading
 * → define behavior for supported operators
 *
 * You can't invent arbitrary operator names.
 * Kotlin has a predefined set of functions that correspond to operators
 *
 * plus
 * minus
 * times
 * div
 * rem
 * get
 * set
 * compareTo
 * contains
 * invoke
 */
data class Money(
    val amount: Int
)

operator fun Money.plus(other: Money): Money{
    return Money(amount+other.amount)
}
class ShoppingCart(
    private val  items: List<String>
){
    operator fun get(index:Int): String{
        return items[index]
    }
}



/**
 * val isAdult: Boolean
 *     get() = age >= 18
 *
 * var age: Int = 0
 *     set(value) {
 *         field = if (value >= 0) value else 0
 *     }
 *field refers to the property's backing field inside its getter/setter.
 */

class Employees(
    val name: String,
    age: Int
) {
    var age: Int = age
        set(value) {
            field = if (value < 0) 0 else value
        }

    val isAdult: Boolean
        get() = age >= 18
}



fun main(){
    val m1 = Money(100)
    val m2 = Money(250)
    println(m1+m2)

    val cart = ShoppingCart(listOf("Milk", "Bread", "Eggs"))
    println(cart.get(0))

    val emp =  Employees("var",25)
    println(emp.age)
    println(emp.isAdult)
    emp.age = -1
    println(emp.age)


}
/**
 * lateinit
 * must be a var
 * cannot be a primitive type such as Int, Boolean, etc.
 * cannot be nullable
 * must be initialized before access
 *
 * The important reason is that lateinit needs a reference that can represent:
 * "This has not been initialized yet."
 * Primitive types such as Int are handled differently at the JVM level,
 * and Kotlin doesn't allow lateinit for them.
 *
 * lazy
 * → initialize automatically on first access
 * By default, Kotlin's lazy is thread-safe.
 *
 * val user by lazy(LazyThreadSafetyMode.NONE) {
 *     User(...)
 * }
 */
