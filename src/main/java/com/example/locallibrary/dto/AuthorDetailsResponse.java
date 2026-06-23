package com.example.locallibrary.dto;

import java.time.LocalDate;

// 저자 상세보기 DTO
public class AuthorDetailsResponse {
  
  private String name; // 저자 이름
  private String birthDate; // 출생일
  private String deathDate; // 사망일

  // 생성자
  public AuthorDetailsResponse() {}

  // 게터/세터
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getBirthDate() {
    return birthDate;
  }

  public void setBirthDate(LocalDate birthDate) {
    // 날짜 객체를 바로 출력가능하도록 문자열로 변환합니다
    // 출생일/사망일 정보가 없으면 빈 문자열을 출력합니다
    this.birthDate = birthDate != null ? birthDate.toString() : "";
  }

  public String getDeathDate() {
    return deathDate;
  }

  public void setDeathDate(LocalDate deathDate) {
    this.deathDate = deathDate != null ? deathDate.toString() : "";
  }
}
