package edu.du.valid1.controller;

import edu.du.valid1.dto.UserRequest;
import edu.du.valid1.entity.MyUser;
import edu.du.valid1.repository.UserRepository;
import edu.du.valid1.util.PasswordUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor // 의존 주입
public class UserController {

    private final UserRepository userRepository;

    @GetMapping ("/signup")
    public String showSignUpForm(Model model) {
        model.addAttribute("userRequest", new UserRequest());
        return "signup";
    }

    @PostMapping("/signup")
    public String processSignUp(@Valid @ModelAttribute("userRequest") UserRequest userRequest,
                                BindingResult bindingResult, // 바인딩 에러 체크
                                Model model) {
        if (bindingResult.hasErrors()) {
            return "signup"; // valid가 맞지 않으면 view에 바인딩
        }

        // 비밀번호 암호화
        String hashedPassword = PasswordUtil.hashPassword(userRequest.getPassword());
        // Entity로 변환 후 저장
        MyUser user = userRequest.toEntity(hashedPassword);
        userRepository.save(user);


        model.addAttribute("message", "회원 가입이 성공적으로 완료되었습니다.");
        return "signup";
    }
}
