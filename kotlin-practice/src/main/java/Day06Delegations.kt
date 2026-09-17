/**
 * Instead of implementing something yourself, you give the responsibility to another object.
 *
 * interface Printer {
 *     fun print()
 * }
 *class RealPrinter : Printer {
 *     override fun print() {
 *         println("Printing...")
 *     }
 * }
 * class PrinterManager(
 *     private val printer: Printer
 * ) : Printer {
 *
 *     override fun print() {
 *         printer.print()
 *     }
 * }  PrinterManager doesn't really know how to print.
 * "When somebody asks me to print, I'll ask my printer to do it."
 *
 * class PrinterManager(
 *     printer: Printer
 * ) : Printer by printer
 *
 * That's Kotlin's delegation syntax.
 *
 * Now:
 *
 * val printer = RealPrinter()
 * val manager = PrinterManager(printer)
 * manager.print()
 *
 * Printing...
 *
 * The print() call is automatically delegated to RealPrinter.
 *
 * Without delegation:
 * override fun print() {
 *     printer.print()
 * }
 *
 * With delegation:
 * Printer by printer
 *
 * Kotlin generates the forwarding implementation for you.
 * So you get composition + less boilerplate.
 *
 * Inheritance:
 *
 * PrinterManager
 *       ↓
 *     IS-A
 *    Printer
 *
 * You're saying:
 *
 * PrinterManager is a Printer.
 *
 * Delegation:
 *
 * PrinterManager
 *       |
 *       ↓
 *     HAS-A
 *    Printer
 *
 * You're saying:
 *
 * PrinterManager has a Printer and delegates the work to it.
 *
 * So:
 *
 * Inheritance → IS-A
 * Delegation   → HAS-A
 *
 */


interface PaymentProcessor{
    fun pay(amount:Double)
}

class UpiPaymentProcessor : PaymentProcessor{
    override fun pay(amount: Double) {
        println("Paid UPI $amount")
    }
}

class PaymentManager(val paymentProcessor: PaymentProcessor):PaymentProcessor by paymentProcessor{
}


// PaymentManager implements PaymentProcessor, but instead of implementing its methods itself,
// it delegates those method calls to the paymentProcessor object.

fun main(){
    val manager = PaymentManager(UpiPaymentProcessor())
    manager.pay(500.0)

}

/**
 * val name by lazy { ... }
 * That's property delegation.
 * The general idea is:
 * property
 *    ↓
 * delegates its behavior to
 *    ↓
 * another object
 *
 *val database by lazy {
 *     println("Creating database")
 *     createDatabase()
 * }
 *
 */