/**
 * An extension lets you add a function to an existing class
 * without modifying that class or inheriting from it.
 */

fun main(){
    println("Varshini".isLong())
    println(2.isEven())
    println("An".isShort)
}

fun String.isLong(): Boolean{
    return this.length>5
}
fun Int.isEven(): Boolean = this%2==0

val  String.isShort : Boolean
    get() = this.length<=3

/**
 * More importantly, extensions are useful when you want to add domain-specific behavior
 * to an existing type without modifying that type.
 *
 * fun User.toDisplayName(): String {
 *     return "$name (${age})"
 * }
 *
 * Then:
 *
 * user.toDisplayName()
 *
 * instead of:
 *
 * UserUtils.toDisplayName(user)
 *
 * class User {
 *     private val password = "1234"
 * }
 *
 * fun User.showPassword(): String {
 *     return password   // ❌ Cannot access private property
 * }
 *
 * An extension is not actually a member of the class, so it doesn't get the class's private access.
 *
 * You can access public/internal/protected-accessible things according to the normal visibility rules,
 * but not a private member of the class.
 * Member functions are dynamically dispatched based on runtime type.
 * Extension functions are statically resolved based on declared type.
 *
 * The actual member function wins over the extension.
 *
 * So extension functions don't override existing members.
 */





