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

fun main() {

    message {
        print("this is message")
        return@message // local return the print below  won't even execute
    }

    message { print("this is second message") }

}

 fun message(a: () -> Unit) {
    a.invoke()
}

fun a(){
    return
}

/**
 * "Why does Kotlin have inline functions?"
 *
 * You can give a solid answer:
 *
 * Inline functions allow the compiler to replace the function call with the function body at the call site,
 * which can reduce overhead from higher-order functions and lambdas.
 * They also enable non-local returns from inline lambdas.
 *
 * Then:
 *
 * noinline prevents a particular lambda parameter from being inlined, while crossinline prevents non-local returns from an inline lambda.
 */