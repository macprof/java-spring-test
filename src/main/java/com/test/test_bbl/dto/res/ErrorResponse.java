package com.test.test_bbl.dto.res;

import java.time.Instant;
import java.util.Map;
import lombok.Data;

@Data
public class ErrorResponse {
  private Instant timestamp = Instant.now();
  private int status;
  private String error;
  private String message;
  private Map<String, String> fieldErrors;

  public ErrorResponse(int status, String error, String message) {
    this.status = status;
    this.error = error;
    this.message = message;
  }
}
