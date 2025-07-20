package org.jws.jwsboard.repository;

import org.jws.jwsboard.domain.Board;
import org.jws.jwsboard.repository.search.BoardSearch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BoardRepository extends JpaRepository<Board, Long>, BoardSearch {
    // Board -> 이 리포지토리가 다룰 Entity
    // Long -> Board에서 pk의 유형 (@Id를 붙인게 Long bno이기떄문에 Long을 가져옴)

    Page<Board> findByTitleContainingOrderByBnoDesc(String keyword, Pageable pageable);

    @Query(value = "select now()", nativeQuery = true)
    String getTime();

}
