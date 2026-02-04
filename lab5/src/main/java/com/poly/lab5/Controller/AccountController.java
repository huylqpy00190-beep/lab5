package com.poly.lab5.Controller;

import com.poly.lab5.Service.CookieService;
import com.poly.lab5.Service.ParamService;
import com.poly.lab5.Service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AccountController {

    @Autowired
    CookieService cookieService;

    @Autowired
    ParamService paramService;

    @Autowired
    SessionService sessionService;

    @GetMapping("/account/login")
    public String login1(Model model) {
        // Gợi ý thêm: Đọc username từ cookie để tự động điền vào form nếu có
        String user = cookieService.getValue("user");
        model.addAttribute("username", user);
        return "account/login";
    }

    @PostMapping("/account/login")
    public String login2(Model model) {
        // 1. Đọc các tham số từ form thông qua ParamService
        String un = paramService.getString("username", "");
        String pw = paramService.getString("password", "");
        boolean rm = paramService.getBoolean("remember", false);

        // 2. Kiểm tra logic đăng nhập
        if (un.equals("poly") && pw.equals("123")) {
            // Đăng nhập thành công

            // Lưu username vào session
            sessionService.set("username", un);

            // Xử lý ghi nhớ tài khoản (Cookie)
            if (rm) {
                // Ghi nhớ trong 10 ngày (10 ngày * 24 giờ)
                cookieService.add("user", un, 10 * 24);
            } else {
                // Xóa cookie nếu người dùng không chọn remember
                cookieService.remove("user");
            }

            model.addAttribute("message", "Đăng nhập thành công!");
            // Thường sẽ redirect sang trang chủ hoặc danh sách item
            return "redirect:/item/index";
        } else {
            // Đăng nhập thất bại
            model.addAttribute("message", "Sai tài khoản hoặc mật khẩu!");
            return "account/login";
        }
    }
}
