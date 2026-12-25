import java.io.Serializable;
import java.util.TreeSet;

public class ManagerMain implements Serializable {

    private static final long serialVersionUID = 1L;

    private final LecturerManager lecturerManager;
    private final CommitteeManager committeeManager;
    private final DepartmentManager departmentManager;

    public ManagerMain() {
        this.lecturerManager = new LecturerManager();
        this.committeeManager = new CommitteeManager();
        this.departmentManager = new DepartmentManager();
    }

    // lecturer-related (LecturerManager)
    public boolean addLecturer(Lecturer lecturer) {
        return lecturerManager.addLecturer(lecturer);
    }

    public boolean checkForSameNameLecturer(String nameOfLecturer) {
        return lecturerManager.checkForSameNameLecturer(nameOfLecturer);
    }

    public boolean checkForSameIdLecturer(int id) {
        return lecturerManager.checkForSameIdLecturer(id);
    }

    public Lecturer lookForLecturer(String nameOfLecturer) {
        return lecturerManager.lookForLecturer(nameOfLecturer);
    }

    public Lecturer lookForById(int id) {
        return lecturerManager.findById(id);
    }

    public void updateSalary(int id, int salary) {
        lecturerManager.updateSalaryOfLecturer(id, salary);
    }

    public boolean undoLecturerSalary(Lecturer lecturer) {
        return lecturerManager.undoSalary(lecturer);
    }

    public Articleable lookForArticleable(String nameOfLecturer) {
        return lecturerManager.lookForArticleable(nameOfLecturer);
    }

    public void allLecturersSalaryInCollege() {
        lecturerManager.allLecturersSalaryInCollege();
    }

    public String toStringAllLecturers(int sortType) throws Exception {
        return lecturerManager.toStringAllLecturers(sortType);
    }

    // committee-related (CommitteeManager)
    public boolean addCommittee(Committee<?> committee) {
        return committeeManager.addCommittee(committee);
    }

    public boolean checkForSameNameCommittee(String nameOfCommittee) {
        return committeeManager.checkForSameNameCommittee(nameOfCommittee);
    }

    public boolean checkHeadOfCommitteeRank(Lecturer headOfCommittee) {
        return committeeManager.checkHeadOfCommitteeRank(headOfCommittee);
    }

    public Committee<?> lookForCommittee(String nameOfCommittee) {
        return committeeManager.lookForCommittee(nameOfCommittee);
    }

    public void addLecturerToCommittee(String nameOfLecturer, String nameOfCommittee) throws Exception {
        Lecturer theLecturer = lecturerManager.lookForLecturer(nameOfLecturer);
        Committee<?> committee = committeeManager.lookForCommittee(nameOfCommittee);
        committeeManager.addLecturerToCommittee(theLecturer, committee);
    }

    public void removeLecturerFromCommittee(Lecturer lecturer, Committee<?> committee) throws Exception {
        committeeManager.removeLecturerFromCommittee(lecturer, committee);
    }

    public String toStringAllCommittees(int sortType) throws Exception {
        return committeeManager.toStringAllCommittees(sortType);
    }

    // department-related (DepartmentManager)
    public boolean addDepartment(Department department) {
        return departmentManager.addDepartment(department);
    }

    public boolean checkForSameNameDepartment(String nameOfDepartment) {
        return departmentManager.checkForSameNameDepartment(nameOfDepartment);
    }

    public Department lookForDepartment(String nameOfDepartment) {
        return departmentManager.lookForDepartment(nameOfDepartment);
    }

    public void addLecturerToDepartment(Lecturer theLecturer, String nameOfDepartment) throws Exception {
        departmentManager.addLecturerToDepartment(theLecturer, nameOfDepartment);
    }

    public void allLecturersSalaryInDepartment(String nameOfDepartment) {
        departmentManager.allLecturersSalaryInDepartment(nameOfDepartment);
    }

    public String toStringAllDepartments() throws Exception {
        return departmentManager.toStringAllDepartments();
    }

    // comparisons (ComparisonService)
    public void equalsArticleable(Articleable first, Articleable second) {
        ComparisonService.compareArticleables(first, second);
    }

    public void equalsDepartment(Department first, Department second) {
        ComparisonService.compareDepartments(first, second);
    }

    // get
    public TreeSet<Committee<?>> getTreeSetCommittee() {
        return committeeManager.getTreeSetCommittee();
    }

    public TreeSet<Department> getTreeSetDepartment() {
        return departmentManager.getTreeSetDepartment();
    }

    public TreeSet<Lecturer> getTreeSetLecturer() {
        return lecturerManager.getTreeSetLecturer();
    }

    public int getNumOfAllLecturers() {
        return lecturerManager.getNumOfAllLecturers();
    }

    public int getNumOfAllCommittees() {
        return committeeManager.getNumOfAllCommittees();
    }

    public int getNumOfAllDepartments() {
        return departmentManager.getNumOfAllDepartments();
    }

    // set
    public void setNumOfAllLecturers(int numOfAllLecturers) {
        lecturerManager.setNumOfAllLecturers(numOfAllLecturers);
    }

    public void setNumOfAllCommittees(int numOfAllCommittees) {
        committeeManager.setNumOfAllCommittees(numOfAllCommittees);
    }

    public void setNumOfAllDepartments(int numOfAllDepartments) {
        departmentManager.setNumOfAllDepartments(numOfAllDepartments);
    }
}