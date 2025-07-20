package org.mbc.board.repository;

import org.mbc.board.domain.Board;
import org.mbc.board.repository.search.BoardSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BoardRepository extends JpaRepository<Board, Long>, BoardSearch { // 다중검색용, BoardSearch 추가 p.451
    // extends JpaRepository<엔티티클래스, pk타입>
    // JpaRepository는 jpa에서 미리 만들어놓은 인터페이스로 crud와 페이징처리, 정렬 등이 존재한다.

    // 테스트코드에서  JpaRepository에 내장된 CRUD와 페이징과 정렬기법을 테스트 함.
    // Board result = boardRepository.save(board) -> 데이터베이스에 insert 쿼리가 동작한다.
    // Optional<Board> result = boardRepository.findById(bno); -> bno값을 select 쿼리가 동작한다.
    //  boardRepository.save(board); -> bno가 있으면 update 쿼리가 동작한다.
    // boardRepository.deleteById(bno); -> bno 가 있으면 delete 쿼리가 동작한다.

    // 쿼리 메서드 우리가 만드는 메서드에 이름이 쿼리문이 된다.
    // https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
    // 단점, 실제로 사용하려면 상당히 길고 복잡한 메서드 명이 되므로 많이 사용하지는 않는다.
    Page<Board> findByTitleContainingOrderByBnoDesc(String keyword, Pageable pageable);
    // 인터페이스에 구현메서드 이므로 실행문이 없다. ->
    // findBy 찾아오겠다. select
    // Title 제목필드 Containing
    // OrderBy 정렬진행 BnoDesc 번호를 내림차순


    // @Query 쿼리메서드와 병함
    @Query("select b from Board b where b.title like concat('%',:keyword,'%') ")
    Page<Board> findKeyword(String keyword, Pageable pageable);
    // findKeyword 라는 메서드가 실행하면 파라미터로 keyword를 받는다. (제목 검색 단어 where)
    // 쿼리문에 객체가 넘어가야 됨으로 Board가 클래스 명이 되어야 한다.
    // select * from Board where title like '%keyword%'
    // 단점, 조인과 같은 복잡한 쿼리를 사용하지 못한다.
    //      원하는 속성들만 추출해서 객체배열 처리하거나 DTO로 처리안됨
    // 네이티브 쿼리속성값을 true로 지정해서 특정데이터베이스에서 동작하는 sql사용 안됨

    // 네이티브 쿼리 진짜 쿼리문을 사용는 기법
    @Query(value = "select sysdate  from dual", nativeQuery = true) // 진짜 쿼리문으로 돟작
    String getTime();



}