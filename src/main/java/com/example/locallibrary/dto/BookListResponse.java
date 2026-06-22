package com.example.locallibrary.dto;

// 책 목록조회용 DTO
public class BookListResponse {
  
  private String title; // 책 제목
  private String authorName; // 저자 이름
  // 유틸리티 기능
  // 책 상세보기 페이지로 이동하는 링크 주소를 만들어서 보냅니다. (재사용 가능)
  private String url;

  //
  public BookListResponse() {}

  // Getters/Setters
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getAuthorName() {
    return authorName;
  }

  public void setAuthorName(String authorName) {
    this.authorName = authorName;
  }

  public String getUrl() {
    return url;
  }

  public void setUrl(Long id) {
    this.url = "/book/" + id;
  }
}