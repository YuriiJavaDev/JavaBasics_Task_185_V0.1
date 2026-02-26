# Chef's Ingredient Manager (JavaBasics_Task_185_V0.1)

## 📖 Description
This project simulates a chef managing a dynamic list of ingredients. It demonstrates essential `ArrayList` operations such as replacing an existing element, removing elements by index, and iterating through the collection to display its contents.

## 📋 Requirements Compliance
- **Task**: Create a dynamic list for fruit names (`String`).
- **Initial State**: Add "Apple", "Banana", and "Orange".
- **Modification**: Replace "Banana" (index 1) with "Pear".
- **Cleanup**: Remove "Apple" (index 0) from the list.
- **Goal**: Output the final list contents using a loop.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
The implementation relies on the `java.util.ArrayList` class.
- `add(value)` is used to populate the list.
- `set(index, newValue)` replaces the element at the specified position.
- `remove(index)` delete element at the specified position.
- An enhanced `for-each` loop is used for clean iteration.

## 📋 Expected result
```text
Updated inventory:
Pear
Orange
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.util.ArrayList;
import java.util.List;

public class Solution {

    public static void main(String[] args) {

        List<String> fruitInventory = new ArrayList<>();

        fruitInventory.add("Apple");
        fruitInventory.add("Banana");
        fruitInventory.add("Orange");

        fruitInventory.set(1, "Pear");

        fruitInventory.remove(0);

        System.out.println("Updated inventory:");
        for (String fruit : fruitInventory) {
            System.out.println(fruit);
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
