package com.example.jpa02.service;

import com.example.jpa02.entity.JpaMember;
import com.example.jpa02.repository.MemberRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    public void save(JpaMember jpaMember) {
        memberRepository.save(jpaMember);
    }

    public List<JpaMember> findAll() {
        return memberRepository.findAll();
    }

    public long count() {
        return memberRepository.count();
    }

    public JpaMember findById(Long id) {
        return memberRepository.findById(id).get();
    }

    public void deleteById(Long id) {
        memberRepository.deleteById(id);
    }

    //수정(더티체킹)
    @Transactional
    public void updateById(JpaMember member) {
//        memberRepository.update(member);
        JpaMember m = memberRepository.findById(member.getId()).get();
        // 영속성 컨테스트에 있는 jpaMember(m)을 찾아 내용을 변경(jpaMember)함
        // flush 필요 --> @Transactional --> jakarta
        m.setAddr(member.getAddr());
        m.setEmail(member.getEmail());
        m.setName(member.getName());
        m.setMemo(member.getMemo());
        m.setName(member.getPassword());
    }
}
