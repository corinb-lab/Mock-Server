package com.example.mockpg;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mock-pg")
class MockPgController {
  @PostMapping("/pay")
  public ResponseEntity<String> processPayment() throws InterruptedException {
    // [핵심] 가상 스레드 환경이므로 Thread.sleep()을 호출해도 OS 스레드가 블로킹되지 않습니다!
    // 수만 건의 요청이 들어와도 스레드 풀 고갈 없이 가상 스레드만 잠깐 멈췄다가 다시 실행됩니다.
    Thread.sleep(2000);

    return ResponseEntity.ok("결제 성공");
  }
}
