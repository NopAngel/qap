
# Qap 🚀

**Quick & Performance** - Ultra-fast Java utilities for low-level programming.

## What is Qap?

Qap is a high-performance Java utility library designed for speed-critical applications. Everything in one file, zero dependencies.

## Features

- ⚡ **Blazing fast** - Optimized for performance
- 📦 **Single file** - No dependencies, just copy & use
- 🔧 **Low-level** - Perfect for games, servers, system tools
- 🛠️ **Complete** - Collections, crypto, math, strings, and more

## Quick Start

```java
// Fast collections
Qap.FastList<String> list = new Qap.FastList<>();
list.add("Hello");
list.add("Qap");

// Fast maps  
Qap.FastMap<String, Integer> map = new Qap.FastMap<>();
map.put("score", 100);

// Crypto functions
String hash = Qap.Crypto.md5("data".getBytes());
```

## Build & Run

```bash
# Build everything
make build

# Run examples
make run

# Create JAR
make dist

# Clean build
make clean
```

## Modules

- `Qap.Arrays` - Optimized array operations
- `Qap.FastList` - High-performance ArrayList
- `Qap.FastMap` - Optimized HashMap  
- `Qap.Strings` - Efficient string utilities
- `Qap.Math` - Performance math functions
- `Qap.Crypto` - Hash, encryption, encoding
- `Qap.IO` - Input/output utilities
- `Qap.Time` - Time measurement
- `Qap.Random` - Random generation

## Perfect For

- Game development
- High-performance servers
- System utilities
- Mobile applications
- Learning data structures

## License

GPL-3.0 - Use freely anywhere!



