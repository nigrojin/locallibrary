package com.example.locallibrary.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.locallibrary.dto.InstanceOfBookDetailsResponse;
import com.example.locallibrary.entity.BookInstance;
import com.example.locallibrary.repository.BookInstanceRepository;

@Controller
public class BookInstanceController {
  
  // 의존성 선언
  private final BookInstanceRepository bookInstanceRepository;

  public BookInstanceController(BookInstanceRepository bookInstanceRepository) {
    this.bookInstanceRepository = bookInstanceRepository;
  }

  // 책 사본 상세보기 요청을 처리하는 핸들러
  @GetMapping("/bookinstance/{id}")
  // id: 사용자가 요청한 책 사본의 ID
  public String getOne(@PathVariable("id") Long id, Model model) {
    
    // DB에서 책사본을 찾습니다
    BookInstance bookInstance = bookInstanceRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("책 사본이 존재하지 않습니다: " + id));

    // 책 사본 상세보기 DTO를 생성합니다
    InstanceOfBookDetailsResponse dto = new InstanceOfBookDetailsResponse();
    dto.setTitle(bookInstance.getBook().getTitle());
    dto.setImprint(bookInstance.getImprint());
    dto.setStatus(bookInstance.getStatus()); // 상수 전달
    dto.setDueBack(bookInstance.getDueBack()); // 날짜객체 전달

    // 뷰 생성 / 완성
    model.addAttribute("bookInstance", dto);

    // 서버의 응답
    return "bookinstance_detail"; // bookinstance_detail 문서(HTML 문서)를 전송합니다.
  }
}
