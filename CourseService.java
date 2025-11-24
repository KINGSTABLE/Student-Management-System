import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseService implements Searchable<Course> {
    private List<Course> courseCatalog;

    public CourseService() {
        this.courseCatalog = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courseCatalog.add(course);
    }

    public List<Course> getAllCourses() {
        return courseCatalog;
    }

    @Override
    public Optional<Course> search(String query) {
        return courseCatalog.stream()
                .filter(c -> c.getCourseCode().equalsIgnoreCase(query) || c.getCourseName().contains(query))
                .findFirst();
    }
}
