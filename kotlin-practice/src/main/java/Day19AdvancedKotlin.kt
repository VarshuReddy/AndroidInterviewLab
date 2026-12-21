/**
 * ====================================================================================
 * 1. REIFIED TYPE PARAMETERS (Solving JVM Type Erasure)
 * ====================================================================================
 * Normal Generics:
 * At runtime, the JVM erases generic types:
 * List<String>  ──(runtime)──▶  List<*>
 * List<Int>     ──(runtime)──▶  List<*>
 *
 * So a normal generic function CANNOT check: `if (value is T)` ❌
 *
 * Solution: `inline` + `reified`
 * Because an `inline` function copies its bytecode directly to the call site,
 * the compiler knows the exact type `T` at every call site!
 *
 * Call site: parseJson<User>(json)
 *       │
 *       ▼ compiler pastes body & replaces T with User
 * val result = gson.fromJson(json, User::class.java)
 */

inline fun <reified T> isTypeOf(value: Any): Boolean {
    return value is T // ✅ Works because T is reified!
}

inline fun <reified T> List<*>.filterByType(): List<T> {
    return this.filterIsInstance<T>()
}
/**
 * ====================================================================================
 * 2. VALUE CLASS (Inline Classes - Type Safety Without Heap Allocation)
 * ====================================================================================
 * Problem with plain primitives:
 * fun fetchOrder(userId: String, orderId: String)
 * Easy to accidentally swap arguments: fetchOrder(orderId, userId) 💥
 *
 * Problem with normal `data class UserId(val value: String)`:
 * Creates a wrapper object on the heap (extra memory + GC overhead).
 *
 * Solution: `@JvmInline value class`
 * Compile time ──▶ Strong type safety (UserId != OrderId)
 * Runtime      ──▶ Unboxed to raw String (no wrapper object allocated!)
 */

@JvmInline
value class UserId(val value: String)

@JvmInline
value class OrderId(val value: String)

fun fetchOrder(userId: UserId, orderId: OrderId) {
    println("Fetching order ${orderId.value} for user ${userId.value}")
}

/**
 * ====================================================================================
 * 3. SEQUENCE vs ITERABLE (Lazy vs Eager Collection Processing)
 * ====================================================================================
 * Iterable (List, Set): EAGER & HORIZONTAL
 * list.filter { ... }.map { ... }.first()
 * Step 1: filter runs on ALL 1,000,000 items ──▶ creates temporary List
 * Step 2: map runs on ALL matching items   ──▶ creates temporary List
 * Step 3: first() picks 1 item
 *
 * Sequence: LAZY & VERTICAL (element-by-element)
 * list.asSequence().filter { ... }.map { ... }.first()
 * Item 1 ──▶ filter ──▶ map ──▶ first() ✅ STOPS IMMEDIATELY! (Items 2..1M never touched)
 *
 * Interview Rule:
 * - Small lists (< 1,000 items) or no short-circuiting ──▶ List (Iterable) is faster (no Sequence object overhead)
 * - Large lists + chained operators + `first()` / `take(n)` ──▶ Sequence wins
 */
fun sequenceDemo() {
    val numbers = listOf(1, 2, 3, 4, 5)

    // Lazy pipeline: stops as soon as it finds the first transformed value > 4
    val firstMatch = numbers.asSequence()
        .filter {
            println("Filtering $it")
            it % 2 == 1
        }
        .map {
            println("Mapping $it")
            it * 3
        }
        .first { it > 4 }

    println("Result: $firstMatch")
    // Notice: 4 and 5 are NEVER filtered or mapped!
}

fun main() {
    // 1. Reified
    println(isTypeOf<String>("Hello")) // true
    println(isTypeOf<Int>("Hello"))    // false

    // 2. Value class
    val uid = UserId("U-101")
    val oid = OrderId("O-999")
    fetchOrder(uid, oid)
    // fetchOrder(oid, uid) // ❌ Compile-time error!

    // 3. Sequence
    sequenceDemo()
}