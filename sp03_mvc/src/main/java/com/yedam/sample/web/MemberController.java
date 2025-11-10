package com.yedam.sample.web;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import jdk.internal.org.jline.utils.Log;

@Controller
public class MemberController {

	@GetMapping("/member")
	public void memberForm() {}
	
	@PostMapping("/member")
	public String memberRegiter(@Valid Member member,
			                    BindingResult result) {
		if(result.hasErrors()) {
			return "/member";
		}else {
			Log.info(member);		//회원가입처리
			return "redirect:/";
			
		}
		
	}
}
