import java.util.*;

public class QuestionBank {

    public static List<Question> getEasyQuestions() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("What is the size of int in Java?",
                Arrays.asList("2 bytes", "4 bytes", "8 bytes", "Depends on system"), 1));
        questions.add(new Question("Which keyword is used to inherit a class in Java?",
                Arrays.asList("this", "super", "extends", "implements"), 2));
        questions.add(new Question("Which of these is not a Java primitive type?",
                Arrays.asList("int", "float", "boolean", "string"), 3));
        questions.add(new Question("Which method is the entry point of Java programs?",
                Arrays.asList("start()", "main()", "run()", "execute()"), 1));
        questions.add(new Question("Which company originally developed Java?",
                Arrays.asList("Microsoft", "Oracle", "Sun Microsystems", "IBM"), 2));
        questions.add(new Question("Which symbol is used to end a statement in Java?",
                Arrays.asList(".", ";", ":", ","), 1));
        questions.add(new Question("What does JVM stand for?",
                Arrays.asList("Java Virtual Machine", "Java Variable Method", "Joint Virtual Method", "None"), 0));
        questions.add(new Question("Which package contains Scanner class?",
                Arrays.asList("java.io", "java.util", "java.lang", "java.net"), 1));
        questions.add(new Question("Which loop executes at least once?",
                Arrays.asList("for", "while", "do-while", "foreach"), 2));
        questions.add(new Question("Which keyword is used to define a constant variable?",
                Arrays.asList("final", "static", "const", "constant"), 0));
        return questions;
    }

    public static List<Question> getMediumQuestions() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Which collection class allows key-value pairs and maintains order?",
                Arrays.asList("HashMap", "TreeMap", "LinkedHashMap", "Hashtable"), 2));
        questions.add(new Question("Which exception is thrown when dividing by zero?",
                Arrays.asList("ArithmeticException", "NullPointerException", "IllegalArgumentException", "Exception"), 0));
        questions.add(new Question("Which interface is implemented by ArrayList?",
                Arrays.asList("Map", "List", "Set", "Collection"), 1));
        questions.add(new Question("Which keyword prevents inheritance?",
                Arrays.asList("private", "static", "final", "protected"), 2));
        questions.add(new Question("What does JDK stand for?",
                Arrays.asList("Java Development Kit", "Java Deployment Key", "Java Design Kernel", "None"), 0));
        questions.add(new Question("Which of these is checked exception?",
                Arrays.asList("NullPointerException", "IOException", "ArithmeticException", "ArrayIndexOutOfBoundsException"), 1));
        questions.add(new Question("Which method is called before garbage collection?",
                Arrays.asList("final()", "finalize()", "destroy()", "dispose()"), 1));
        questions.add(new Question("Which keyword is used for memory allocation?",
                Arrays.asList("malloc", "alloc", "new", "create"), 2));
        questions.add(new Question("Which class is parent of all classes in Java?",
                Arrays.asList("Object", "Class", "Runtime", "Base"), 0));
        questions.add(new Question("Which operator is used for object reference comparison?",
                Arrays.asList("==", "equals()", "!=", "compareTo()"), 0));
        return questions;
    }

    public static List<Question> getHardQuestions() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Which design pattern does Java Singleton represent?",
                Arrays.asList("Creational", "Structural", "Behavioral", "Adapter"), 0));
        questions.add(new Question("Which class is used for creating threads in Java?",
                Arrays.asList("Runnable", "Thread", "Executor", "Callable"), 1));
        questions.add(new Question("Which Java keyword is used for multithreading?",
                Arrays.asList("multithread", "thread", "synchronized", "parallel"), 2));
        questions.add(new Question("Which type of class cannot be instantiated?",
                Arrays.asList("Abstract", "Final", "Static", "Concrete"), 0));
        questions.add(new Question("Which collection doesn’t allow duplicate elements?",
                Arrays.asList("List", "Map", "Set", "Queue"), 2));
        questions.add(new Question("Which class handles character-based I/O?",
                Arrays.asList("InputStream", "OutputStream", "Reader", "Writer"), 2));
        questions.add(new Question("Which of these is a marker interface?",
                Arrays.asList("Serializable", "Cloneable", "Remote", "All of these"), 3));
        questions.add(new Question("Which keyword is used to handle exceptions?",
                Arrays.asList("catch", "try", "throw", "throws"), 1));
        questions.add(new Question("Which principle is violated if class has multiple responsibilities?",
                Arrays.asList("OCP", "SRP", "LSP", "DIP"), 1));
        questions.add(new Question("Which of these supports method references (::) in Java?",
                Arrays.asList("Java 6", "Java 7", "Java 8", "Java 9"), 2));
        return questions;
    }
}
