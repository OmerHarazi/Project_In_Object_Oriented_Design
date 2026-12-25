public class LecturerFactory {

    public static Lecturer create(String nameOfLecturer, int id, int salary, String nameOfDegree, TypeOfDegree degree,
                                  String nameOfDepartment, int articleAmount, String nameOfGiver) {
        if (degree == null) {
            throw new IllegalArgumentException("ERROR: Degree cannot be null.");
        }

        boolean hasDepartment = (nameOfDepartment != null && !nameOfDepartment.isBlank());

        if (degree == TypeOfDegree.DOCTOR) {
            return hasDepartment
                    ? new DocLecturer(nameOfLecturer, id, salary, nameOfDegree, degree, nameOfDepartment, articleAmount)
                    : new DocLecturer(nameOfLecturer, id, salary, nameOfDegree, degree, articleAmount);
        }

        if (degree == TypeOfDegree.PROFESSOR) {
            return hasDepartment
                    ? new ProLecturer(nameOfLecturer, id, salary, nameOfDegree, degree, nameOfDepartment, articleAmount, nameOfGiver)
                    : new ProLecturer(nameOfLecturer, id, salary, nameOfDegree, degree, articleAmount, nameOfGiver);
        }

        return hasDepartment
                ? new Lecturer(nameOfLecturer, id, salary, nameOfDegree, degree, nameOfDepartment)
                : new Lecturer(nameOfLecturer, id, salary, nameOfDegree, degree);
    }
}