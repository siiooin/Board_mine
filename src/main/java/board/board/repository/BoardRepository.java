package board.board.repository;

import board.board.domain.Board;
import board.board.domain.Member;

import java.util.List;
import java.util.Optional;


public interface BoardRepository {
    Board save(Board board);
    Optional<Board> findById(Long id);

    List<Board> findAll();

    Board update(Long id, Board updateBoard);

    void delete(Long id);
}
