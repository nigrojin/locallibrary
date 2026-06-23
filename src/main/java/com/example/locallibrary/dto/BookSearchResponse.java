package com.example.locallibrary.dto;

import java.util.List;

// 책 검색결과 DTO
public class BookSearchResponse {

  // 검색 결과 수. 예) 총 0건이 검색되었습니다.
  private Long resultCount;
  // 검색 결과 (내부 클래스)
  private List<ResultBook> resultBooks;
  
  // 생성자
  public BookSearchResponse() {}

  // 게터/세터
  public Long getResultCount() {
    return resultCount;
  }

  public void setResultCount(Long resultCount) {
    this.resultCount = resultCount;
  }

  public List<ResultBook> getResultBooks() {
    return resultBooks;
  }

  public void setResultBooks(List<ResultBook> resultBooks) {
    this.resultBooks = resultBooks;
  }

  // 검색 결과 나오는 책 정보
  public static class ResultBook {

    private String title; // 책 제목
    private String authorName; // 저자
    private Long instanceCount; // 책에 딸린 사본의 개수 (재고 수량)
    private String url; // 책 상세페이지 링크

    // 생성자
    public ResultBook() {}

    // 게터/세터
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

    public Long getInstanceCount() {
      return instanceCount;
    }

    public void setInstanceCount(Long instanceCount) {
      this.instanceCount = instanceCount;
    }

    public String getUrl() {
      return url;
    }

    public void setUrl(Long id) {
      this.url = "/book/" + id;
    }
  }
}
