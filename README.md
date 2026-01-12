# Recipe Explorer

A simple Java application that lets users add, view, and persist recipes to a JSON file using the Gson library. When a user adds a recipe the application saves the details in a JSON file (recipes.json). The file stores information such as recipe name, ingredients, preparation time, cooking time, and ratings. This data is loaded again when the application is reopened so recipes are not lost.

## Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [How it Works](#how-it-works)
- [Data Model / Example JSON](#data-model--example-json)
- [Getting Started](#getting-started)
  - [Requirements](#requirements)
  - [Build & Run](#build--run)
- [Project Structure (Typical)](#project-structure-typical)
- [Extending the Project](#extending-the-project)
- [Troubleshooting](#troubleshooting)
- [License](#license)
- [Contact](#contact)

## Project Overview

Recipe Explorer is a small Java-based recipe manager that demonstrates how to persist application data using a simple JSON file and the Gson library. The application provides a way to add new recipes, save them to disk, and load them again on startup so user data is retained between runs.

This repository contains the source code (Java) and the logic to read/write a `recipes.json` file that contains an array of recipe objects.

## Features

- Add new recipes with basic fields (name, ingredients, preparation time, cooking time, rating, instructions).
- Recipes are persisted to a local JSON file using Gson.
- Recipes are automatically loaded when the application starts.
- Simple, easy-to-read JSON format so data can be inspected or edited manually.

## How it Works

- The application keeps recipes in memory (e.g. a List<Recipe>).
- When the user adds or modifies recipes, the application serializes the in-memory list to `recipes.json` using the Gson library.
- On startup the application attempts to read `recipes.json` (if present) and deserialize it back into the in-memory structures so previously saved recipes are available.

Implementation notes:
- Uses Gson's TypeToken to handle deserialization of List<Recipe>.
- Writes the JSON file using a FileWriter (or equivalent) and reads it with FileReader.
- Considerations are made for creating the data file if missing and handling corrupted files gracefully (backup, recreate, or show an error to the user).

## Data Model / Example JSON

A sample recipe object saved to recipes.json may look like this:

```
[
  {
    "name": "Spaghetti Bolognese",
    "ingredients": [
      "200g spaghetti",
      "100g minced beef",
      "1 onion",
      "2 cloves garlic",
      "400g canned tomatoes"
    ],
    "prepTimeMinutes": 15,
    "cookTimeMinutes": 30,
    "rating": 4.5,
    "instructions": "Saute onions and garlic, brown the beef, add tomatoes and simmer. Cook spaghetti and combine."
  },
  {
    "name": "Pancakes",
    "ingredients": ["2 eggs", "150g flour", "300ml milk", "Butter for frying"],
    "prepTimeMinutes": 10,
    "cookTimeMinutes": 10,
    "rating": 4.7,
    "instructions": "Mix ingredients into a batter and fry small pancakes in butter until golden."
  }
]
```

Fields used above are examples. Your project's Recipe class may use slightly different names — adapt accordingly.

## Getting Started

### Requirements

- Java 8 or later (Java 11+ recommended).
- Gson library (com.google.code.gson:gson). If you use Maven or Gradle add the dependency; if you are running manually include the gson jar on the classpath.

Maven example dependency:

```xml
<dependency>
  <groupId>com.google.code.gson</groupId>
  <artifactId>gson</artifactId>
  <version>2.10.1</version>
</dependency>
```

Gradle example:

```groovy
implementation 'com.google.code.gson:gson:2.10.1'
```

### Build & Run

If the project uses a build tool (Maven/Gradle) build it as you normally would:

- Maven:
  - mvn clean package
  - java -jar target/your-app.jar

- Gradle:
  - ./gradlew build
  - java -jar build/libs/your-app.jar

If the project is a simple set of .java files and you want to run manually:

1. Download the gson jar and place it in a `lib/` directory (or reference it globally).
2. Compile:
   - javac -cp "lib/gson-2.10.1.jar" -d out $(find src -name "*.java")
3. Run (replace the main class with your app's entry point):
   - java -cp "out:lib/gson-2.10.1.jar" com.example.Main

Where the application writes the data file
- By default the app writes `recipes.json` in the working directory. You can change this location in the code or pass a configuration/argument if the app supports it.

## Project Structure (Typical)

A typical layout for this project might be:

- src/main/java/... (application source)
  - model/Recipe.java
  - storage/JsonRecipeStore.java (handles read/write using Gson)
  - ui/MainApp.java (CLI or GUI entry point)
- lib/ (third-party jars if not using a build tool)
- data/recipes.json (created at runtime)
- README.md

Adjust paths to match the actual repository layout.

## Extending the Project

Ideas for improvements and features:
- Add GUI (Swing, JavaFX) for recipe browsing and editing.
- Add search and filter functionality (by ingredient, rating, time).
- Export/import formats (CSV, XML) or online sync.
- Add unit tests for serialization/deserialization.
- Add versioning/backup for the JSON file when corrupt.

## Troubleshooting

- Gson not found: ensure the gson dependency is on the runtime classpath.
- Corrupted JSON on startup: the app should detect and backup the corrupted file. If not, delete `recipes.json` and restart to recreate a blank store.
- File permissions: ensure the application has write permission in the working directory or configure a writable data location.

## License

This repository does not include a specific license by default. If you want to add one, consider the MIT license or another license that suits your needs. Example: include an `LICENSE` file with MIT text.

## Contact

For questions, open an issue in the repository or contact the maintainer.

---
Notes
- If you want, I can tailor the README to the exact package names, build tool (Maven/Gradle), and main class used in the repository. Provide the project's entry point or copy of the build file (pom.xml or build.gradle) and I will update the README accordingly.
