package board.board.controller;

import board.board.domain.Member;
import board.board.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MemberController {
    private final MemberService memberService;

    @Autowired
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // 회원가입 폼
    @GetMapping("/members/new")
    public String joinForm(Model model) {
        model.addAttribute("member", new Member());
        return "member/joinForm";
    }

    // 회원가입 처리
    @PostMapping("/members/new")
    public String join(@ModelAttribute Member member) {
        memberService.join(member);
        return "redirect:/";
    }

    // 로그인 폼
    @GetMapping("/login")
    public String loginForm() {
        return "member/loginForm";
    }

    // 로그인 처리
    @PostMapping("/login")
    public String login(@RequestParam String loginId,
                        @RequestParam String password,
                        Model model) {
        return memberService.login(loginId, password)
                .map(m -> "redirect:/boards")       // 로그인 성공
                .orElseGet(() -> {
                    model.addAttribute("error", "아이디 또는 비밀번호가 틀렸습니다.");
                    return "member/loginForm";       // 로그인 실패
                });
    }
}
