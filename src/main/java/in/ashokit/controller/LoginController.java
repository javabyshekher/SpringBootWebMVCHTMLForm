package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping(value = "/login")
    public String returnLoginPage() {
        return "login";
    }

    @PostMapping(value = "/authenticate")
    public String validate(@RequestParam(value="username")String username, @RequestParam(value = "password") String password, Model model) {
        if (username != null && password != null && username.equals("Admin") && password.equals("Admin@123")) {
            model.addAttribute("username", username);
            return "success";
        }
        else {
            return "failure";
        }
    }
}
