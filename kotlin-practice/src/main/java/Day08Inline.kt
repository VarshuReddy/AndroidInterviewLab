import jdk.javadoc.internal.tool.Main.execute

/**
 * inline
 *   ↓
 * lambda can be inlined
 *   ↓
 * non-local return may be allowed
 *
 * noinline
 *   ↓
 * this lambda stays as a normal function value
 *
 * crossinline
 *   ↓
 * lambda is still inline
 *   ↓
 * non-local return NOT allowed
 */

 inline fun execute(action: () -> Unit) {
    action()
}

fun test() {
    execute {
        println("Inside")
        return // if no inline return is prohibited here
//        return@execute    // no inline then inside after is also printed
    }

    println("After")
}

inline fun process(
    first: () -> Unit,
    noinline second: () -> Unit
) {
    first()
    second()
}

inline fun executeLater(
    crossinline action: () -> Unit
) {
    val runnable = Runnable {
        action()
    }

    runnable.run()
}

fun test2() {
    executeLater {
        println("Hello")
//         return        crossinline prevents return here
    }
}
fun main(){
    test() // Inside
    process({
        println("first")
    },{
        println("second")
    })
    test2()
}

/**
 * "Why does Kotlin have inline functions?"
 *
 * You can give a solid answer:
 *
 * Inline functions allow the compiler to replace the function call with the function body at the call site, which can reduce overhead from higher-order functions and lambdas. They also enable non-local returns from inline lambdas.
 *
 * Then:
 *
 * noinline prevents a particular lambda parameter from being inlined, while crossinline prevents non-local returns from an inline lambda.
 */