package com.examly.springapp.controller;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberRepository memberRepository;

    public MemberController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @GetMapping("/page/{page}/{size}")
    public List<Member> getMembersByPage(
            @PathVariable int page,
            @PathVariable int size) {

        if (size < 1) {
            size = 1;
        }

        Pageable pageable = PageRequest.of(page, size);

        Page<Member> memberPage = (Page<Member>) memberRepository.findAll(pageable);

        return memberPage.getContent();
    }
}
