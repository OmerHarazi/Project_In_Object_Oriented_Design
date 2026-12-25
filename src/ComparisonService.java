public class ComparisonService {

    public static void compareArticleables(Articleable first, Articleable second) {
        if (first == null || second == null) {
            System.out.println("ERROR: Cannot compare, one or both lecturers were not found.");
            return;
        }
        if (first.getArticleAmount() > second.getArticleAmount()) {
            System.out.println(first.getName() + " has more articles");
        } else if (first.getArticleAmount() < second.getArticleAmount()) {
            System.out.println(second.getName() + " has more articles");
        } else {
            System.out.println("Both have the same amount of articles");
        }
    }

    public static void compareDepartments(Department first, Department second) {
        if (first == null || second == null) {
            System.out.println("ERROR: Cannot compare, one or both departments were not found.");
            return;
        }
        if (first.getNumberOfLecturersInDepartment() > second.getNumberOfLecturersInDepartment()) {
            System.out.println(first.getNameOfDepartment() + " has more members");
        } else if (first.getNumberOfLecturersInDepartment() < second.getNumberOfLecturersInDepartment()) {
            System.out.println(second.getNameOfDepartment() + " has more members");
        } else {
            System.out.println("Both have the same amount of members");
        }

        if (first.getSumOfArticles() > second.getSumOfArticles()) {
            System.out.println(first.getNameOfDepartment() + " has more articles");
        } else if (first.getSumOfArticles() < second.getSumOfArticles()) {
            System.out.println(second.getNameOfDepartment() + " has more articles");
        } else {
            System.out.println("Both have the same amount of articles");
        }
    }
}