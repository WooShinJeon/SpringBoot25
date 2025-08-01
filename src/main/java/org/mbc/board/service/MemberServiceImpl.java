package org.mbc.board.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mbc.board.domain.Member;
import org.mbc.board.domain.MemberRole;
import org.mbc.board.dto.MemberJoinDTO;
import org.mbc.board.repository.MemberRepository;
import org.mbc.board.security.dto.MemberSecurityDTO;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Log4j2
@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
    // 인터페이스로 만든 추상 메서드를 구현클래스로 제공

    private final ModelMapper modelMapper;              // 엔티티를 dto로 변환

    private final MemberRepository memberRepository;    // 멤버 db처리용

    private final PasswordEncoder passwordEncoder;      // 패스워드 암호화


    @Override
    public void join(MemberJoinDTO memberJoinDTO) throws MemberService.MidExistException{

        String mid = memberJoinDTO.getMid();                // 프론트에서 id가 넘어옴

        boolean exist = memberRepository.existsById(mid);   // 기존에 id가 있었는지

        if (exist){
            throw new MidExistException();
        }

        Member member = modelMapper.map(memberJoinDTO, Member.class);
        member.changePassword(passwordEncoder.encode(memberJoinDTO.getMpw()));
        member.addRole(MemberRole.USER);

        log.info("==========================");
        log.info(member);
        log.info(member.getRoleSet());

        memberRepository.save(member);

    }

    @Override
    public void modify(MemberSecurityDTO memberSecurityDTO) {
        // 기존에 id가 있는지 확인
        String mid = memberSecurityDTO.getMid(); // 프론트에서 id가 넘어옴

        // 진짜 회원가입처리
        Member member = modelMapper.map(memberSecurityDTO, Member.class);
        // 엔티티                              dto
        log.info("MemberServiceImpl.modifyPw 메서드 실행 : ");
        log.info("member 엔티티 :" + member);
        member.changePassword(passwordEncoder.encode(memberSecurityDTO.getMpw()));

        log.info("=============================");
        log.info(member);
        log.info(member.getRoleSet());

        memberRepository.save(member);

    }


}
