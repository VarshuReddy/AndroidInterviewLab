
/**Your program should be able to:
Store a user's name
Store their age
Store whether they're logged in
Have a function that prints a greeting
Have a function that determines whether the user is:
a minor
an adult
Have a function that prints different messages depending on whether they're logged in.
Your greeting function should have a default parameter.
Call at least one function using a named argument.
Use a when somewhere instead of an if.
Change something declared with var and observe what happens.*/

fun main() {

    val user = User("Raj", 19, true, "raj@e.com")
    /**
    change var value
     */
    user.loggedIn = false
    greet(user.name)
    val isminor = isMinor(age = user.age)
    val user2 = User("Vero", 17, false, null)
    greet()
    val isminor2 = isMinor(age = user2.age)


    val users = listOf(
        User("Raj", 19, true, "raj@e.com"),
        User("Vero", 17, false, null),
        User("Sam", 25, true, "sam@gmail.com"),
        User("Anu", 16, true, null),
        User("John", 31, false, "john@gmail.com")
    )

//    Part A: Print the names of all users.
    users.forEach { user -> println(user.name) }
//    Part B: Create a new collection containing only adult users.
    val newUsers = users.filter { user -> user.age > 17 }
//    Part C: Create a collection containing only logged-in users.
    val loggedInUsers = users.filter { it.loggedIn }
//    Part D:Create a collection containing the names of logged-in users.
    val loggedInNames = loggedInUsers.map { it.name }  //returns collections
//    Part E:Find the first user whose email is null.
    val noEmailName = users.find { it.email == null }?.name
//    Part F:Check whether any user is a minor.
    users.any { it.age < 18 }
//    Part G:Check whether all users have names that aren't blank.
    users.all { it.name.isNotBlank() }
//    Part H:Create a collection of email addresses for users who actually have an email.
    val noEmailUsers = users.mapNotNull { it.email }
//    Part I: Sort users by age.
    val sortedusers = users.sortedBy { it.age }
//    Part J:Now calculate the total age of all users.
    users.sumOf { it.age }

    /**
    filter      → keep some items
    map         → transform every item
    forEach     → do something for every item
    any         → does at least one match?
    all         → do all match?
    find        → give me the first matching item
    mapNotNull  → transform + remove nulls */

    println(calculate(10, 5) { a, b -> a + b })
    println(calculate(10, 5, { a, b -> a - b }))
    println(calculate(10, 5) { a, b -> a * b })
    calculate(10, 5, ::add)
    calculate(10, 5, subtract)

    val result = getOperation("add")
    println(result(10, 5))

    processUser(user) { println(it.name) }

    val n = user.let { it.name }

    println(user.apply { loggedIn = !loggedIn })

    val nUser = user.also { println(it.name) }

    println(user.run { this.name + this.age })

    val nameEmail = with(user) {
        this.name + this.email
    }
    println(nameEmail)

    /**
      it          this
     ↓             ↓
     let           run
     also          apply
     with

     And:

     RETURNS
     ↓
     ┌──────────────────┐
     │                  │
     OBJECT            RESULT
     │                  │
     apply              let
     also               run
     with
     */

}

data class User(
    val name: String, val age: Int, var loggedIn: Boolean, val email: String?
)

fun greet(name: String = "Ramu") {
    println("Hi There! $name")
}

fun isMinor(age: Int): Boolean = age < 18

fun printMinor(isminor: Boolean) = if (isminor) println("minor")
else println("major")


fun hasLoggedIn(log: Boolean): String = when {
    log -> "logged IN"
    else -> "logged OUT"
}

fun getDisplayName(users: User): String = "${users.name}(${users.email})"

fun getUserStatus(users: User): String = "${users.name} is ${hasLoggedIn(users.loggedIn)}"

fun getEmailDomain(user: User): String = user.email?.split("@")?.get(1) ?: "Unknown"

fun calculate(a: Int, b: Int, op: (Int, Int) -> Int): Int {
//op is essentially a variable that holds a function. Any function that looks like: (Int, Int) -> Int can be given to op.
    return op(a, b)
}

fun add(a: Int, b: Int): Int {
    return a + b
}

val subtract = { a: Int, b: Int -> a - b }

/**Imagine I have a machine:
10
\
→ CALCULATOR → ?
/
5

A calculator knows the two numbers, but it doesn't know what you want to do with them.

Maybe:

10 + 5

Maybe:

10 - 5

Maybe:

10 × 5

So instead of making three calculators:

add()
subtract()
multiply()

we make one calculator and give it the operation we want.*/
/**
 * add(10, 5)
means:
Call the function now.
It produces:
15
::add
means:
Give me the function itself.
You're basically saying:
"Don't execute add. Hand add over to calculate."
This is called a function reference.

calculate(
10,
5,
[function that adds]
)

Inside calculate:

return op(a, b)

becomes conceptually:

return [function that adds](10, 5)
 */

fun getOperation(todo: String): (Int, Int) -> Int {
    return when (todo) {
        "add" -> { a: Int, b: Int -> a + b }
        "subtract" -> { a: Int, b: Int -> a - b }
        "divide" -> { a: Int, b: Int -> a / b }
        else -> { a: Int, b: Int -> a * b }
    }
}

fun processUser(user: User, action: (User) -> Unit) = action(user)

