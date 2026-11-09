package com.example.react07_board_server.service;

import com.example.react07_board_server.entity.Board;

import java.util.List;

public interface BoardService {
    //추가
    Board insert(Board board);
    //전체보기
    List<Board> findAll();
    //삭제
    void delete(Long num);

    void update(Board board);
}
