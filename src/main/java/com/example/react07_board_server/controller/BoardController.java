package com.example.react07_board_server.controller;

import com.example.react07_board_server.entity.Board;
import com.example.react07_board_server.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BoardController {
    //추가
    private final BoardService boardService;

    @PostMapping("/insert")
    public Board insert(@RequestBody Board board) {
        boardService.insert(board);
        return board;
    }

    //전체보기
    @GetMapping("/list")
    public List<Board> findAll() {
        return boardService.findAll();
    }

    //삭제
    @DeleteMapping("/delete/{num}")
    public void delete(@PathVariable Long num) {
        boardService.delete(num);
    }

    @PutMapping("/update")
    public void update(@RequestBody Board board) {
        System.out.println(board.getTitle()+" "+board.getContent()+" "+board.getNum());
        boardService.update(board);
    }
}
