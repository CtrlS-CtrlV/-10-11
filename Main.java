import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЧАСТИНА 1: Генерація даних (1000+ записів) ===");
        List<Book> books = generateBooks(1000);
        
        // 1. Заповнення колекцій
        List<Book> bookList = new ArrayList<>(books);
        
        Set<String> categoriesSet = new HashSet<>();
        for (Book b : books) categoriesSet.add(b.getCategory());
        
        Map<Integer, Book> bookMap = new HashMap<>();
        for (Book b : books) bookMap.put(b.getId(), b);

        System.out.println("List size: " + bookList.size());
        System.out.println("Unique Categories (Set): " + categoriesSet);
        System.out.println("Map size: " + bookMap.size());

        System.out.println("\n=== ЧАСТИНА 2: Stream API ===");
        runStreamDemo(bookList);

        System.out.println("\n=== ЧАСТИНА 3: Optional ===");
        runOptionalDemo(bookList);

        System.out.println("\n=== ЧАСТИНА 4: Бенчмарки (Performance) ===");
        runBenchmarks();
    }

    public static void runStreamDemo(List<Book> books) {
        List<String> expensiveTitles = books.stream()
                .filter(b -> b.getPrice() > 900)
                .map(Book::getTitle)
                .limit(5)
                .collect(Collectors.toList());
        System.out.println("Top 5 Expensive Books: " + expensiveTitles);

        Map<String, List<Book>> booksByCategory = books.stream()
                .collect(Collectors.groupingBy(Book::getCategory));
        System.out.println("Books in 'IT' category: " + booksByCategory.get("IT").size());

        double avgPrice = books.stream()
                .mapToDouble(Book::getPrice)
                .average()
                .orElse(0.0);
        System.out.println("Average Price: " + String.format("%.2f", avgPrice));
    }

    // Логіка Optional
    public static void runOptionalDemo(List<Book> books) {
        findBookById(books, 500).ifPresent(b -> System.out.println("Found: " + b));
        
        Book defaultBook = findBookById(books, 99999).orElse(new Book(0, "Default", "None", 0));
        System.out.println("Or Else result: " + defaultBook.getTitle());
    }

    public static Optional<Book> findBookById(List<Book> books, int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst();
    }

    // Генератор даних 
    public static List<Book> generateBooks(int count) {
        List<Book> list = new ArrayList<>();
        Random rand = new Random();
        String[] cats = {"IT", "Fantasy", "History", "Science"};
        for (int i = 0; i < count; i++) {
            list.add(new Book(i, "Book #" + i, cats[rand.nextInt(cats.length)], 100 + rand.nextDouble() * 900));
        }
        return list;
    }

    // Бенчмарки 
    public static void runBenchmarks() {
        int size = 100_000;
        System.out.println("Dataset size: " + size);

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        for(int i=0; i<size; i++) { arrayList.add(i); linkedList.add(i); }

        System.out.println("--- List: Get(middle) ---");
        measureTime("ArrayList  Get", () -> arrayList.get(size / 2));
        measureTime("LinkedList Get", () -> linkedList.get(size / 2));

        System.out.println("--- List: Add(middle) ---");
        measureTime("ArrayList  Insert", () -> arrayList.add(size / 2, 999));
        measureTime("LinkedList Insert", () -> linkedList.add(size / 2, 999));


        Map<Integer, Integer> hashMap = new HashMap<>();
        Map<Integer, Integer> treeMap = new TreeMap<>();
        for(int i=0; i<size; i++) { hashMap.put(i, i); treeMap.put(i, i); }

        System.out.println("--- Map: Put (New key) ---");
        measureTime("HashMap Put", () -> hashMap.put(size + 1, 1));
        measureTime("TreeMap Put", () -> treeMap.put(size + 1, 1));

        System.out.println("--- Map: Get ---");
        measureTime("HashMap Get", () -> hashMap.get(size / 2));
        measureTime("TreeMap Get", () -> treeMap.get(size / 2));
    }

    public static void measureTime(String name, Runnable task) {
        long start = System.nanoTime();
        task.run();
        long end = System.nanoTime();
        System.out.printf("%-18s: %d ns%n", name, (end - start));
    }
}
