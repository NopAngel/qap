package examples;

import Qap;

/**
 * Qap Library - Usage Examples
 * Comprehensive examples demonstrating all Qap modules
 */
public class QapExamples {
    
    public static void main(String[] args) {
        System.out.println("🚀 Qap Library - Complete Examples\n");
        
        arraysExamples();
        fastListExamples();
        fastMapExamples();
        stringsExamples();
        mathExamples();
        ioExamples();
        timeExamples();
        randomExamples();
        cryptoExamples();
        
        System.out.println("\n✅ All examples completed successfully!");
    }
    
    public static void arraysExamples() {
        System.out.println("=== Arrays Examples ===");
        
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        // Copy array
        int[] copied = Qap.Arrays.copy(numbers, 15);
        System.out.println("Original length: " + numbers.length);
        System.out.println("Copied length: " + copied.length);
        
        // Binary search
        int index = Qap.Arrays.binarySearch(numbers, 7);
        System.out.println("Binary search for 7: index " + index);
        
        // Fill array
        int[] filled = new int[5];
        Qap.Arrays.fill(filled, 42);
        System.out.print("Filled array: ");
        for (int num : filled) System.out.print(num + " ");
        System.out.println();
        
        // Reverse array
        int[] toReverse = {1, 2, 3, 4, 5};
        Qap.Arrays.reverse(toReverse);
        System.out.print("Reversed array: ");
        for (int num : toReverse) System.out.print(num + " ");
        System.out.println();
        
        // Byte array comparison
        byte[] bytes1 = {1, 2, 3};
        byte[] bytes2 = {1, 2, 3};
        byte[] bytes3 = {1, 2, 4};
        System.out.println("Byte arrays equal: " + Qap.Arrays.equals(bytes1, bytes2));
        System.out.println("Byte arrays different: " + Qap.Arrays.equals(bytes1, bytes3));
        System.out.println();
    }
    
    public static void fastListExamples() {
        System.out.println("=== FastList Examples ===");
        
        Qap.FastList<String> list = new Qap.FastList<>();
        
        // Add elements
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");
        
        // Access elements
        System.out.println("List size: " + list.size());
        System.out.println("Element at index 1: " + list.get(1));
        System.out.println("Contains 'Banana': " + list.contains("Banana"));
        System.out.println("Contains 'Grape': " + list.contains("Grape"));
        
        // Remove element
        String removed = list.remove(2);
        System.out.println("Removed element: " + removed);
        System.out.println("Size after removal: " + list.size());
        
        // Clear list
        list.clear();
        System.out.println("List empty after clear: " + list.isEmpty());
        System.out.println();
    }
    
    public static void fastMapExamples() {
        System.out.println("=== FastMap Examples ===");
        
        Qap.FastMap<String, Integer> map = new Qap.FastMap<>();
        
        // Put key-value pairs
        map.put("John", 25);
        map.put("Jane", 30);
        map.put("Bob", 35);
        map.put("Alice", 28);
        
        // Get values
        System.out.println("John's age: " + map.get("John"));
        System.out.println("Jane's age: " + map.get("Jane"));
        
        // Check existence
        System.out.println("Contains key 'Bob': " + map.containsKey("Bob"));
        System.out.println("Contains key 'Charlie': " + map.containsKey("Charlie"));
        
        // Update value
        Integer oldAge = map.put("John", 26);
        System.out.println("John's old age: " + oldAge);
        System.out.println("John's new age: " + map.get("John"));
        
        System.out.println("Map size: " + map.size());
        System.out.println();
    }
    
    public static void stringsExamples() {
        System.out.println("=== Strings Examples ===");
        
        // Empty check
        System.out.println("Empty string is empty: " + Qap.Strings.isEmpty(""));
        System.out.println("Null is empty: " + Qap.Strings.isEmpty(null));
        System.out.println("Text is empty: " + Qap.Strings.isEmpty("Hello"));
        
        // Equality check
        System.out.println("Strings equal: " + Qap.Strings.equals("hello", "hello"));
        System.out.println("Strings different: " + Qap.Strings.equals("hello", "world"));
        
        // Join strings
        String joined = Qap.Strings.join(" -> ", "Home", "About", "Contact", "Login");
        System.out.println("Joined path: " + joined);
        
        // Numeric check
        System.out.println("'12345' is numeric: " + Qap.Strings.isNumeric("12345"));
        System.out.println("'12a34' is numeric: " + Qap.Strings.isNumeric("12a34"));
        System.out.println("'00100' is numeric: " + Qap.Strings.isNumeric("00100"));
        System.out.println();
    }
    
    public static void mathExamples() {
        System.out.println("=== Math Examples ===");
        
        // Clamping
        System.out.println("Clamp 150 to 0-100: " + Qap.Math.clamp(150, 0, 100));
        System.out.println("Clamp -50 to 0-100: " + Qap.Math.clamp(-50, 0, 100));
        System.out.println("Clamp 75 to 0-100: " + Qap.Math.clamp(75, 0, 100));
        
        // Min/Max
        System.out.println("Min of 42 and 17: " + Qap.Math.min(42, 17));
        System.out.println("Max of 42 and 17: " + Qap.Math.max(42, 17));
        
        // Power
        System.out.println("2^10 = " + Qap.Math.pow(2, 10));
        System.out.println("3^4 = " + Qap.Math.pow(3, 4));
        System.out.println("5^3 = " + Qap.Math.pow(5, 3));
        
        // Absolute value
        System.out.println("Absolute of -42: " + Qap.Math.abs(-42));
        System.out.println("Absolute of 42: " + Qap.Math.abs(42));
        
        // Even/Odd
        System.out.println("42 is even: " + Qap.Math.isEven(42));
        System.out.println("42 is odd: " + Qap.Math.isOdd(42));
        System.out.println("17 is even: " + Qap.Math.isEven(17));
        System.out.println("17 is odd: " + Qap.Math.isOdd(17));
        System.out.println();
    }
    
    public static void ioExamples() {
        System.out.println("=== IO Examples ===");
        
        byte[] data = {0x48, 0x65, 0x6C, 0x6C, 0x6F, 0x20, 0x57, 0x6F, 0x72, 0x6C, 0x64};
        String hex = Qap.IO.bytesToHex(data);
        System.out.println("Bytes to hex: " + hex);
        
        byte[] empty = {};
        System.out.println("Empty bytes to hex: " + Qap.IO.bytesToHex(empty));
        System.out.println();
    }
    
    public static void timeExamples() {
        System.out.println("=== Time Examples ===");
        
        long startMillis = Qap.Time.currentTimeMillis();
        long startNanos = Qap.Time.nanoTime();
        
        System.out.println("Current time millis: " + startMillis);
        System.out.println("Current nano time: " + startNanos);
        
        // Simulate some work
        for (int i = 0; i < 1000000; i++) {
            // Busy work
        }
        
        long endNanos = Qap.Time.nanoTime();
        System.out.println("Time taken: " + (endNanos - startNanos) + " nanoseconds");
        
        System.out.println("Sleeping for 100ms...");
        Qap.Time.sleep(100);
        System.out.println("Awake!");
        System.out.println();
    }
    
    public static void randomExamples() {
        System.out.println("=== Random Examples ===");
        
        // Random numbers
        System.out.println("Random 0-99: " + Qap.Random.nextInt(100));
        System.out.println("Random 10-20: " + Qap.Random.nextInt(10, 20));
        System.out.println("Random boolean: " + Qap.Random.nextBoolean());
        
        // Array shuffling
        Integer[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.print("Original array: ");
        for (int num : array) System.out.print(num + " ");
        System.out.println();
        
        Qap.Random.shuffle(array);
        System.out.print("Shuffled array: ");
        for (int num : array) System.out.print(num + " ");
        System.out.println();
        System.out.println();
    }
    
    public static void cryptoExamples() {
        System.out.println("=== Crypto Examples ===");
        
        String text = "Hello Qap Crypto!";
        byte[] data = text.getBytes();
        
        // CRC32 checksum
        int crc = Qap.Crypto.crc32(data);
        System.out.println("CRC32 checksum: " + Integer.toHexString(crc));
        
        // MD5 hash
        String md5 = Qap.Crypto.md5(data);
        System.out.println("MD5 hash: " + md5);
        
        // SHA1 hash
        String sha1 = Qap.Crypto.sha1(text);
        System.out.println("SHA1 hash: " + sha1);
        
        // Base64 encoding
        String base64 = Qap.Crypto.base64Encode(data);
        System.out.println("Base64 encoded: " + base64);
        
        // XOR encryption
        String secret = "MySecretMessage123";
        String key = "EncryptionKey";
        String encrypted = Qap.Crypto.xorEncrypt(secret, key);
        System.out.println("Original: " + secret);
        System.out.println("XOR Encrypted: " + encrypted);
        
        // Different data for comparison
        String text2 = "Hello World";
        byte[] data2 = text2.getBytes();
        int crc2 = Qap.Crypto.crc32(data2);
        System.out.println("CRC32 for 'Hello World': " + Integer.toHexString(crc2));
        System.out.println();
    }
    
    public static void performanceExample() {
        System.out.println("=== Performance Comparison ===");
        
        int iterations = 100000;
        
        // FastList vs ArrayList
        long start = Qap.Time.nanoTime();
        Qap.FastList<Integer> fastList = new Qap.FastList<>();
        for (int i = 0; i < iterations; i++) {
            fastList.add(i);
        }
        long fastListTime = Qap.Time.nanoTime() - start;
        
        start = Qap.Time.nanoTime();
        java.util.ArrayList<Integer> arrayList = new java.util.ArrayList<>();
        for (int i = 0; i < iterations; i++) {
            arrayList.add(i);
        }
        long arrayListTime = Qap.Time.nanoTime() - start;
        
        System.out.println("FastList time: " + fastListTime + " ns");
        System.out.println("ArrayList time: " + arrayListTime + " ns");
        System.out.println("Performance ratio: " + (arrayListTime / (double)fastListTime) + "x");
        System.out.println();
    }
}
