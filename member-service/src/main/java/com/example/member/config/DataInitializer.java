package com.example.member.config;

import com.example.member.model.Member;
import com.example.member.repository.MemberRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer {

    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public DataInitializer(MemberRepository memberRepository, BCryptPasswordEncoder passwordEncoder) {
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void init() {
        // 관리자 계정이 없으면 생성
        if (!memberRepository.existsByUserId("admin")) {
            Member admin = new Member();
            admin.setUserId("admin");
            admin.setName("관리자");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setUserType("admin");
            memberRepository.save(admin);
            System.out.println("Admin account created: admin / admin123");
        }

        // 테스트 회원 계정이 없으면 생성
        if (!memberRepository.existsByUserId("qwer123")) {
            Member user = new Member();
            user.setUserId("qwer123");
            user.setName("김철수");
            user.setEmail("qwer123@example.com");
            user.setPassword(passwordEncoder.encode("qwer321"));
            user.setUserType("member");
            memberRepository.save(user);
            System.out.println("Test user created: qwer123 / qwer321");
        }

        // 테스트 점주 계정 없으면 생성
        if (!memberRepository.existsByUserId("qwer123")) {
            Member user = new Member();
            user.setUserId("owner");
            user.setName("점주");
            user.setEmail("zaqsdf1234@gmail.com");
            user.setPassword(passwordEncoder.encode("owner123"));
            user.setUserType("owner");
            memberRepository.save(user);
            System.out.println("Test user created: owner / owner123");
        }
    }
}
