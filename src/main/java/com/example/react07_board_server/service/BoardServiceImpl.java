package com.example.react07_board_server.service;

import com.example.react07_board_server.entity.Board;
import com.example.react07_board_server.repository.BoardRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
    private final BoardRepository boardRepository;

    @Override
    public Board insert(Board board) {
        return boardRepository.save(board);
    }

    @Override
    public List<Board> findAll() {
        return boardRepository.findAll();
    }

    @Override
    public void delete(Long num) {
        boardRepository.deleteById(num);
    }

    @Override
    @Transactional
    public void update(Board board) {
//        Board b = boardRepository.findById(board.getNum()).orElseThrow(() -> new IllegalArgumentException("not found" + board.getNum()));
        Board b= boardRepository.findById(board.getNum()).get();
        b.setTitle(board.getTitle());
        b.setContent(board.getContent());
    }
}
