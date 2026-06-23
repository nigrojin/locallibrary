package com.example.locallibrary.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

// 컨트롤러에서 던진 예외를 처리하는 객체
@ControllerAdvice // 예외처리기 빈으로 등록
public class GlobalExceptionHandler {
  
  // 기록기: 서버에서 발생한 중요한 일들(예외 등)을 기록하는 객체
  private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  // 잘못된 인자 예외(IllegalArgumentException)를 처리할 핸들러
  @ExceptionHandler(IllegalArgumentException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST) // 이 예외를 400(Bad Request)로 처리하겠다
  String resourceNotFoundHandler(IllegalArgumentException e, Model model) {
    
    // 예외상황을 콘솔에 출력합니다 (개발자 확인용)
    logger.error("잘못된 요청 발생: ", e);

    // 에러페이지를 생성합니다. (클라이언트 전송용)
    model.addAttribute("status", HttpStatus.BAD_REQUEST.value());
    model.addAttribute("error", HttpStatus.BAD_REQUEST.getReasonPhrase());
    model.addAttribute("message", e.getMessage());

    // 서버 응답
    return "error"; // error 페이지를 전송합니다
  }

  // 기타 예외를 처리하는 핸들러
  @ExceptionHandler(Exception.class)
  // 500(내부서버 오류)로 처리하겠다
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public String handleAllException(Exception e, Model model) {

    // 개발자 확인용
    logger.error("서버 오류 발생: ", e);

    // 에러페이지 생성
    model.addAttribute("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
    model.addAttribute("error", HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
    model.addAttribute("message", "문제가 발생했습니다. 나중에 다시 시도하세요.");

    // 서버 응답
    return "error";
  }
}
