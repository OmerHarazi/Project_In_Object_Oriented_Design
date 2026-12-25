public class DocLecturer extends Lecturer implements Articleable {

    private static final long serialVersionUID = 1L;
    private final int articleAmount;

    public DocLecturer(String nameOfLecturer, int id, int salary, String nameOfDegree, TypeOfDegree degree, String nameOfDepartment, int articleAmount) {
        super(nameOfLecturer, id, salary, nameOfDegree, degree, nameOfDepartment);
        if (articleAmount < 0) {
            throw new IllegalArgumentException("ERROR: Article amount must be non-negative.");
        }
        this.articleAmount = articleAmount;
    }

    public DocLecturer(String nameOfLecturer, int id, int salary, String nameOfDegree, TypeOfDegree degree, int articleAmount) {
        this(nameOfLecturer, id, salary, nameOfDegree, degree, null, articleAmount);
    }

    @Override
    public int getArticleAmount() {
        return articleAmount;
    }

    @Override
    public String getName() {
        return getNameOfLecturer();
    }

    @Override
    public String toString() {
        return super.toString() + " article amount: " + articleAmount + "\n";
    }
}