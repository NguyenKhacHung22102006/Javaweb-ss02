package re.com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelcomeController {

    @GetMapping("/welcome")
    public String showWelcome(Model model) {
        model.addAttribute("staffName", "Nguyễn Văn An");
        model.addAttribute("department", "Phòng Kỹ thuật");
        return "welcome";
    }
//    Lỗi 1 khiến request không vào được Spring
//
//    Lỗi 2 khiến Spring không tìm thấy Controller
//
//    Nếu chỉ sửa lỗi 1 → ứng dụng vẫn không chạy được vì thiếu Controller xử lý request
}