# Qap Library Documentation

## Overview
Qap (Quick & Performance) is a high-performance Java utility library designed for low-level programming. It provides optimized alternatives to standard Java utilities with zero external dependencies.

## Modules

### 1. Arrays
Optimized array operations with minimal overhead.

```java
// Copy arrays with specified length
int[] copy = Qap.Arrays.copy(originalArray, newLength);

// Fast binary search
int index = Qap.Arrays.binarySearch(sortedArray, key);

// Efficient array filling
Qap.Arrays.fill(array, value);

// Reverse array in-place
Qap.Arrays.reverse(array);

// Byte array comparison
boolean equal = Qap.Arrays.equals(byteArray1, byteArray2);
```

### 2. FastList
High-performance ArrayList replacement.

```java
Qap.FastList<String> list = new Qap.FastList<>();
list.add("item");
String item = list.get(0);
list.remove(0);
boolean exists = list.contains("item");
list.clear();
```

### 3. FastMap
Optimized HashMap implementation.

```java
Qap.FastMap<String, Integer> map = new Qap.FastMap<>();
map.put("key", 123);
Integer value = map.get("key");
boolean hasKey = map.containsKey("key");
```

### 4. Strings
Efficient string utilities.

```java
boolean empty = Qap.Strings.isEmpty(text);
boolean equal = Qap.Strings.equals(str1, str2);
String joined = Qap.Strings.join(", ", "a", "b", "c");
boolean numeric = Qap.Strings.isNumeric("12345");
```

### 5. Math
Performance-focused math operations.

```java
int clamped = Qap.Math.clamp(value, 0, 100);
int min = Qap.Math.min(a, b);
int max = Qap.Math.max(a, b);
int power = Qap.Math.pow(2, 8);
int absolute = Qap.Math.abs(-5);
boolean even = Qap.Math.isEven(42);
boolean odd = Qap.Math.isOdd(17);
```

### 6. IO
Input/Output utilities.

```java
String hex = Qap.IO.bytesToHex(byteArray);
```

### 7. Time
Time measurement and control.

```java
long millis = Qap.Time.currentTimeMillis();
long nanos = Qap.Time.nanoTime();
Qap.Time.sleep(1000); // Sleep for 1 second
```

### 8. Random
Random number generation.

```java
int random = Qap.Random.nextInt(100);
int ranged = Qap.Random.nextInt(10, 20);
boolean randomBool = Qap.Random.nextBoolean();
Qap.Random.shuffle(objectArray);
```

### 9. Crypto
Cryptographic functions and encoding.

```java
// Hash functions
int crc = Qap.Crypto.crc32(dataBytes);
String md5 = Qap.Crypto.md5(dataBytes);
String sha1 = Qap.Crypto.sha1(text);

// Encoding
String base64 = Qap.Crypto.base64Encode(dataBytes);

// Encryption
String encrypted = Qap.Crypto.xorEncrypt("secret", "key");
```

## Performance Features

- **Zero Dependencies**: All code in single file
- **Minimal Overhead**: Reduced bounds checking
- **Memory Efficient**: Controlled growth strategies
- **Direct Operations**: Avoid unnecessary object creation
- **Thread-Unsafe**: Maximum single-thread performance

## Usage Example

```java
public class Example {
    public static void main(String[] args) {
        // Fast collections
        Qap.FastList<String> list = new Qap.FastList<>();
        list.add("Hello");
        list.add("Qap");
        
        // Cryptographic operations
        String hash = Qap.Crypto.md5("data".getBytes());
        
        // Math utilities
        int result = Qap.Math.pow(2, 10);
    }
}
```

## Compilation

```bash
javac Qap.java
java QapExamples
```

## Design Principles

1. **Performance First**: Optimized for speed over convenience
2. **Minimal Memory**: Efficient memory usage patterns
3. **Simple API**: Intuitive method names and signatures
4. **Self-Contained**: No external dependencies
5. **Low-Level Focus**: Designed for system-level programming

By: *NopAngel*           License: *GPL-3.0*

Qap provides essential utilities for performance-critical Java applications while maintaining simplicity and independence from external libraries.
