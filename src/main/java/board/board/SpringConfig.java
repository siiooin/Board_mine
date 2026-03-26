package board.board;

import board.board.repository.BoardRepository;
import board.board.repository.JpaBoardRepository;
import board.board.repository.JpaMemberRepository;
import board.board.repository.MemberRepository;
import board.board.service.BoardService;
import board.board.service.MemberService;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfig {
    private final EntityManager em;

    public SpringConfig(EntityManager em){
        this.em = em;
    }

    @Bean
    public BoardRepository boardRepository(){
        return new JpaBoardRepository(em);
    }

    @Bean
    public MemberRepository memberRepository(){
        return new JpaMemberRepository(em);
    }

    @Bean
    public BoardService boardService(){
        return new BoardService(boardRepository());
    }

    @Bean
    public MemberService memberService(){
        return new MemberService(memberRepository());
    }

}
