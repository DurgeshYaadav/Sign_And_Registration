package LogInRegistration.Controller;
import LogInRegistration.Entity.User;
import LogInRegistration.Service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public RedirectView register(@RequestParam String fullName,
                                 @RequestParam String email,
                                 @RequestParam String password,
                                 @RequestParam String address,
                                 @RequestParam int mobile) {
        boolean ok = service.register(fullName, email, password,address,mobile);
        if (ok)
            return new RedirectView("/login.html");
        else
            return new RedirectView("/register.html?error=email_exists");
    }

    @PostMapping("/login")
    public RedirectView login(@RequestParam String email,
                              @RequestParam String password,
                              HttpSession session) {
        User user = service.login(email, password);
        if (user == null) {
            return new RedirectView("/login.html?error=invalid");
        } else {
            session.setAttribute("user", user);
            return new RedirectView("/welcome.html");
        }
    }
}

