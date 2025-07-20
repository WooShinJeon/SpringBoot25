package org.jws.jwsboard.service;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.jws.jwsboard.dto.BoardDTO;
import org.jws.jwsboard.dto.PageRequestDTO;
import org.jws.jwsboard.dto.PageResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Log4j2
public class BoardServiceTests {

    @Autowired
    private BoardService boardService;

    @Test
    public void testRegister(){

        log.info(boardService.getClass().getName());

        BoardDTO boardDTO = BoardDTO.builder()
                .title("임시 제목")
                .content("임기 내용")
                .writer("임시 00")
                .build();

        Long bno = boardService.register(boardDTO);

        log.info("bno: " + bno);
    }


    @Test
    public void testModify(){

        BoardDTO boardDTO = BoardDTO.builder()
                .bno(101L)
                .title("업데이트용 제목")
                .content("업데이트용 내용")
                .writer("김업데이트")
                .build();

        boardService.modify(boardDTO);
    }


    @Test
    public void testList() {
        // 프론트에서 넘어오는 데이터를 이용해서 페이징과 검색과 정렬처리용
        PageRequestDTO pageRequestDTO = PageRequestDTO.builder()
                .type("tcw")
                .keyword("1")
                .page(1)
                .size(10)
                .build();

        PageResponseDTO<BoardDTO> responseDTO = boardService.list(pageRequestDTO);

        log.info(responseDTO);
    }
}
