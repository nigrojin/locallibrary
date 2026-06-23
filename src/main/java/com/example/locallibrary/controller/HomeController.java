package com.example.locallibrary.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.locallibrary.dto.BookListResponse;
import com.example.locallibrary.dto.BookSearchResponse;
// 내부클래스를 단독적으로 임포트할 수 있습니다.
import com.example.locallibrary.dto.BookSearchResponse.ResultBook;
import com.example.locallibrary.repository.BookInstanceRepository;
import com.example.locallibrary.repository.BookRepository;

@Controller
public class HomeController {
  
  // 의존성 선언
  private final BookRepository bookRepository;
  private final BookInstanceRepository bookInstanceRepository;

  public HomeController(BookRepository bookRepository, BookInstanceRepository bookInstanceRepository) {
    this.bookRepository = bookRepository;
    this.bookInstanceRepository = bookInstanceRepository;
  }

  // 메인페이지 요청 핸들러
  @GetMapping("/")
  public String home(Model model) {
    
    // 메인페이지 전시용 책들
    List<BookListResponse> books = bookRepository.findAll().stream()
      .map((book) -> {
        BookListResponse dto = new BookListResponse();
        dto.setTitle(book.getTitle());
        dto.setAuthorName(book.getAuthor().getName());
        dto.setUrl(book.getId());
        return dto;
      }).collect(Collectors.toList());

    // 뷰 완성하기
    model.addAttribute("books", books);

    // 서버의 응답
    return "home";
  }

  // 검색결과 페이지 요청을 처리하는 핸들러

  @GetMapping("/search") // GET /search?keyword=foo
  // keyword는 사용자가 입력한 검색어입니다.
  public String search(@RequestParam(name = "keyword") String keyword, Model model) {
    
    // 검색어를 포함하는 책들을 DB에서 가져옵니다.
    // 검색결과 DTO로 변환합니다
    List<ResultBook> resultBooks = bookRepository.findByTitleContainingIgnoreCase(keyword).stream()
      .map(book -> {
        ResultBook dto = new ResultBook();
        dto.setTitle(book.getTitle());
        dto.setAuthorName(book.getAuthor().getName());
        dto.setInstanceCount(bookInstanceRepository.countByBookId(book.getId()));
        dto.setUrl(book.getId());
        return dto;
      }).collect(Collectors.toList());

    // [최종 DTO] 검색결과 DTO
    BookSearchResponse dto = new BookSearchResponse();
    dto.setResultBooks(resultBooks);
    dto.setResultCount(bookRepository.countByTitleContainingIgnoreCase(keyword));

    // 뷰 완성하기
    model.addAttribute("keyword", keyword); // 사용자의 검색어를 출력합니다.
    // 예) 검색어 "사과"에 대한 검색결과입니다
    model.addAttribute("result", dto);

    // 서버 응답
    return "search_result";
  }
}
