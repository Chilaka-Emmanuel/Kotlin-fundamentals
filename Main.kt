import java.io.File

data class Expenses(
    val title: String,
    val amount: Double,
    val category: String
)

fun addExpenses(expenses: MutableList<Expenses>) {
    print("Add Expense: ")
    val title = readlnOrNull() ?: return
    
    if (title.isBlank()) {
        println("Title cannot be empty.")
        return
    }

    print("Enter Amount: ")
    val rawInput = readlnOrNull()
    val cleanedInput = rawInput?.replace(",","")
    val amount = cleanedInput?.toDoubleOrNull()
    if (amount == null || amount <= 0) {
        println("Invalid amount. Please enter a number greater than 0.")
        return
    }

    print("Enter category: ")
    val category = readlnOrNull()?.trim()

    if (category.isNullOrBlank()) {
        println("Category cannot be empty.")
        return
    }

    expenses.add(Expenses(title, amount, category))
    println("Expense Added!")
    saveExpenses(expenses)
}

fun viewExpenses(expenses: List<Expenses>) {
    if (expenses.isEmpty()) {
        println("No expenses found")
        return
    }
    println("\nYour Expenses: ")
    expenses.forEachIndexed { index, expenses ->
        println("${index + 1}.${expenses.title} - ${expenses.amount} (${expenses.category})")
    }
    var total = 0.0
    for (expense in expenses) {
        total += expense.amount
    }
    println("\nTotal: $total")
}

fun deleteExpenses(expenses: MutableList<Expenses>) {
    viewExpenses(expenses)
    print("Enter expense number to delete: ")
        val index = readlnOrNull()?.toIntOrNull()?.minus(1)?:
        return
        if (index in expenses.indices) { expenses.removeAt(index)
            println("Expense removed!") }
        else { println("Invalid number")}
    saveExpenses(expenses)
    }

fun viewByCategory(expenses: List<Expenses>) {
    if (expenses.isEmpty()) {
        println("No expenses found.")
        return
    }

    print("Enter category to view: ")
    val input = readlnOrNull()?.trim()

    if (input.isNullOrBlank()) {
        println("Category cannot be empty.")
        return
    }

    val filtered = expenses.filter {
        it.category.equals(input, ignoreCase = true)
    }

    if (filtered.isEmpty()) {
        println("No expenses found in this category.")
        return
    }

    println("\nExpenses in $input:")

    var total = 0.0
    filtered.forEachIndexed {index, expenses ->
        println("${index+1}. ${expenses.title} - ${expenses.amount}")
        total += expenses.amount
    }
    println("Total for $input: $total")
}

fun viewCategoryTotals(expenses: List<Expenses>) {
    if (expenses.isEmpty()) {
        println("No expenses found.")
        return
    }
    val grouped = expenses.groupBy{it.category}
    for ((category, expenseList) in grouped) {
        val total = expenseList.sumOf { it.amount }
        println("$category: $total")
    }
}

fun sortExpenses(expenses: List<Expenses>) {
    if (expenses.isEmpty()) {
        println("No expenses to sort.")
        return
    }
        println("\n===Sort Expenses===")
        println("1.Amount (Low - High)")
        println("2.Amount (High - Low)")
        println("3.Title (A - Z)")
        println("4.Category (A - Z)")

        print("Choose an option: ")

        when(readlnOrNull()) {
            "1" -> {
                val sorted = expenses.sortedBy{it.amount}
                sorted.forEachIndexed{index, expense ->
                    println("${index+1}. ${expense.title} - ${expense.amount} - ${expense.category}")
                }
            }
            "2" -> {
                val sorted = expenses.sortedByDescending{it.amount}
                sorted.forEachIndexed{index, expense ->
                    println("${index+1}. ${expense.title} - ${expense.amount} - ${expense.category}")
                }
            }
            "3" -> {
                val sorted = expenses.sortedBy{it.title}
                sorted.forEachIndexed{index, expense ->
                    println("${index+1}. ${expense.title} - ${expense.amount} - ${expense.category}")
                }
            }
            "4" -> {
                val sorted = expenses.sortedBy{it.category}
                sorted.forEachIndexed{index, expense ->
                    println("${index+1}. ${expense.title} - ${expense.amount} - ${expense.category}")
                }
            }
            else -> println("Invalid option")
        }
}

fun saveExpenses(expenses: List<Expenses>) {
    val file = File("expenses.txt")

    file.printWriter().use { writer ->
        expenses.forEach{ expense ->
            writer.println("${expense.title},${expense.amount},${expense.category}")
        }
    }
}

fun loadExpenses(string: String): MutableList<Expenses> {
    val expenses = mutableListOf<Expenses>()
    val file = File("expenses.txt")
    if(!file.exists()) return expenses
    file.forEachLine { line ->
        val parts = line.split(",")

        if (parts.size == 3) {
            val title = parts[0]
            val amount = parts[1].toDouble()
            val category = parts[2]

            expenses.add(Expenses(title, amount, category))
        }
    }
    return expenses
}

fun main() {
    // val expenses = mutableListOf<Expenses>()
    val expenses = loadExpenses("expenses.txt").toMutableList()
    while (true) {
        println("1.Add Expense")
        println("2.View Expenses")
        println("3.View By Category")
        println("4.View Category Totals")
        println("5.Sort Expenses")
        println("6.Delete Expenses")
        print("Choose an option: ")

        when (readlnOrNull()) {
            "1" -> addExpenses(expenses)
            "2" -> viewExpenses(expenses)
            "3" -> viewByCategory(expenses)
            "4" -> viewCategoryTotals(expenses)
            "5" -> sortExpenses(expenses)
            "6" -> deleteExpenses(expenses)
        }
    }
}