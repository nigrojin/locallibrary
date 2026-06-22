package com.example.locallibrary.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.locallibrary.entity.Book;

// 리포지토리: 데이터 접근 객체(DAO). 마이베티스의 매퍼 역할과 같습니다
// 인터페이스를 정의하면 스프링이 내부적으로 구현해줍니다.
// Book: 리포지토리가 관리하는 엔티티
// Long: 엔티티에서 기본키의 타입
public interface BookRepository extends JpaRepository<Book, Long> {
  
  // 기본적인 쿼리들은 여기에 내장되어 있습니다. 필요한 거만 추가하면 됩니다.

  // 검색할 때 쓸 쿼리
  // keyword: 검색어
  // Containing: 검색어(keyword)를 포함하는 제목(title)을 찾습니다 => DB의 LIKE 연산자
  // IgnoreCase: 대/소문자를 구분하지 않습니다.
  List<Book> findByTitleContainingIgnoreCase(String keyword);

  // 검색 결과의 개수 세기
  // 집계함수 (COUNT)를 활용합니다
  Long countByTitleContainingIgnoreCase(String keyword);
}
