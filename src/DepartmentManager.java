import java.io.Serializable;
import java.util.Iterator;
import java.util.TreeSet;

public class DepartmentManager implements Serializable {

    private static final long serialVersionUID = 1L;

    private final TreeSet<Department> treeSetDepartment;
    private int numOfAllDepartments;

    public DepartmentManager() {
        this.treeSetDepartment = new TreeSet<>();
        this.numOfAllDepartments = 0;
    }

    public boolean addDepartment(Department department) {
        if (department == null) {
            System.out.println("ERROR: Department is null.");
            return false;
        }
        if (treeSetDepartment.add(department)) {
            numOfAllDepartments++;
            return true;
        }
        System.out.println("ERROR: Department with that name already exists.");
        return false;
    }

    public boolean checkForSameNameDepartment(String nameOfDepartment) {
        if (nameOfDepartment == null || nameOfDepartment.isBlank()) {
            System.out.println("ERROR: Department name cannot be empty.");
            return false;
        }
        for (Department department : treeSetDepartment) {
            if (department.getNameOfDepartment().equals(nameOfDepartment)) {
                System.out.println("ERROR. Name of department already taken:");
                return false;
            }
        }
        return true;
    }

    public Department lookForDepartment(String nameOfDepartment) {
        if (nameOfDepartment != null) {
            for (Department department : treeSetDepartment) {
                if (department.getNameOfDepartment().equals(nameOfDepartment)) {
                    return department;
                }
            }
        }
        System.out.println("ERROR. There isn't any department with that name.");
        return null;
    }

    public void addLecturerToDepartment(Lecturer theLecturer, String nameOfDepartment) throws Exception {
        Department department = lookForDepartment(nameOfDepartment);

        if (theLecturer == null || department == null) {
            throw new Exception("ERROR: Lecturer or department not found.");
        }

        if (!department.getPersonalArrayOfLecturersInDepartment().add(theLecturer)) {
            throw new Exception("ERROR: Lecturer is already in this department.");
        }

        theLecturer.setNameOfDepartment(nameOfDepartment);
        department.setNumberOfLecturersInDepartment(department.getPersonalArrayOfLecturersInDepartment().size());

        if (theLecturer instanceof Articleable) {
            department.setSumOfArticles(department.getSumOfArticles() + ((Articleable) theLecturer).getArticleAmount());
        }

        System.out.println("Lecturer added to department successfully.");
    }

    public void allLecturersSalaryInDepartment(String nameOfDepartment) {
        Department department = lookForDepartment(nameOfDepartment);
        if (department == null) {
            return;
        }
        if (department.getPersonalArrayOfLecturersInDepartment().isEmpty()) {
            System.out.println("No lecturers in this department to average.");
            return;
        }
        double sum = 0;
        for (Lecturer lecturer : department.getPersonalArrayOfLecturersInDepartment()) {
            sum += lecturer.getSalary();
        }
        System.out.println("The average salary of all lecturers in this department:");
        System.out.println(sum / department.getPersonalArrayOfLecturersInDepartment().size());
    }

    public String toStringAllDepartments() throws Exception {
        if (treeSetDepartment.isEmpty()) {
            throw new Exception("ERROR: There are no departments to print.");
        }
        StringBuilder str = new StringBuilder("All the information on the current departments in the college:\n");
        Iterator<Department> deptIt = treeSetDepartment.iterator();
        int count = 1;
        while (deptIt.hasNext()) {
            Department curr = deptIt.next();
            str.append("\t").append(count++).append("--> ").append(curr.toString()).append("\n");
        }
        return str.toString();
    }

    public void removeLecturerFromDepartment(Lecturer lecturer, Department department) throws Exception {
        if (department == null || lecturer == null) {
            throw new Exception("ERROR. Lecturer or department not found.");
        }

        if (department.getPersonalArrayOfLecturersInDepartment().remove(lecturer)) {
            department.setNumberOfLecturersInDepartment(department.getPersonalArrayOfLecturersInDepartment().size());
            if (lecturer instanceof Articleable) {
                department.setSumOfArticles(department.getSumOfArticles() - ((Articleable) lecturer).getArticleAmount());
            }
            if (department.getNameOfDepartment().equals(lecturer.getNameOfDepartment())) {
                lecturer.setNameOfDepartment(null);
            }
            System.out.println("Lecturer removed from the department successfully.");
        } else {
            throw new Exception("Lecturer was not a part of the department.");
        }
    }

    // get
    public TreeSet<Department> getTreeSetDepartment() {
        return treeSetDepartment;
    }

    public int getNumOfAllDepartments() {
        return numOfAllDepartments;
    }

    // set
    public void setNumOfAllDepartments(int numOfAllDepartments) {
        this.numOfAllDepartments = numOfAllDepartments;
    }
}