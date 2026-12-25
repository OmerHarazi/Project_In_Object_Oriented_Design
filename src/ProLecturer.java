public class ProLecturer extends Lecturer implements Articleable {

    private static final long serialVersionUID = 1L;
    private final int articleAmount;
    private final String nameOfGiver;

    public ProLecturer(String nameOfLecturer, int id, int salary, String nameOfDegree, TypeOfDegree degree, String nameOfDepartment, int articleAmount, String nameOfGiver) {
        super(nameOfLecturer, id, salary, nameOfDegree, degree, nameOfDepartment);
        if (articleAmount < 0) {
            throw new IllegalArgumentException("ERROR: Article amount must be non-negative.");
        }
        this.articleAmount = articleAmount;
        this.nameOfGiver = nameOfGiver;
    }

    public ProLecturer(String nameOfLecturer, int id, int salary, String nameOfDegree, TypeOfDegree degree, int articleAmount, String nameOfGiver) {
        this(nameOfLecturer, id, salary, nameOfDegree, degree, null, articleAmount, nameOfGiver);
    }

    @Override
    public int getArticleAmount() {
        return articleAmount;
    }

    @Override
    public String getName() {
        return getNameOfLecturer();
    }

    public String getNameOfGiver() {
        return nameOfGiver;
    }

    @Override
    public String toString() {
        return super.toString() + " article amount: " + articleAmount
                + ". diploma giver: " + (nameOfGiver != null ? nameOfGiver : "None") + "\n";
    }
}