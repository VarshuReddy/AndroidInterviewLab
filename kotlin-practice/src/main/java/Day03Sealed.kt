sealed interface UiState

data class Success(val users:List<User>):UiState
data class Error(val message:String):UiState
data object Loading:UiState
/**
A data object is particularly useful when you have a single stateless singleton value and want
data-object behavior such as a useful toString(), equals(), and hashCode().*/


/**
 * A sealed interface gives you a closed hierarchy.
 * The compiler knows the possible implementations.
 * That's particularly useful with when.
 * "These are the possible states. Have you handled all of them?"
 * Instead of having random combinations such as:
 * isLoading = true,isError = true ,users = null,error = null
 * you model the state as one of several well-defined possibilities:
 * Loading, Success(data) ,Error(message)
 * This is one of the reasons sealed classes/interfaces are so useful in Android architecture.
 */

/**
 * Sealed Class (The Toy Box with Stuff)
 * What it is: A closed family of types that can store its own data and hidden (non-public) rules.
 * The Android Rule: Use it when your UI state (like Loading, Success, or Error) needs to carry actual data
 * (like a list of movies or an error message) and you want to keep some helper variables hidden inside.
 * The Catch: A toy can only belong to one toy box. You can only extend one class. [1]
 * Sealed Interface (The Club Rulebook)
 * What it is: A closed list of rules that says "only these specific classes are allowed to join this group,"
 * but it doesn't hold data or state.
 * The Android Rule: Use it for event handling or actions (like Click or Swipe) where you don't need to save internal data.
 * The Perk: A toy can belong to many clubs at once! A class can implement multiple interfaces. [1]
 */

fun printState(state: UiState) {
    when(state){
        is Success -> println("Success state")
        is Error -> println("Error state")
        is Loading -> println("loading")
    }
}

/**
Enum is for a fixed set of constants where all values are instances of the same enum type.
Sealed types are for a restricted hierarchy where each subtype can have different data, behavior,
or even different classes.

Enum: same structure, different values.

Sealed: variants can have different structures.
 */


enum class UserRole(val level:Int){
    GUEST(1),
    USER(2),
    ADMIN(3) ;

    fun hasAdminAccess(): Boolean{
        return level==3 // this == ADMIN
    }
}

enum class UserRole2(
    val level: Int,
    val displayName: String
):Describable {
    GUEST(1, "Guest"),
    USER(2, "User"),
    ADMIN(3, "Administrator");

    override fun description(): String {
        return when (this) {
            GUEST -> "Limited access"
            USER -> "Normal access"
            ADMIN -> "Full access"
        }
    }
}

/**
 * An enum cannot extend another class, because every enum already ultimately derives from Enum.
 *
 * But it can implement interfaces, including multiple interfaces.
 */

interface Describable {
    fun description(): String
}

fun getAccessMessage(role: UserRole): String{
    return when(role){
        UserRole.GUEST -> "Limited access"
        UserRole.ADMIN -> "Full access"
        UserRole.USER -> "Normal access"
    }
}

fun main(){
    val state: UiState = Success(listOf())
    printState(state)

    println(UserRole.entries) //[GUEST, USER, ADMIN]
    println(UserRole.values()) //[LUserRole;@2ef9b8bc
    println(UserRole.valueOf("ADMIN")) // ADMIN
//    println(UserRole.valueOf("admin")) // .IllegalArgumentException
    println(UserRole2.ADMIN.displayName)

    val role:UserRole2 = UserRole2.ADMIN
    println(role.name)
    val roleD:Describable = UserRole2.ADMIN
    println(roleD.description())

}
