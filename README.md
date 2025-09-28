# Generics — Basics & Examples


## Overview

This repository contains a focused collection of small Java programs that demonstrate **core Java generics** topics: unbounded wildcards, bounded wildcards (upper and lower), bounded type parameters, usage of `Comparable` and `Comparator`, and examples that work with `Class<T>` parameterization / class-type patterns. The examples are geared to be read and run from the command line for learning and experimentation.

> Tip: these files are intentionally simple so you can step through them, modify types, and immediately see compile-time vs runtime behavior differences.

---

## Prerequisites

* **JDK (Java Development Kit)** installed. Recommended: **Java 8 or newer** (the examples use standard generics features present since Java 5).
* A terminal (Linux/macOS) or PowerShell / Command Prompt (Windows).
* (Optional) An IDE such as IntelliJ IDEA / Eclipse for easier navigation and running.

---

## Repository structure

At the top level you will find example folders. Each folder contains one or more `.java` files illustrating the topic named by the folder.

* `classtype/` — Examples that show using `Class<T>` and type tokens or factory-style utilities that accept `Class<T>` parameters.
* `comparable/` — Examples where classes implement `Comparable<T>` to provide natural ordering and `compareTo` implementations.
* `comparator/` — Examples of `Comparator<T>` implementations (and often lambda-based comparators) for custom or alternate orderings.
* `bounded/` — Examples demonstrating bounded type **parameters** (like `class Box<T extends Number>`).
* `upperbound/` — Examples demonstrating `? extends T` (upper-bounded wildcards) — useful for reading/consuming data safely.
* `lowerbound/` — Examples demonstrating `? super T` (lower-bounded wildcards) — useful for writing/producing data safely.
* `unbounded/` — Examples demonstrating `<?>` (unbounded wildcard) usage and its constraints.

> I scanned your repository structure to produce this README. (See repository root.)

---



## Deep explanations of the examples

Below I summarize the conceptual intent of each folder (so you have an accurate mental model when you read the source):

### `bounded/`

Shows **bounded type parameters** in class and method declarations. This is where you'll see code like `class Box<T extends Number>` or `public static <T extends Comparable<T>> T max(T a, T b)`. Bounded type parameters restrict what types can be substituted for a type variable and let the compiler know what operations are legal.

### `upperbound/` (`? extends T`)

Demonstrates **covariant** reading: `List<? extends Number>` means “a list of some unknown subtype of Number” — you can read `Number` values out of it but you cannot safely add arbitrary Number instances to it. Use `? extends` primarily when you only need to **read** from a generic container.

### `lowerbound/` (`? super T`)

Demonstrates **contravariant** writing: `List<? super Integer>` means the list can accept `Integer` (and its subtypes) safely. Use `? super` primarily when you need to **write** into a generic container.

### `unbounded/` (`<?>`)

Shows the unbounded wildcard which is useful when you accept any `List<?>` and only need type-safe operations that do not depend on the element type beyond `Object`.

### `comparable/`

Shows classes that implement `Comparable<T>` to define a natural ordering (the `compareTo` method). These are typically used with `Collections.sort(List<T>)`.

### `comparator/`

Shows how to provide different sort orders using `Comparator<T>`, as a separate object or lambda. Useful when you need multiple ordering strategies for the same type.

### `classtype/`

Demonstrates patterns using `Class<T>` type tokens — factories or utilities that accept `Class<T>` to create instances reflectively or to pass around type information at runtime.

---

## What I looked for (quick code audit checklist)

When reviewing small generics programs I typically check for:

* No **raw types** (avoid `List` — use `List<T>`).
* No unchecked casts where a properly bounded type parameter would avoid warnings.
* Appropriately chosen **upper** vs **lower** bounds (`extends` vs `super`), documented with a short comment.
* `Comparable` implementations are consistent with `equals` where relevant.
* Use of `@SuppressWarnings("unchecked")` only where absolutely necessary and with a comment explaining why.
* Prefer parameterized constructors or factories instead of reflective `Class.newInstance()` unless necessary.

I included a short checklist in the README so future contributors can run a quick manual audit.

---

## Suggestions & improvements (next steps)

If you want this repo to become a polished learning resource or portfolio item, consider:

1. **Add `package` declarations** (one package per topic) so examples can be run with fully-qualified names and so `javac` works cleanly.
2. **Add a `README` per folder** with a tiny example input/output for easier browsing.
3. **Add a simple build script** (`mvn`/`gradle` or even a `Makefile`) so learners can compile with one command.
4. **Add unit tests** (JUnit) for key behaviors (e.g., sort results, comparator behavior).
5. **Add short comments** at the top of each file describing "what it demonstrates" and potential pitfalls.
6. **Add GitHub Actions** to run `javac` on push so CI automatically checks compile errors.
7. **Add a LICENSE** (MIT or Apache 2.0) if you want others to reuse your examples freely.

---

## Learning outcomes

After working through this repository you should be able to:

* Explain the difference between **bounded type parameters** and **bounded wildcards**.
* Choose `? extends` vs `? super` based on whether you need to read or write.
* Implement `Comparable<T>` and create multiple `Comparator<T>` strategies.
* Understand how generics provide **compile-time safety** without extra runtime overhead.

---

## Contributing

Contributions are welcome. If you add examples, please:

* Add an explanatory header comment in each Java file.
* Keep examples short and focused (one concept per file).
* Prefer explicit `package` statements.

---

## How to compile & run (practical)

Below are robust, general-purpose commands you can use from the repository root. They compile all `.java` files into an `out/` directory and then show how to run a single `main` class.

### 1) Compile everything (Unix / macOS / Git Bash)

```bash
# gather all Java sources, compile into out/
find . -name "*.java" > sources.txt
javac -d out @sources.txt
```

### 2) Compile everything (Windows Command Prompt)

```cmd
dir /s /b *.java > sources.txt
javac -d out @sources.txt
```

### 3) Find `main`-classes (so you know what to run)

Unix / macOS:

```bash
grep -R "public static void main" -n .
```

Windows (PowerShell):

```powershell
Get-ChildItem -Recurse -Filter *.java | Select-String -Pattern "public static void main"
```

This prints filenames and line numbers for classes that declare a `main` method. Use that fully-qualified class name to run the example.

### 4) Run a specific example

Assuming you compiled into `out/` and you discovered a main class `mypkg.ExampleMain` (replace with the real package + class):

```bash
java -cp out mypkg.ExampleMain
```

If the classes are in the default package (no `package` line), run with:

```bash
java -cp out ExampleMain
```

### 5) Quick one-line compile & run (for a single file with `main` — Java 11+)

```bash
java path/to/ExampleMain.java
```

(This is convenient for tiny experiments but the multi-file approach above is more robust for projects.)

---
