/**
 * T is a type parameter:"I don't know the type yet. Whoever calls this function will determine it."
 *
 * Generics provide type safety while allowing reusable code across different types.
 * Using Any is less type-safe because the specific type relationship is lost.
 *
 * class Box<T>(
 *     val value: T
 * )
 *
 * Now:
 *
 * val stringBox = Box("Hello")
 * val intBox = Box(10)
 *
 * Kotlin infers:
 *
 * Box<String>
 * Box<Int>
 *
 *fun <T> identity(value: T): T {
 *     return value
 * }
 *
 * You can explicitly specify it too:
 *
 * identity<String>("Hello")
 * identity<Int>(10)
 *
 * Usually Kotlin infers it, so you just write:
 *
 * identity("Hello")
 * identity(10)
 *
 * Generic constraints
 *
 * Now imagine you want a generic function, but you don't want every possible type.
 *
 * For example:
 *
 * fun <T : Number> double(value: T) {
 *     ...
 * }
 *
 * T : Number means:
 *
 * T must be Number or a subtype of Number.
 * This is called a generic upper bound.
 *
 * You can also have multiple constraints:
 *
 * fun <T> process(value: T)
 *     where T : SomeClass, T : SomeInterface
 *
 * This means T must satisfy both constraints.
 *
 */

fun <T> identify(value: T):T{
    return value
}

class Box<T>(
    val value:T
)

fun <T: Number> identifyAgain(value:T):T{
  return value
}
fun main(){
    println(identify("Hello"))
    println(identify("1234"))

    val intBox = Box(123)
    println(intBox.value)
    println(identifyAgain(12.5))
//    println(identifyAgain("12")) // argument type mismatch

    val animal: Animal = Dog() // compiles
//    val dog: Dog = Animal()  // doesnt compile

    val dogProducer = Producer(Dog())
    val animalProducer: Producer<Animal> = dogProducer // compile

    val animalConsumer = Consumer<Animal>()
    val dogConsumer: Consumer<Dog> = animalConsumer // works

    /**
     * Dog → Animal
     *
     * Producer<Dog> → Producer<Animal>   ✅
     *
     *
     * Dog → Animal
     *
     * Consumer<Animal> → Consumer<Dog>   ✅
     */

}

open class Animal {
    override fun toString(): String = "Animal"
}

class Dog : Animal() {
    override fun toString(): String = "Dog"
}

class Cat : Animal() {
    override fun toString(): String = "Cat"
}

class Producer<out T>(private val value: T) {

    fun get(): T {
        return value
    }
}

class Consumer<in T> {

    fun consume(value: T) {
        println(value)
    }
}