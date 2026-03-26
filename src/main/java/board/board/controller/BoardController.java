package board.board.controller;

import board.board.domain.Board;
import board.board.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BoardController {
    private final BoardService boardService;

    @Autowired
    public BoardController(BoardService boardService){
        this.boardService = boardService;
    }

    @GetMapping("/boards")
    public String list(Model model){
        model.addAttribute("boards", boardService.findAll());
        return "board/list";
    }

    @GetMapping("/boards/{id}")
    public String detail(@PathVariable Long id, Model model){
        boardService.findOne(id).ifPresent(b -> model.addAttribute("board", b));
        return "board/detail";
    }

    // 글 작성 폼
    @GetMapping("/boards/new")
    public String createForm(Model model) {
        model.addAttribute("board", new Board());
        return "board/createForm";
    }

    // 글 작성 처리
    @PostMapping("/boards/new")
    public String create(@ModelAttribute Board board) {
        boardService.write(board);
        return "redirect:/boards";
    }

    // 글 수정 폼
    @GetMapping("/boards/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        boardService.findOne(id).ifPresent(b -> model.addAttribute("board", b));
        return "board/editForm";
    }

    // 글 수정 처리
    @PostMapping("/boards/{id}/edit")
    public String edit(@PathVariable Long id, @ModelAttribute Board updatedBoard) {
        boardService.update(id, updatedBoard);
        return "redirect:/boards";
    }

    // 글 삭제
    @PostMapping("/boards/{id}/delete")
    public String delete(@PathVariable Long id) {
        boardService.delete(id);
        return "redirect:/boards";
    }
}

