package board.board.service;

import board.board.domain.Member;
import board.board.repository.MemberRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Transactional
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Long join(Member member){
        memberRepository.findByLoginId(member.getLoginId())
                .ifPresent(m ->{
                    throw new IllegalStateException("이미 존재하는 아이디입니다.");
                } );
        memberRepository.save(member);
        return member.getId();
    }

    public Optional<Member> login(String loginId, String password){
        return memberRepository.findByLoginId(loginId)
                .filter(m -> m.getPassword().equals(password));
    }

    public Optional<Member> findOne(Long id){
        return memberRepository.findById(id);
    }


}
