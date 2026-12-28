package com.example.quiz

data class Question(val text: String, val options: List<String>, val answer: Int)

private fun q(text: String, answer: Int, vararg options: String) = Question(text, options.toList(), answer)

val QUIZZES = mapOf(
    "Programming" to listOf(
        q("Which Kotlin keyword declares a read-only variable?", 1, "var", "val", "let", "def"),
        q("Which data structure is last in, first out?", 0, "Stack", "Queue", "Tree", "Graph"),
        q("What is the time complexity of binary search?", 2, "O(n)", "O(n²)", "O(log n)", "O(1)"),
        q("Which OOP concept hides internal state?", 3, "Inheritance", "Recursion", "Overloading", "Encapsulation"),
        q("Which method is called first when an Activity is created?", 0, "onCreate", "onStart", "onResume", "onPause")),
    "Databases" to listOf(
        q("Which SQL command reads data?", 2, "INSERT", "UPDATE", "SELECT", "DROP"),
        q("What uniquely identifies a row?", 0, "Primary key", "Foreign key", "View", "Index name"),
        q("Which normal form removes partial dependencies?", 1, "1NF", "2NF", "3NF", "BCNF"),
        q("What does the A in ACID stand for?", 3, "Availability", "Accuracy", "Access", "Atomicity"),
        q("Which clause filters grouped results?", 1, "WHERE", "HAVING", "ORDER BY", "LIMIT")),
    "Networking" to listOf(
        q("How many layers does the OSI model have?", 2, "4", "5", "7", "8"),
        q("Which protocol secures web traffic?", 0, "HTTPS", "FTP", "Telnet", "SMTP"),
        q("Which device forwards packets between networks?", 3, "Hub", "Repeater", "Modem cable", "Router"),
        q("How many bits are in an IPv4 address?", 1, "16", "32", "64", "128"),
        q("Which service turns domain names into IP addresses?", 0, "DNS", "DHCP", "NAT", "ARP")))
