package com.example.quizeapp

object QuestionBank {

    fun getQuestions(category: String): List<Question> {

        return when (category) {

            "C" -> listOf(

                Question("Who developed C language?",
                    "Dennis Ritchie",
                    "James Gosling",
                    "Guido van Rossum",
                    "Bjarne Stroustrup",
                    1),

                Question("C language was developed in which year?",
                    "1965",
                    "1972",
                    "1985",
                    "1991",
                    2),

                Question("C language is mainly used for?",
                    "Web Development",
                    "System Programming",
                    "Database Management",
                    "Mobile Apps",
                    2),

                Question("Which header file is used for printf()?",
                    "stdlib.h",
                    "stdio.h",
                    "string.h",
                    "math.h",
                    2),

                Question("Which symbol is used to end a statement in C?",
                    ".",
                    ";",
                    ":",
                    ",",
                    2),

                Question("Which data type is used to store integers?",
                    "float",
                    "char",
                    "int",
                    "double",
                    3),

                Question("Which operator is used for multiplication?",
                    "*",
                    "x",
                    "%",
                    "#",
                    1),

                Question("Which loop is used when number of iterations is known?",
                    "while",
                    "for",
                    "do-while",
                    "switch",
                    2),

                Question("Which function is used to take input in C?",
                    "printf()",
                    "scanf()",
                    "cin",
                    "input()",
                    2),

                Question("C is a ___ language?",
                    "Object Oriented",
                    "Procedural",
                    "Functional",
                    "Markup",
                    2)
            )


            "C++" -> listOf(

                Question("Who developed C++?",
                    "Dennis Ritchie",
                    "Bjarne Stroustrup",
                    "James Gosling",
                    "Guido van Rossum",
                    2),

                Question("C++ was developed in which year?",
                    "1972",
                    "1985",
                    "1991",
                    "2000",
                    2),

                Question("C++ is an extension of which language?",
                    "Java",
                    "C",
                    "Python",
                    "C#",
                    2),

                Question("C++ supports which programming paradigm?",
                    "Procedural only",
                    "Object-Oriented only",
                    "Both Procedural and Object-Oriented",
                    "Functional only",
                    3),

                Question("Which symbol is used for scope resolution operator?",
                    ".",
                    "::",
                    "->",
                    ":",
                    2),

                Question("Which keyword is used to define a class?",
                    "struct",
                    "object",
                    "class",
                    "define",
                    3),

                Question("Which of the following is a correct way to declare a pointer?",
                    "int ptr;",
                    "int *ptr;",
                    "pointer int ptr;",
                    "*int ptr;",
                    2),

                Question("Which function is used to display output in C++?",
                    "printf()",
                    "cout",
                    "scanf()",
                    "input()",
                    2),

                Question("Which operator is used to access class members using pointer?",
                    ".",
                    "::",
                    "->",
                    "#",
                    3),

                Question("Which concept allows the same function name with different parameters?",
                    "Encapsulation",
                    "Inheritance",
                    "Polymorphism",
                    "Abstraction",
                    3)
            )


            "Python" -> listOf(

                Question("Who developed Python?",
                    "Dennis Ritchie",
                    "Guido van Rossum",
                    "James Gosling",
                    "Bjarne Stroustrup",
                    2),

                Question("Python was released in which year?",
                    "1989",
                    "1991",
                    "2000",
                    "1995",
                    2),

                Question("Python is a ___ language?",
                    "Low Level",
                    "High Level",
                    "Assembly",
                    "Machine",
                    2),

                Question("Which symbol is used for comments in Python?",
                    "//",
                    "#",
                    "/* */",
                    "--",
                    2),

                Question("Which keyword is used to define a function in Python?",
                    "func",
                    "define",
                    "def",
                    "function",
                    3),

                Question("Which data type is used to store True or False?",
                    "int",
                    "str",
                    "bool",
                    "float",
                    3),

                Question("Which of the following is used to print output in Python?",
                    "echo()",
                    "cout",
                    "print()",
                    "printf()",
                    3),

                Question("Which operator is used for exponentiation?",
                    "^",
                    "*",
                    "**",
                    "//",
                    3),

                Question("Which keyword is used for a loop in Python?",
                    "loop",
                    "repeat",
                    "for",
                    "iterate",
                    3),

                Question("Which collection type is immutable?",
                    "List",
                    "Dictionary",
                    "Tuple",
                    "Set",
                    3)
            )


            "HTML" -> listOf(

                Question("HTML stands for?",
                    "Hyper Text Markup Language",
                    "High Text Machine Language",
                    "Hyper Transfer Markup Language",
                    "Home Tool Markup Language",
                    1),

                Question("HTML is used for?",
                    "Styling web pages",
                    "Structuring web pages",
                    "Database management",
                    "Programming logic",
                    2),

                Question("Which tag is used to create a hyperlink?",
                    "<link>",
                    "<a>",
                    "<href>",
                    "<url>",
                    2),

                Question("Which tag is used to insert an image?",
                    "<image>",
                    "<img>",
                    "<src>",
                    "<picture>",
                    2),

                Question("Which tag is used for the largest heading?",
                    "<h6>",
                    "<head>",
                    "<h1>",
                    "<heading>",
                    3),

                Question("Which attribute is used to provide alternate text for an image?",
                    "title",
                    "src",
                    "alt",
                    "href",
                    3),

                Question("Which tag is used to create an ordered list?",
                    "<ul>",
                    "<ol>",
                    "<li>",
                    "<list>",
                    2),

                Question("Which tag is used to create a table row?",
                    "<td>",
                    "<tr>",
                    "<th>",
                    "<table>",
                    2),

                Question("Which tag is used to create a line break?",
                    "<break>",
                    "<br>",
                    "<lb>",
                    "<hr>",
                    2),

                Question("HTML files are saved with which extension?",
                    ".ht",
                    ".html",
                    ".hml",
                    ".web",
                    2)
            )

            "Kotlin" -> listOf(

                Question("Kotlin was developed by?",
                    "Google",
                    "JetBrains",
                    "Microsoft",
                    "Oracle",
                    2),

                Question("Kotlin is mainly used for?",
                    "Android Development",
                    "iOS Development",
                    "Game Development",
                    "Database",
                    1),

                Question("Which keyword is used to declare a variable in Kotlin?",
                    "var",
                    "int",
                    "let",
                    "define",
                    1),

                Question("Which keyword is used to declare a constant value?",
                    "var",
                    "const",
                    "val",
                    "final",
                    3),

                Question("Kotlin is a ___ typed language?",
                    "Weakly",
                    "Strongly",
                    "No type",
                    "Dynamic only",
                    2),

                Question("Which symbol is used for string interpolation in Kotlin?",
                    "#",
                    "@",
                    "$",
                    "%",
                    3),

                Question("Which function is entry point in Kotlin program?",
                    "start()",
                    "main()",
                    "run()",
                    "init()",
                    2),

                Question("Kotlin supports?",
                    "Only OOP",
                    "Only Functional",
                    "Both OOP and Functional",
                    "None",
                    3),

                Question("Which keyword is used to create a class?",
                    "define",
                    "class",
                    "object",
                    "new",
                    2),

                Question("Which operator is used for null safety check?",
                    "!!",
                    "??",
                    "?:",
                    "->",
                    1)
            )


            "C#" -> listOf(

                Question("C# was developed by?",
                    "Microsoft",
                    "Google",
                    "Apple",
                    "IBM",
                    1),

                Question("C# is mainly used for?",
                    "Web Development",
                    "Game Development",
                    "Windows Applications",
                    "All of the above",
                    4),

                Question("Which keyword is used to define a class in C#?",
                    "define",
                    "class",
                    "object",
                    "struct",
                    2),

                Question("Which symbol is used for single-line comment in C#?",
                    "#",
                    "//",
                    "/* */",
                    "<!-- -->",
                    2),

                Question("C# runs on which framework?",
                    ".NET",
                    "JVM",
                    "Python VM",
                    "Node",
                    1),

                Question("Which method is the entry point of C# program?",
                    "start()",
                    "run()",
                    "main()",
                    "Main()",
                    4),

                Question("Which keyword is used to inherit a class in C#?",
                    "extends",
                    "inherits",
                    ":",
                    "implements",
                    3),

                Question("Which keyword is used to create an object?",
                    "create",
                    "new",
                    "object",
                    "make",
                    2),

                Question("C# is a ___ typed language?",
                    "Weakly",
                    "Strongly",
                    "No type",
                    "Dynamic only",
                    2),

                Question("Which access modifier makes members accessible everywhere?",
                    "private",
                    "protected",
                    "public",
                    "internal",
                    3)
            )


            "Java" -> listOf(

                Question("Java was developed by?",
                    "Dennis Ritchie",
                    "James Gosling",
                    "Guido van Rossum",
                    "Bjarne Stroustrup",
                    2),

                Question("Java was originally developed at?",
                    "Microsoft",
                    "Sun Microsystems",
                    "Google",
                    "IBM",
                    2),

                Question("Which keyword is used to define a class in Java?",
                    "define",
                    "class",
                    "object",
                    "struct",
                    2),

                Question("Which method is the entry point of Java program?",
                    "start()",
                    "run()",
                    "main()",
                    "Main()",
                    3),

                Question("Java runs on which platform?",
                    "JVM",
                    "Python VM",
                    ".NET",
                    "Node",
                    1),

                Question("Which keyword is used for inheritance in Java?",
                    "implements",
                    "inherits",
                    "extends",
                    "super",
                    3),

                Question("Which symbol is used for single-line comment in Java?",
                    "#",
                    "//",
                    "/* */",
                    "<!-- -->",
                    2),

                Question("Java is a ___ typed language?",
                    "Weakly",
                    "Strongly",
                    "No type",
                    "Dynamic only",
                    2),

                Question("Which keyword is used to create an object?",
                    "create",
                    "new",
                    "object",
                    "make",
                    2),

                Question("Which package is imported by default in Java?",
                    "java.io",
                    "java.util",
                    "java.lang",
                    "java.net",
                    3)
            )


            "PHP" -> listOf(

                Question("PHP stands for?",
                    "Personal Home Page",
                    "Private Home Page",
                    "PHP Hypertext Preprocessor",
                    "Public Hosting Page",
                    3),

                Question("PHP is mainly used for?",
                    "Game Development",
                    "Web Development",
                    "Android Apps",
                    "Machine Learning",
                    2),

                Question("Which symbol is used to start a variable in PHP?",
                    "#",
                    "$",
                    "@",
                    "&",
                    2),

                Question("PHP files have extension?",
                    ".html",
                    ".java",
                    ".php",
                    ".py",
                    3),

                Question("Which function is used to print output in PHP?",
                    "echo",
                    "print()",
                    "console.log()",
                    "System.out",
                    1),

                Question("PHP runs on?",
                    "Client Side",
                    "Server Side",
                    "Both",
                    "None",
                    2),

                Question("Which symbol is used for single-line comment in PHP?",
                    "//",
                    "/* */",
                    "#",
                    "Both // and #",
                    4),

                Question("Which function is used to connect MySQL in PHP (modern)?",
                    "mysql_connect()",
                    "mysqli_connect()",
                    "connect_db()",
                    "db_open()",
                    2),

                Question("PHP is a ___ typed language?",
                    "Strongly",
                    "Strict",
                    "Loosely",
                    "Static",
                    3)
            )


            else -> listOf()
        }
    }
}
