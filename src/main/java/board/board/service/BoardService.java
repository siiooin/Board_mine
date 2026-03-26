package board.board.service;

import board.board.domain.Board;
import board.board.repository.BoardRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Transactional
public class BoardService {
    private final BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public Board write(Board board){
        return boardRepository.save(board);
    }

    public List<Board> findAll(){
        return boardRepository.findAll();
    }

    public Optional<Board> findOne(Long id){
        return boardRepository.findById(id);
    }

    public Board update(Long id, Board updateBoard){
        return boardRepository.update(id, updateBoard);
    }

    public void delete(Long id){
        boardRepository.delete(id);
    }

}
