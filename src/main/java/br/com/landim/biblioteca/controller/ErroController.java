package br.com.landim.biblioteca.controller;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class ErroController {
  @ExceptionHandler({IllegalArgumentException.class,IllegalStateException.class})
  public ResponseEntity<Map<String,String>> erro(RuntimeException e){
    return ResponseEntity.badRequest().body(Map.of("erro",e.getMessage())); }
}
