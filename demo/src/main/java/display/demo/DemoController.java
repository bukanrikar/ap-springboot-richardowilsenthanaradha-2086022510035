package display.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {

    @GetMapping("/")
    public String studentProfile(Model model) {
        List<String> skills = Arrays.asList("Java", "C++", "Game");

        // Bio with three HTML paragraphs
        String bio = """
            <p>Passionate about software development. The Courier, who cheated death in the cemetery outside Goodsprings, cheated death once again, and the Mojave Wasteland was forever changed.</p>
            <p>The New California Republic celebrated its victory at Hoover Dam, establishing control over the entire Mojave Wasteland. Soon after, the NCR formally annexed New Vegas, Freeside, and many surrounding communities. The Mojave Outpost became a major port of entry, yielding a golden age of commerce and resources for the Republic.</p>
            <p>With the Caesar's Legion driven back across the Colorado, the NCR could finally focus on establishing order and stability throughout the region. Though some within the Mojave bristled under the Republic's taxes and laws, the streets of New Vegas were safer than they had been in generations.</p>
            """;

        Student student = new Student(
                "rikar rikar",
                "Full Stack Development",
                bio,   // now contains three <p> sections
                "rmathana@student.university.edu",
                2,
                skills
        );

        List<Map<String, String>> courses = Arrays.asList(
                Map.of("code", "CS301", "name", "Data Structures", "credits", "2"),
                Map.of("code", "CS310", "name", "Web Development", "credits", "3"),
                Map.of("code", "CS350", "name", "Advanced Programming", "credits", "2"),
                Map.of("code", "MATH220", "name", "Database", "credits", "3")
        );

        model.addAttribute("student", student);
        model.addAttribute("courses", courses);

        return "index";
    }
}