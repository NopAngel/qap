/*
 * Qap.java - November, 23 - 2025
 *
 *  
 * With `Qap.java` you can do everything faster; it's a 
 * library that allows you to create programs that require maximum 
 * speed, avoid the "bloat" of large libraries like Apache Commons, and have
 * total control over the code.
 *
 *  by: NopAngel -  LICENSE: GPL-3.0
 */

public final class Qap {
    private Qap() { throw new AssertionError("No Qap instances!"); }
    
    public static final class Arrays {
        private Arrays() {}
        
        public static byte[] copy(byte[] original, int newLength) {
            byte[] copy = new byte[newLength];
            System.arraycopy(original, 0, copy, 0, Math.min(original.length, newLength));
            return copy;
        }
        
        public static int[] copy(int[] original, int newLength) {
            int[] copy = new int[newLength];
            System.arraycopy(original, 0, copy, 0, Math.min(original.length, newLength));
            return copy;
        }
        
        public static int binarySearch(int[] a, int key) {
            int low = 0;
            int high = a.length - 1;
            
            while (low <= high) {
                int mid = (low + high) >>> 1;
                int midVal = a[mid];
                
                if (midVal < key) low = mid + 1;
                else if (midVal > key) high = mid - 1;
                else return mid;
            }
            return -(low + 1);
        }
        
        public static void fill(int[] array, int value) {
            if (array.length == 0) return;
            array[0] = value;
            
            for (int i = 1; i < array.length; i <<= 1) {
                int copyLength = Math.min(i, array.length - i);
                System.arraycopy(array, 0, array, i, copyLength);
            }
        }
        
        public static boolean equals(byte[] a, byte[] b) {
            if (a == b) return true;
            if (a == null || b == null || a.length != b.length) return false;
            
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) return false;
            }
            return true;
        }
        
        public static void reverse(int[] array) {
            for (int i = 0, j = array.length - 1; i < j; i++, j--) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
    }
    
    public static final class FastList<E> {
        private Object[] elements;
        private int size;
        private int capacity;
        
        public FastList() { this(16); }
        
        public FastList(int initialCapacity) {
            this.capacity = initialCapacity;
            this.elements = new Object[initialCapacity];
            this.size = 0;
        }
        
        public void add(E element) {
            if (size == capacity) grow();
            elements[size++] = element;
        }
        
        @SuppressWarnings("unchecked")
        public E get(int index) {
            return (E) elements[index];
        }
        
        @SuppressWarnings("unchecked")
        public E remove(int index) {
            E oldValue = (E) elements[index];
            elements[index] = elements[--size];
            elements[size] = null;
            return oldValue;
        }
        
        public int size() { return size; }
        public boolean isEmpty() { return size == 0; }
        
        private void grow() {
            capacity = capacity << 1;
            Object[] newElements = new Object[capacity];
            System.arraycopy(elements, 0, newElements, 0, size);
            elements = newElements;
        }
        
        public void clear() {
            for (int i = 0; i < size; i++) elements[i] = null;
            size = 0;
        }
        
        public boolean contains(E element) {
            for (int i = 0; i < size; i++) {
                if (elements[i] == element || (elements[i] != null && elements[i].equals(element))) {
                    return true;
                }
            }
            return false;
        }
    }
    
    public static final class FastMap<K, V> {
        private static final int DEFAULT_CAPACITY = 16;
        private static final float LOAD_FACTOR = 0.75f;
        
        private Entry<K, V>[] table;
        private int size;
        private int threshold;
        
        static class Entry<K, V> {
            final K key;
            V value;
            Entry<K, V> next;
            
            Entry(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }
        
        @SuppressWarnings("unchecked")
        public FastMap() {
            table = new Entry[DEFAULT_CAPACITY];
            threshold = (int) (DEFAULT_CAPACITY * LOAD_FACTOR);
        }
        
        public V put(K key, V value) {
            if (key == null) throw new NullPointerException("Key cannot be null");
            
            int hash = key.hashCode();
            int index = hash & (table.length - 1);
            
            for (Entry<K, V> e = table[index]; e != null; e = e.next) {
                if (e.key.equals(key)) {
                    V oldValue = e.value;
                    e.value = value;
                    return oldValue;
                }
            }
            
            addEntry(key, value, index);
            return null;
        }
        
        @SuppressWarnings("unchecked")
        public V get(K key) {
            int hash = key.hashCode();
            int index = hash & (table.length - 1);
            
            for (Entry<K, V> e = table[index]; e != null; e = e.next) {
                if (e.key.equals(key)) return e.value;
            }
            return null;
        }
        
        public boolean containsKey(K key) {
            return get(key) != null;
        }
        
        public int size() { return size; }
        public boolean isEmpty() { return size == 0; }
        
        private void addEntry(K key, V value, int index) {
            Entry<K, V> e = table[index];
            table[index] = new Entry<>(key, value);
            table[index].next = e;
            
            if (size++ >= threshold) {
                resize();
            }
        }
        
        @SuppressWarnings("unchecked")
        private void resize() {
            int newCapacity = table.length << 1;
            Entry<K, V>[] newTable = new Entry[newCapacity];
            
            for (Entry<K, V> entry : table) {
                while (entry != null) {
                    Entry<K, V> next = entry.next;
                    int newIndex = entry.key.hashCode() & (newCapacity - 1);
                    entry.next = newTable[newIndex];
                    newTable[newIndex] = entry;
                    entry = next;
                }
            }
            
            table = newTable;
            threshold = (int) (newCapacity * LOAD_FACTOR);
        }
    }
    
    public static final class Strings {
        private Strings() {}
        
        public static boolean isEmpty(CharSequence cs) {
            return cs == null || cs.length() == 0;
        }
        
        public static boolean equals(CharSequence cs1, CharSequence cs2) {
            if (cs1 == cs2) return true;
            if (cs1 == null || cs2 == null || cs1.length() != cs2.length()) return false;
            
            for (int i = 0; i < cs1.length(); i++) {
                if (cs1.charAt(i) != cs2.charAt(i)) return false;
            }
            return true;
        }
        
        public static String join(String delimiter, String... elements) {
            if (elements == null || elements.length == 0) return "";
            if (elements.length == 1) return elements[0];
            
            int length = delimiter.length() * (elements.length - 1);
            for (String element : elements) {
                length += element.length();
            }
            
            StringBuilder sb = new StringBuilder(length);
            sb.append(elements[0]);
            
            for (int i = 1; i < elements.length; i++) {
                sb.append(delimiter).append(elements[i]);
            }
            
            return sb.toString();
        }
        
        public static boolean isNumeric(CharSequence cs) {
            if (isEmpty(cs)) return false;
            
            for (int i = 0; i < cs.length(); i++) {
                if (!Character.isDigit(cs.charAt(i))) return false;
            }
            return true;
        }
    }
    
    public static final class Math {
        private Math() {}
        
        public static int clamp(int value, int min, int max) {
            return value < min ? min : value > max ? max : value;
        }
        
        public static long clamp(long value, long min, long max) {
            return value < min ? min : value > max ? max : value;
        }
        
        public static int min(int a, int b) {
            return a < b ? a : b;
        }
        
        public static int max(int a, int b) {
            return a > b ? a : b;
        }
        
        public static int pow(int base, int exponent) {
            int result = 1;
            while (exponent != 0) {
                if ((exponent & 1) == 1) {
                    result *= base;
                }
                base *= base;
                exponent >>>= 1;
            }
            return result;
        }
        
        public static int abs(int value) {
            return value < 0 ? -value : value;
        }
        
        public static boolean isEven(int value) {
            return (value & 1) == 0;
        }
        
        public static boolean isOdd(int value) {
            return (value & 1) == 1;
        }
    }
    
    public static final class IO {
        private IO() {}
        
        private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();
        
        public static String bytesToHex(byte[] bytes) {
            char[] hexChars = new char[bytes.length * 2];
            for (int i = 0; i < bytes.length; i++) {
                int v = bytes[i] & 0xFF;
                hexChars[i * 2] = HEX_ARRAY[v >>> 4];
                hexChars[i * 2 + 1] = HEX_ARRAY[v & 0x0F];
            }
            return new String(hexChars);
        }
    }
    
    public static final class Time {
        private Time() {}
        
        public static long currentTimeMillis() {
            return System.currentTimeMillis();
        }
        
        public static long nanoTime() {
            return System.nanoTime();
        }
        
        public static void sleep(long millis) {
            try {
                Thread.sleep(millis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    public static final class Random {
        private static final java.util.Random RANDOM = new java.util.Random();
        
        public static int nextInt(int bound) {
            return RANDOM.nextInt(bound);
        }
        
        public static int nextInt(int min, int max) {
            return min + RANDOM.nextInt(max - min + 1);
        }
        
        public static boolean nextBoolean() {
            return RANDOM.nextBoolean();
        }
        
        public static void shuffle(Object[] array) {
            for (int i = array.length - 1; i > 0; i--) {
                int j = RANDOM.nextInt(i + 1);
                Object temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
    }
    
    public static final class Crypto {
        private Crypto() {}
        
        private static final int[] CRC32_TABLE = new int[256];
        
        static {
            for (int i = 0; i < 256; i++) {
                int crc = i;
                for (int j = 0; j < 8; j++) {
                    if ((crc & 1) == 1) {
                        crc = (crc >>> 1) ^ 0xEDB88320;
                    } else {
                        crc = crc >>> 1;
                    }
                }
                CRC32_TABLE[i] = crc;
            }
        }
        
        public static int crc32(byte[] data) {
            int crc = 0xFFFFFFFF;
            for (byte b : data) {
                crc = CRC32_TABLE[(crc ^ b) & 0xFF] ^ (crc >>> 8);
            }
            return crc ^ 0xFFFFFFFF;
        }
        
        public static String md5(byte[] input) {
            int[] k = new int[] {
                0xd76aa478, 0xe8c7b756, 0x242070db, 0xc1bdceee,
                0xf57c0faf, 0x4787c62a, 0xa8304613, 0xfd469501
            };
            
            int a0 = 0x67452301;
            int b0 = 0xefcdab89;
            int c0 = 0x98badcfe;
            int d0 = 0x10325476;
            
            byte[] padded = padMD5(input);
            
            for (int i = 0; i < padded.length; i += 64) {
                int[] block = new int[16];
                for (int j = 0; j < 16; j++) {
                    block[j] = 
                        ((padded[i + j * 4] & 0xFF)) |
                        ((padded[i + j * 4 + 1] & 0xFF) << 8) |
                        ((padded[i + j * 4 + 2] & 0xFF) << 16) |
                        ((padded[i + j * 4 + 3] & 0xFF) << 24);
                }
                
                int a = a0;
                int b = b0;
                int c = c0;
                int d = d0;
                
                for (int j = 0; j < 64; j++) {
                    int f, g;
                    if (j < 16) {
                        f = (b & c) | ((~b) & d);
                        g = j;
                    } else if (j < 32) {
                        f = (d & b) | ((~d) & c);
                        g = (5 * j + 1) % 16;
                    } else if (j < 48) {
                        f = b ^ c ^ d;
                        g = (3 * j + 5) % 16;
                    } else {
                        f = c ^ (b | (~d));
                        g = (7 * j) % 16;
                    }
                    
                    int temp = d;
                    d = c;
                    c = b;
                    b = b + Integer.rotateLeft(a + f + k[j % 8] + block[g], 
                        new int[]{7, 12, 17, 22, 7, 12, 17, 22, 
                                 7, 12, 17, 22, 7, 12, 17, 22}[j % 16]);
                    a = temp;
                }
                
                a0 += a;
                b0 += b;
                c0 += c;
                d0 += d;
            }
            
            return toHexString(a0) + toHexString(b0) + toHexString(c0) + toHexString(d0);
        }
        
        private static byte[] padMD5(byte[] input) {
            int originalLength = input.length;
            int paddedLength = (((originalLength + 8) >>> 6) + 1) << 6;
            byte[] padded = new byte[paddedLength];
            System.arraycopy(input, 0, padded, 0, originalLength);
            padded[originalLength] = (byte) 0x80;
            
            long bitLength = originalLength * 8L;
            for (int i = 0; i < 8; i++) {
                padded[paddedLength - 8 + i] = (byte) (bitLength >>> (i * 8));
            }
            
            return padded;
        }
        
        private static String toHexString(int value) {
            char[] hex = new char[8];
            for (int i = 0; i < 8; i++) {
                hex[7 - i] = Character.forDigit((value >>> (i * 4)) & 0xF, 16);
            }
            return new String(hex);
        }
        
        public static String sha1(String input) {
            byte[] bytes = input.getBytes();
            int[] h = {0x67452301, 0xEFCDAB89, 0x98BADCFE, 0x10325476, 0xC3D2E1F0};
            
            byte[] padded = padSHA1(bytes);
            
            for (int i = 0; i < padded.length; i += 64) {
                int[] w = new int[80];
                for (int j = 0; j < 16; j++) {
                    w[j] = 
                        ((padded[i + j * 4] & 0xFF) << 24) |
                        ((padded[i + j * 4 + 1] & 0xFF) << 16) |
                        ((padded[i + j * 4 + 2] & 0xFF) << 8) |
                        (padded[i + j * 4 + 3] & 0xFF);
                }
                
                for (int j = 16; j < 80; j++) {
                    w[j] = Integer.rotateLeft(w[j - 3] ^ w[j - 8] ^ w[j - 14] ^ w[j - 16], 1);
                }
                
                int a = h[0];
                int b = h[1];
                int c = h[2];
                int d = h[3];
                int e = h[4];
                
                for (int j = 0; j < 80; j++) {
                    int f, k;
                    if (j < 20) {
                        f = (b & c) | ((~b) & d);
                        k = 0x5A827999;
                    } else if (j < 40) {
                        f = b ^ c ^ d;
                        k = 0x6ED9EBA1;
                    } else if (j < 60) {
                        f = (b & c) | (b & d) | (c & d);
                        k = 0x8F1BBCDC;
                    } else {
                        f = b ^ c ^ d;
                        k = 0xCA62C1D6;
                    }
                    
                    int temp = Integer.rotateLeft(a, 5) + f + e + k + w[j];
                    e = d;
                    d = c;
                    c = Integer.rotateLeft(b, 30);
                    b = a;
                    a = temp;
                }
                
                h[0] += a;
                h[1] += b;
                h[2] += c;
                h[3] += d;
                h[4] += e;
            }
            
            StringBuilder result = new StringBuilder();
            for (int value : h) {
                result.append(String.format("%08x", value));
            }
            return result.toString();
        }
        
        private static byte[] padSHA1(byte[] input) {
            int originalLength = input.length;
            int paddedLength = (((originalLength + 8) >>> 6) + 1) << 6;
            byte[] padded = new byte[paddedLength];
            System.arraycopy(input, 0, padded, 0, originalLength);
            padded[originalLength] = (byte) 0x80;
            
            long bitLength = originalLength * 8L;
            for (int i = 0; i < 8; i++) {
                padded[paddedLength - 8 + i] = (byte) (bitLength >>> (56 - i * 8));
            }
            
            return padded;
        }
        
        public static String base64Encode(byte[] data) {
            final char[] map = {
                'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P',
                'Q','R','S','T','U','V','W','X','Y','Z','a','b','c','d','e','f',
                'g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v',
                'w','x','y','z','0','1','2','3','4','5','6','7','8','9','+','/'
            };
            
            StringBuilder result = new StringBuilder();
            int padding = data.length % 3;
            byte[] padded = Qap.Arrays.copy(data, data.length + (padding == 0 ? 0 : 3 - padding));
            
            for (int i = 0; i < padded.length; i += 3) {
                int triple = ((padded[i] & 0xFF) << 16) | 
                            ((padded[i + 1] & 0xFF) << 8) | 
                            (padded[i + 2] & 0xFF);
                
                result.append(map[(triple >> 18) & 0x3F]);
                result.append(map[(triple >> 12) & 0x3F]);
                result.append(map[(triple >> 6) & 0x3F]);
                result.append(map[triple & 0x3F]);
            }
            
            if (padding > 0) {
                result.setLength(result.length() - (3 - padding));
                while (padding++ < 3) result.append('=');
            }
            
            return result.toString();
        }
        
        public static String xorEncrypt(String data, String key) {
            byte[] dataBytes = data.getBytes();
            byte[] keyBytes = key.getBytes();
            byte[] result = new byte[dataBytes.length];
            
            for (int i = 0; i < dataBytes.length; i++) {
                result[i] = (byte) (dataBytes[i] ^ keyBytes[i % keyBytes.length]);
            }
            
            return Qap.IO.bytesToHex(result);
        }
    }
}


