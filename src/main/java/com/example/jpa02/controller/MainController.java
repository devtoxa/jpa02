package com.example.jpa02.controller;

import com.example.jpa02.entity.JpaMember;
import com.example.jpa02.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MainController {
    @Autowired
    private final MemberService memberService;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/join")
    public String join() {
        return "join";
    }

    @PostMapping("join")
    public String join(@ModelAttribute JpaMember member) {
        memberService.save(member);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<JpaMember> lists = memberService.findAll();
        long count = memberService.count();
        model.addAttribute("count",count);
        model.addAttribute("members",lists);
        return "list";
    }
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model){
        JpaMember member = memberService.findById(id);
        model.addAttribute("member", member);
        return "detail";
    }
    @DeleteMapping("/detail/{id}")
    @ResponseBody
    public ResponseEntity<Void> delete(@PathVariable Long id){
        memberService.deleteById(id);
        return ResponseEntity.ok().build();
    }
    @PutMapping("/detail")
    @ResponseBody
    public ResponseEntity<Void> update(@RequestBody JpaMember member){
        memberService.updateById(member);
        return ResponseEntity.ok().build();
    }


}
