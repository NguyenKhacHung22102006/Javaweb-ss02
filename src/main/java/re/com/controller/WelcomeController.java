package re.com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import re.com.model.Order;
import re.com.model.Student;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

@Controller
public class WelcomeController {

    @GetMapping("/welcome")
    public String showWelcome(Model model) {
        model.addAttribute("staffName", "Nguyen Van An");
        model.addAttribute("department", "Phong Ky thuat");
        return "welcome";
    }

    @GetMapping("/report")
    public String showReport(Model model) {
        List<Student> students = Arrays.asList(
                new Student(1, "Nguyen Van A", 8.5),
                new Student(2, "Tran Thi B", 7.0),
                new Student(3, "Le Van C", 4.5)
        );
        model.addAttribute("students", students);
        return "report";
    }

    @GetMapping("/orders")
    public String showOrders(Model model, HttpSession session, ServletContext servletContext) {
        session.setAttribute("loggedUser", "admin");
        session.setAttribute("role", "Manager");

        Integer totalViewCount = (Integer) servletContext.getAttribute("totalViewCount");
        servletContext.setAttribute("totalViewCount", totalViewCount == null ? 1 : totalViewCount + 1);

        List<Order> orders = Arrays.asList(
                new Order(1001, "Laptop Dell", 21500000, createDate(2026, Calendar.APRIL, 1)),
                new Order(1002, "Ban phim co", 1850000, createDate(2026, Calendar.APRIL, 3)),
                new Order(1003, "Chuot khong day", 950000, createDate(2026, Calendar.APRIL, 5))
        );
        model.addAttribute("orders", orders);
        return "orders";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/welcome";
    }

    private java.util.Date createDate(int year, int month, int dayOfMonth) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(year, month, dayOfMonth);
        return calendar.getTime();
    }
}
