package org.mbc.board.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mbc.board.dto.MemberJoinDTO;
import org.mbc.board.security.dto.MemberSecurityDTO;
import org.mbc.board.service.MemberService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/member")
@Log4j2
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/login")
    public void loginGet(String error, String logout){
        // http://localhost/member/login?error=???
        // http://localhost/member/login?logout=???
        log.info("MemberController.loginGet 메서드 실행...");
        log.info("logout: " + logout); // 데이터베이스에서 활용
        log.info("error: " + error); // 데이터베이스에서 활용

        if (logout != null) {
            log.info("logout 처리됨!! : " + logout);
        }
    } // 로그인 메서드 종료

    @GetMapping("/join") // http://localhost:8000/member/join
    public void joinGet(){
        // void -> templates/member/join.html
        log.info("MemberController.joinGet...");
    }

    @PostMapping("/join") // http://localhost:8000/member/join post 메서드로 처리
    public String joinPost(MemberJoinDTO memberJoinDTO, RedirectAttributes redirectAttributes) {

        log.info("MemberController.joinPost...");
        log.info(memberJoinDTO);

        try{
            memberService.join(memberJoinDTO);  // 회원가입  처리됨
        }catch (MemberService.MidExistException e) {

            redirectAttributes.addFlashAttribute("error", "mid");
            // 회원가입시 id 중복되는 예외 처리
            return "redirect:/member/join";
        }
        redirectAttributes.addFlashAttribute("result", "success");
        
        return "redirect:/member/login"; // 회원가입 후 로그인

        // html 에서 넘어오는 데이터 처리용

        // return "redirect:/member/login"
//        return "redirect:/board/list"; // 회원가입후에 리스트 페이지로 이동

    }


    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify")
    public void modifyGet(Authentication authentication){
        MemberSecurityDTO memberSecurityDTO = (MemberSecurityDTO) authentication.getPrincipal();
        log.info("MemberController.modifyGet...");
    }

    @PostMapping("/modify")
    public String modifyPost(Authentication authentication, RedirectAttributes redirectAttributes) {

        MemberSecurityDTO memberSecurityDTO = (MemberSecurityDTO) authentication.getPrincipal();

        log.info("MemberController.modifyPost...");
        log.info(memberSecurityDTO);
        memberService.modify(memberSecurityDTO);

        redirectAttributes.addFlashAttribute("result", "success");
        return "redirect:/board/list";
    }

}
