/**
 * 1. Primary constructor
 *
 * Kotlin puts the constructor directly in the class declaration:
 *
 * class User(
 *     val name: String,
 *     var age: Int
 * )
 *
 * This simultaneously declares constructor parameters and properties because of val/var.
 *
 * Compare:
 *
 * class User(
 *     name: String,
 *     age: Int
 * )
 *
 * Here name and age are only constructor parameters. They are not properties.
 *
 * You need:
 *
 * class User(
 *     val name: String,
 *     var age: Int
 * )
 *
 * if you want:
 *
 * user.name
 * user.age
 * 2. init
 *
 * Used for initialization logic when an object is created.
 *
 * class User(
 *     val name: String,
 *     val age: Int
 * ) {
 *     init {
 *         println("User created: $name")
 *     }
 * }
 *
 * The init block runs when the object is instantiated.
 *
 * You can have multiple init blocks. They execute in the order they appear along with property initializers.
 *
 * 3. Secondary constructor
 *
 * Primary constructor is preferred in Kotlin.
 *
 * Secondary:
 *
 * class User(val name: String) {
 *
 *     constructor(name: String, age: Int) : this(name) {
 *         println(age)
 *     }
 * }
 *
 * Notice:
 *
 * : this(name)
 *
 * The secondary constructor must delegate to the primary constructor.
 *
 * Interview point: Kotlin generally favors default parameters over having lots of overloaded constructors.
 *
 * Instead of:
 *
 * User("Raj")
 * User("Raj", 25)
 * User("Raj", 25, true)
 *
 * you can often do:
 *
 * class User(
 *     val name: String,
 *     val age: Int = 0,
 *     val loggedIn: Boolean = false
 * )
 * 4. Visibility modifiers
 *
 * Kotlin:
 *
 * public
 * private
 * protected
 * internal
 * public
 *
 * Default.
 *
 * class User
 *
 * is effectively public.
 *
 * private
 *
 * Accessible only within the relevant scope.
 *
 * private val password = "123"
 * protected
 *
 * Accessible in the class and subclasses.
 *
 * internal
 *
 * Accessible within the same module.
 *
 * This is particularly worth remembering because Java doesn't have a direct equivalent to Kotlin's internal.
 *
 * 5. GenericsAndInheritance
 *
 * Kotlin classes are final by default.
 *
 * This is a BIG difference from Java.
 *
 * You cannot:
 *
 * class Animal
 *
 * class Dog : Animal()
 *
 * because Animal is final.
 *
 * You need:
 *
 * open class Animal
 *
 * class Dog : Animal()
 *
 * Similarly, a function must be open if a subclass should override it:
 *
 * open class Animal {
 *     open fun sound() {
 *         println("Animal sound")
 *     }
 * }
 *
 * class Dog : Animal() {
 *     override fun sound() {
 *         println("Bark")
 *     }
 * }
 * Remember:
 * class → final by default
 * open class → can be inherited
 * open fun → can be overridden
 * override → subclass implementation
 * 6. Abstract class
 *
 * Same broad OOP idea you're already familiar with:
 *
 * abstract class Animal {
 *
 *     abstract fun sound()
 *
 *     fun breathe() {
 *         println("Breathing")
 *     }
 * }
 *
 * Subclass:
 *
 * class Dog : Animal() {
 *
 *     override fun sound() {
 *         println("Bark")
 *     }
 * }
 *
 * You can't instantiate:
 *
 * Animal()
 *
 * because it's abstract.
 *
 * 7. Interface
 *
 * Kotlin interfaces can contain both abstract and implemented functions:
 *
 * interface Clickable {
 *
 *     fun onClick()
 *
 *     fun showMessage() {
 *         println("Clicked")
 *     }
 * }
 *
 * Implementation:
 *
 * class Button : Clickable {
 *
 *     override fun onClick() {
 *         println("Button clicked")
 *     }
 * }
 *
 * A class can implement multiple interfaces:
 *
 * class Button : Clickable, Serializable
 */


data class Employee(
    val id: Int,
    val name: String,
    val department: String
)

fun main(){
    val employee1 = Employee(1, "Raj", "Android")
    println(employee1) // A data class generates a useful toString() so instead of seeing address we see data
    val employee2 = Employee(1, "Raj", "Android")
    println(employee1 == employee2) // true With a data class equals() is generated using the properties in the primary constructor.
    println(employee1 === employee2) // false

    val employee3 = employee1.copy(
        department = "Backend"
    )
    println(employee1 == employee3) //false
    println(employee1)
    println(employee3)

    val employee4 = employee1.copy(
        name = "Vero"
    )
    println(employee1 == employee4) //false

    val (id,name,department) = employee1
    println(id.toString() + name + department)

    Logger.log("Application started")
    println(Logger.logCount)
    Logger.error("Network failed")
    Logger.log("Application resumed")
    println(Logger.logCount)
    Logger.log("Application stopped")
    println(Logger.logCount)

    val log1 = Logger
    val log2 = Logger
    println(log1.toString() + log2.toString()) // referencing to the same object
    println(log1 == log2) //true
    println(log1 === log2) //true

    val config1 = ApiConfig.createDefault()
    val config2 = ApiConfig.createDefault()

    println(config1 == config2) // false
    println(config1 === config2) // false

}

object Logger{
    fun log(message: String){
        println(message)
        logCount++
    }
    fun error(message: String){
        println(message)
        logCount++
    }

    var logCount : Int =0 //same for the object
}

/**
 * A normal object:
 * object Logger
 * is itself a singleton.
 * A companion object belongs inside a class:
 * class User {
 *     companion object {
 *         ...
 *     }
 * }
 * You can access its members through the class name:
 * User.someFunction()
 * rather than creating a User first.
 */

class ApiConfig{
    companion object{
        val BASE_URL = "https://example.com/"

        fun createDefault():ApiConfig{
            return ApiConfig()
        }
    }
}

/**
 * object Logger
 *     ↓
 * standalone singleton
 *
 * class ApiConfig {
 *     companion object
 * }
 *     ↓
 * object associated with ApiConfig
 *
 * 2. Can you instantiate Logger()?  NO
 * Correct. Logger is already an object. There is no constructor call.
 *
 * 3. Can you instantiate ApiConfig normally?
 * Yes, assuming the class has an accessible constructor:
 *
 * val config = ApiConfig(...)
 *
 * And importantly, the companion object does not make ApiConfig itself a singleton.
 *
 * createDefault() is a member of the companion object, and Kotlin lets you access companion-object
 * members through the containing class name.
 *
 * Conceptually:
 *
 * ApiConfig
 *    │
 *    └── companion object
 *           │
 *           └── createDefault()
 *
 * So:
 *
 * ApiConfig.createDefault()
 * is accessing that companion object.
 *
 * 4. Why can we call ApiConfig.createDefault()?
 * Your explanation is basically right.
 * More precisely:
 * createDefault() is a member of the companion object,
 * and Kotlin lets you access companion-object members through the containing class name.
 *
 * Conceptually:
 *
 * ApiConfig
 *    │
 *    └── companion object
 *           │
 *           └── createDefault()
 * ApiConfig.createDefault()
 * is accessing that companion object.
 *
 * 5. "Is a companion object itself an object?"
 *
 * You answered no, but this is the one correction. ❌
 * Yes, a companion object is literally an object.
 * For example:
 * class ApiConfig {
 *     companion object {
 *         fun createDefault() = ApiConfig()
 *     }
 * }
 *
 * There is an actual companion object associated with ApiConfig.
 * That's why you can think of it as:
 *
 * ApiConfig
 *    │
 *    ├── instance properties/functions
 *    │
 *    └── companion object
 *           │
 *           ├── BASE_URL
 *           └── createDefault()
 *
 * The special part is that Kotlin provides convenient access through:
 * ApiConfig.createDefault()
 * instead of making you explicitly obtain the companion object.
 *
 * Interview sentence to remember:
 * A companion object is a singleton object associated with a class, whose members can be accessed using the class name.
 *
 * That's the clean answer.
 *
 * One more important Kotlin thing: const val
 * const val TAG = "..."
 * const val BASE_URL = "..."
 * val baseUrl = "https://example.com"
 * Read-only after initialization.
 *
 * const val BASE_URL = "https://example.com"
 * A compile-time constant.
 * There are restrictions on what can be const, and it must be known at compile time.
 *
 * For your interview purposes, remember:
 * val       → runtime read-only value
 * const val → compile-time constant
 * And const val is commonly used for constants such as strings and primitive values.
 */