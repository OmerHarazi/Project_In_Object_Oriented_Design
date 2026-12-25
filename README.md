# College Management System

A Java Command-Line Interface (CLI) project for managing an academic college. The system supports managing lecturers, committees, and departments, calculating average salaries, comparing entities, and automatically saving/loading data to a binary file.

## Authors

* **Omer Harazi**
* **Liad Moshcovich**

## Features & Menu Options

1. **Lecturer Management:** Add lecturers (First degree, Second degree, Doctor, or Professor), prevent duplicate names and IDs, and display full details for all lecturers (including sorting by name or salary).
2. **Committee Management:** Create committees with degree eligibility requirements and assign a head of committee (Doctor or above), add/remove lecturers, update the head of committee, clone an existing committee under the name `new <Committee name>`, and display all committees (with sorting options).
3. **Department Management:** Add departments, assign lecturers to departments, calculate total articles and department average salaries, and compare departments.
4. **Article Comparison:** Compare the number of articles between two Doctors or Professors (via the `Articleable` interface).
5. **Salary Update & Undo:** Update a lecturer's salary by ID and revert to the previous salary using a dedicated undo history per lecturer.
6. **Automatic Persistence:** Data is automatically loaded on startup from `collageData.bin` and saved upon exiting cleanly (option `0`).

## Project Structure (No `package`)

All 21 source files reside directly inside the `src/` folder (default package):

```text
project_For_Grigori/
├── .vscode/
│   └── settings.json
├── src/
│   ├── Articleable.java
│   ├── Committee.java
│   ├── CommitteeManager.java
│   ├── ComparisonService.java
│   ├── DegreeRequirement.java
│   ├── DegreeRequirementFactory.java
│   ├── Department.java
│   ├── DepartmentManager.java
│   ├── DocLecturer.java
│   ├── DoctorDegreeRequirement.java
│   ├── FirstAndSecondDegreeRequirement.java
│   ├── Lecturer.java
│   ├── LecturerFactory.java
│   ├── LecturerManager.java
│   ├── LoadData.java
│   ├── Main.java
│   ├── ManagerMain.java
│   ├── ProfessorDegreeRequirement.java
│   ├── ProLecturer.java
│   ├── SaveData.java
│   └── TypeOfDegree.java
├── bin/
└── README.md
```

## Architecture & Design Patterns

* **Factory Pattern:**
  * `LecturerFactory` — Creates instances of `Lecturer`, `DocLecturer`, or `ProLecturer` based on the degree and department affiliation.
  * `DegreeRequirementFactory` — Creates the appropriate eligibility requirement object for a committee (`FirstAndSecondDegreeRequirement`, `DoctorDegreeRequirement`, `ProfessorDegreeRequirement`).
* **Memento Pattern:** Stores previous lecturer states (`Lecturer.Memento`) to support undoing salary changes independently for each lecturer in `LecturerManager`.
* **Facade / Separation of Concerns:** `ManagerMain` centralizes access to the manager classes (`LecturerManager`, `CommitteeManager`, `DepartmentManager`) and the comparison service (`ComparisonService`).
* **Generics & Strategy:** `Committee<T extends DegreeRequirement>` enforces flexible degree eligibility rules for committee members.
* **Serialization:** Persists and restores the system state using `SaveData` and `LoadData` (all core model/manager classes implement `Serializable` with `serialVersionUID`).

## System Requirements

* **Java JDK 15 or higher** (required for text block syntax in `Main.java`).
* **VS Code** with the **Extension Pack for Java** (optional; you can also compile and run directly from the terminal).

## Setup & Running

### Running in VS Code

1. Open the project root folder via `File → Open Folder`.
2. Ensure `.vscode/settings.json` contains:
   ```json
   {
     "java.project.sourcePaths": ["src"],
     "java.project.outputPath": "bin"
   }
   ```
3. If an old `out/production` folder exists, remove it to prevent conflicts.
4. Open `src/Main.java` and click **Run / Debug** (ensure it runs in the **TERMINAL** tab rather than OUTPUT so interactive input works properly).

### Compiling & Running from the Terminal

From the project root directory:

```bash
javac -d bin src/*.java
java -cp bin Main
```

## Note on the Save File (`collageData.bin`)

The file `collageData.bin` is created and updated in the project root directory when exiting properly through menu option `0`. If you modify class structures (such as removing a `package` declaration or changing fields), delete any existing `collageData.bin` file before running the application to avoid deserialization errors.

## P.S.

The `ReadMe.md` went through checks and processing with an LLM to ensure there are no grammatical errors and to improve its visual polish.
