package com.example.locallibrary.dto;

import java.time.LocalDate;

import com.example.locallibrary.enums.Status;

// 책 사본 상세페이지 DTO
public class InstanceOfBookDetailsResponse {
  
  private String title; // 책 제목
  private String imprint; // 출판사
  private Status status; // 책 상태
  private String dueBack; // 반납예정일 (대출중인 경우에만 출력)

  // 생성자
  public InstanceOfBookDetailsResponse() {}

  // 게터/세터
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getImprint() {
    return imprint;
  }

  public void setImprint(String imprint) {
    this.imprint = imprint;
  }

  public Status getStatus() {
    return status;
  }

  public void setStatus(Status status) {
    this.status = status;
  }

  public String getDueBack() {
    return dueBack;
  }

  // LocalDate: 날짜 객체. 바로 출력할 수 없습니다 (뷰에서)
  public void setDueBack(LocalDate dueBack) {
    // 날짜객체.toString(): 날짜 객체를 문자열 타입으로 변환합니다. 예) 2020-01-12 (문자열 상태)
    this.dueBack = dueBack != null ? dueBack.toString() : null;
  }
}
