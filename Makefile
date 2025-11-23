# Qap Library Makefile
# Simple build system for Qap projects

# Compiler and flags
JAVAC = javac
JAVA = java
JAVAC_FLAGS = -Xlint:unchecked
JAVA_FLAGS = 

# Directories
SRC_DIR = .
EXAMPLES_DIR = examples
BUILD_DIR = build
DIST_DIR = dist

# Main files
MAIN_CLASS = Qap
EXAMPLES_CLASS = examples.QapExamples

# Targets
.PHONY: all build examples run clean dist test

# Default target
all: build examples

# Build main library
build:
	@echo "🔨 Building Qap library..."
	@mkdir -p $(BUILD_DIR)
	$(JAVAC) $(JAVAC_FLAGS) -d $(BUILD_DIR) $(SRC_DIR)/$(MAIN_CLASS).java
	@echo "✅ Qap built successfully!"

# Build examples
examples: build
	@echo "📚 Building examples..."
	@mkdir -p $(EXAMPLES_DIR)
	$(JAVAC) $(JAVAC_FLAGS) -d $(BUILD_DIR) -cp $(BUILD_DIR) $(EXAMPLES_DIR)/$(EXAMPLES_CLASS).java
	@echo "✅ Examples built successfully!"

# Run examples
run: examples
	@echo "🚀 Running examples..."
	$(JAVA) $(JAVA_FLAGS) -cp $(BUILD_DIR) $(EXAMPLES_CLASS)

# Run performance test
benchmark: examples
	@echo "📊 Running performance benchmark..."
	$(JAVA) $(JAVA_FLAGS) -cp $(BUILD_DIR) $(EXAMPLES_CLASS) performance

# Create JAR distribution
dist: build
	@echo "📦 Creating distribution JAR..."
	@mkdir -p $(DIST_DIR)
	jar cf $(DIST_DIR)/qap-library.jar -C $(BUILD_DIR) .
	@echo "✅ JAR created: $(DIST_DIR)/qap-library.jar"

# Clean build artifacts
clean:
	@echo "🧹 Cleaning build files..."
	rm -rf $(BUILD_DIR) $(DIST_DIR)
	@echo "✅ Clean completed!"

# Quick test (build + run)
test: build run

# Create source distribution
src-dist:
	@echo "📦 Creating source distribution..."
	@mkdir -p $(DIST_DIR)
	tar -czf $(DIST_DIR)/qap-sources.tar.gz *.java examples/ README.md Makefile
	@echo "✅ Source distribution created: $(DIST_DIR)/qap-sources.tar.gz"

# Build for production (optimized)
production: JAVAC_FLAGS = -O
production: clean build dist

# Help target
help:
	@echo "Qap Library Build System"
	@echo ""
	@echo "Available targets:"
	@echo "  all        - Build everything (default)"
	@echo "  build      - Build main library only"
	@echo "  examples   - Build examples"
	@echo "  run        - Build and run examples"
	@echo "  benchmark  - Run performance benchmarks"
	@echo "  dist       - Create JAR distribution"
	@echo "  src-dist   - Create source distribution"
	@echo "  test       - Quick build and test"
	@echo "  production - Build optimized for production"
	@echo "  clean      - Remove all build artifacts"
	@echo "  help       - Show this help message"
	@echo ""
	@echo "Examples:"
	@echo "  make run        # Build and run examples"
	@echo "  make benchmark  # Test performance"
	@echo "  make dist       # Create JAR file"
	@echo "  make clean      # Clean everything"

# Default target
.DEFAULT_GOAL := help
