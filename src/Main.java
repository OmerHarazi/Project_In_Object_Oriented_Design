import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ManagerMain manager;
        boolean flag = true;

        File file = new File("collageData.bin");
        if (file.exists()) {
            manager = LoadData.loadManager("collageData.bin");
            if (manager == null) {
                System.out.println("Failed to load data. Starting new.");
                manager = new ManagerMain();
            }
        } else {
            manager = new ManagerMain();
        }

        System.out.println("Enter name of college:");
        String nameOfCollege = s.nextLine();
        System.out.println("Welcome to " + nameOfCollege + ", please enjoy the menu!");
        print_menu();

        while (flag) {
            int op = readInt(s, "Enter digit of choice:");
            try {
                switch (op) {
                    case 0: // exit
                        flag = false;
                        break;

                    case 1: // add lecturer to college
                        inputs(manager, s);
                        break;

                    case 2: // add committee to college
                        System.out.println("Enter the name of the committee you want to add to the college:");
                        String nameOfCommittee = s.nextLine().trim();
                        if (!manager.checkForSameNameCommittee(nameOfCommittee)) {
                            break;
                        }

                        System.out.println("Enter the name of the head of the committee that you want to appoint:");
                        String nameOfHeadOfCommittee = s.nextLine().trim();
                        Lecturer head = manager.lookForLecturer(nameOfHeadOfCommittee);
                        if (!manager.checkHeadOfCommitteeRank(head)) {
                            break;
                        }

                        TypeOfDegree degree = readDegree(s,
                                "Enter the type of degree you want for the committee: (1. FIRST 2. SECOND 3. DOCTOR 4. PROFESSOR)");
                        DegreeRequirement requirement = DegreeRequirementFactory.create(degree);
                        Committee<DegreeRequirement> committee = new Committee<>(nameOfCommittee, head, requirement);
                        if (manager.addCommittee(committee)) {
                            System.out.println("Committee has been added.");
                        }
                        break;

                    case 3: // add lecturer to committee
                        System.out.println("Enter the name of the lecturer you want to add to a committee:");
                        String lecToAdd = s.nextLine().trim();
                        System.out.println("Enter the name of the committee you want to add the lecturer to:");
                        String commToAdd = s.nextLine().trim();
                        manager.addLecturerToCommittee(lecToAdd, commToAdd);
                        break;

                    case 4: // update head of committee
                        System.out.println("Enter the name of committee that you want to change the head of:");
                        String commToUpdate = s.nextLine().trim();
                        Committee<?> targetCommittee = manager.lookForCommittee(commToUpdate);
                        if (targetCommittee == null) {
                            break;
                        }
                        System.out.println("Enter the name of the new head of the committee:");
                        Lecturer newHead = manager.lookForLecturer(s.nextLine().trim());
                        if (newHead == null) {
                            break;
                        }
                        targetCommittee.setHeadOfCommittee(newHead);
                        System.out.println("Head of committee updated successfully.");
                        break;

                    case 5: // remove lecturer from committee
                        System.out.println("Enter the name of the lecturer you want to remove:");
                        Lecturer lecToRemove = manager.lookForLecturer(s.nextLine().trim());
                        System.out.println("Enter the name of the committee you want to remove the lecturer from:");
                        Committee<?> commToRemove = manager.lookForCommittee(s.nextLine().trim());
                        manager.removeLecturerFromCommittee(lecToRemove, commToRemove);
                        break;

                    case 6: // add department to college
                        String nameOfDepartment;
                        do {
                            System.out.println("Enter the name of department you want to add to college:");
                            nameOfDepartment = s.nextLine().trim();
                        } while (!manager.checkForSameNameDepartment(nameOfDepartment));

                        int numberOfStudents = readNonNegativeInt(s, "Enter the number of students in the department:");
                        Department department = new Department(nameOfDepartment, numberOfStudents);
                        if (manager.addDepartment(department)) {
                            System.out.println("Department has been added to college.");
                        }
                        break;

                    case 7: // show average salary of all lecturers in college
                        manager.allLecturersSalaryInCollege();
                        break;

                    case 8: // show average salary of all lecturers from a specific department
                        System.out.println("Enter the name of department that you want to see the average salary of:");
                        String deptForAvg = s.nextLine().trim();
                        manager.allLecturersSalaryInDepartment(deptForAvg);
                        break;

                    case 9: // full info on all lecturers
                        int lecSort = readInt(s, "Choose sort order: 1 - alphabetically by name, 2 - by salary, else - default:");
                        System.out.println("All the information on the lecturers:\n" + manager.toStringAllLecturers(lecSort));
                        break;

                    case 10: // full info on all committees
                        int comSort = readInt(s, "Choose sort order: 1 - alphabetically by name of committee, 2 - alphabetically by name of head of committee, else - default:");
                        System.out.println("All the information on the committees:\n" + manager.toStringAllCommittees(comSort));
                        break;

                    case 11: // compare article amounts
                        System.out.println("Enter the names of the two doctors/professors you want to compare in terms of article amount:");
                        Articleable firstArt = manager.lookForArticleable(s.nextLine().trim());
                        Articleable secondArt = manager.lookForArticleable(s.nextLine().trim());
                        manager.equalsArticleable(firstArt, secondArt);
                        break;

                    case 12: // compare departments
                        System.out.println("Enter the names of the two departments you want to compare in terms of total article amount and member amount:");
                        Department firstDept = manager.lookForDepartment(s.nextLine().trim());
                        Department secondDept = manager.lookForDepartment(s.nextLine().trim());
                        manager.equalsDepartment(firstDept, secondDept);
                        break;

                    case 13: // clone committee
                        System.out.println("Enter the name of the committee you want to clone:");
                        String origName = s.nextLine().trim();
                        Committee<?> original = manager.lookForCommittee(origName);
                        if (original == null) {
                            break;
                        }
                        String newName = "new " + origName;
                        if (!manager.checkForSameNameCommittee(newName)) {
                            break;
                        }
                        Committee<?> cloned = original.clone();
                        cloned.setNameOfCommittee(newName);
                        if (manager.addCommittee(cloned)) {
                            for (Lecturer lec : cloned.getSetLecturer()) {
                                if (lec.getTreeSetCommittee().add(cloned)) {
                                    lec.setNumOfPersonalCommittees(lec.getTreeSetCommittee().size());
                                }
                            }
                            System.out.println("The new committee has been cloned and added to college.");
                        }
                        break;

                    case 14: // update salary
                        int id = readNonNegativeInt(s, "Enter the id of the lecturer you want to update the salary of:");
                        int salary = readNonNegativeInt(s, "Enter the new salary:");
                        manager.updateSalary(id, salary);
                        break;

                    case 15: // undo lecturer salary
                        int undoId = readNonNegativeInt(s, "Enter the id of the lecturer you want to undo the salary of:");
                        Lecturer targetLec = manager.lookForById(undoId);
                        if (targetLec != null && manager.undoLecturerSalary(targetLec)) {
                            System.out.println("The salary has been undone and is now: " + targetLec.getSalary());
                        }
                        break;

                    default:
                        System.out.println("Your input is incorrect. Please try again.");
                        break;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        SaveData.saveManager(manager, "collageData.bin");
        s.close();
    }

    public static void inputs(ManagerMain manager, Scanner s) {
        String nameOfLecturer;
        do {
            System.out.println("Enter the name of the lecturer:");
            nameOfLecturer = s.nextLine().trim();
        } while (!manager.checkForSameNameLecturer(nameOfLecturer));

        int id;
        do {
            id = readNonNegativeInt(s, "Enter the id of the lecturer:");
        } while (!manager.checkForSameIdLecturer(id));

        int salary = readNonNegativeInt(s, "Enter the salary of the lecturer:");

        System.out.println("Enter the name of degree of the lecturer:");
        String nameOfDegree = s.nextLine().trim();

        TypeOfDegree degree = readDegree(s,
                "Enter the rank/type of degree of the lecturer: (1. FIRST 2. SECOND 3. DOCTOR 4. PROFESSOR)");

        boolean inDepartment = readBoolean(s, "Is the lecturer in a department? (true/false)");
        String nameOfDepartment = null;
        if (inDepartment) {
            System.out.println("Enter department name:");
            String requestedDept = s.nextLine().trim();
            if (manager.lookForDepartment(requestedDept) != null) {
                nameOfDepartment = requestedDept;
            } else {
                System.out.println("Will not add the lecturer to a department, but will still create the lecturer.");
            }
        }

        int articleAmount = 0;
        String nameOfGiver = null;
        if (degree == TypeOfDegree.DOCTOR) {
            articleAmount = readNonNegativeInt(s, "Enter the amount of articles the Doctor has:");
        } else if (degree == TypeOfDegree.PROFESSOR) {
            articleAmount = readNonNegativeInt(s, "Enter the amount of articles the Professor has:");
            System.out.println("Enter the name of the giver who gave the Professor his diploma:");
            nameOfGiver = s.nextLine().trim();
        }

        Lecturer lecturer = LecturerFactory.create(nameOfLecturer, id, salary, nameOfDegree, degree,
                nameOfDepartment, articleAmount, nameOfGiver);

        if (manager.addLecturer(lecturer)) {
            if (nameOfDepartment != null) {
                try {
                    manager.addLecturerToDepartment(lecturer, nameOfDepartment);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            System.out.println("Lecturer added to the college.");
        }
    }

    private static int readInt(Scanner s, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = s.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter a valid integer.");
            }
        }
    }

    private static int readNonNegativeInt(Scanner s, String prompt) {
        while (true) {
            int val = readInt(s, prompt);
            if (val >= 0) {
                return val;
            }
            System.out.println("ERROR: Please enter a non-negative integer.");
        }
    }

    private static boolean readBoolean(Scanner s, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = s.nextLine().trim().toLowerCase();
            if (line.equals("true")) {
                return true;
            }
            if (line.equals("false")) {
                return false;
            }
            System.out.println("ERROR: Please enter 'true' or 'false'.");
        }
    }

    private static TypeOfDegree readDegree(Scanner s, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = s.nextLine().trim().toUpperCase();
            switch (line) {
                case "1":
                case "FIRST":
                    return TypeOfDegree.FIRST;
                case "2":
                case "SECOND":
                    return TypeOfDegree.SECOND;
                case "3":
                case "DOCTOR":
                    return TypeOfDegree.DOCTOR;
                case "4":
                case "PROFESSOR":
                    return TypeOfDegree.PROFESSOR;
                default:
                    System.out.println("ERROR: You did not enter a correct Rank.");
            }
        }
    }

    public static void print_menu() {
        System.out.print("""
                Hello! Welcome to the College management system! Please choose one of the following to continue:
                0 - Exit the system.
                1 - Add a new lecturer.
                2 - Add a new committee.
                3 - Assign a lecturer to a committee.
                4 - Update Head of Committee.
                5 - Remove Lecturer from a committee.
                6 - Add department to college.
                7 - Show average salary of all lecturers in college.
                8 - Show average salary of all lecturers from a specific department.
                9 - Show info on all lecturers in college.
                10 - Show info on all committees.
                11 - Compare the amount of articles between two lecturers (Both must be either a doctor or a professor).
                12 - Compare between two departments (member amount and total article amount).
                13 - Create a copy of a committee under the name of "new (Committee name)".
                14 - Update salary of a lecturer.
                15 - Undo lecturer salary.
                """);
    }
}