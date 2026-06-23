package com.example.locallibrary.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.locallibrary.dto.AuthorDetailsResponse;
import com.example.locallibrary.entity.Author;
import com.example.locallibrary.repository.AuthorRepository;

@Controller
public class AuthorController {
  
  // 의존성 선언
  private final AuthorRepository authorRepository;

  public AuthorController(AuthorRepository authorRepository) {
    this.authorRepository = authorRepository;
  }

  // 저자 상세보기 요청을 처리하는 핸들러
  @GetMapping("/author/{id}") // GET /author/99
  public String getOne(@PathVariable("id") Long id, Model model) {
    
    // DB에서 저자 검색
    Author author = authorRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("저자 정보가 존재하지 않습니다: " + id));

    // 저자 상세보기 DTO 생성
    AuthorDetailsResponse dto = new AuthorDetailsResponse();
    dto.setName(author.getName());
    dto.setBirthDate(author.getBirthDate());
    dto.setDeathDate(author.getDeathDate());

    // 뷰 완성하기
    model.addAttribute("author", dto);

    // 서버의 응답
    return "author_detail";
  }
}
