package com.loblaw.test.controller;

import com.loblaw.test.service.AuthorHistoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class AuthorHistoryController {

    @Autowired
    private AuthorHistoryService authorHistoryService;

    @GetMapping("{author}/history")
    public ResponseEntity<List<String>> getAuthorHistory(@PathVariable String author) {
        log.info("This is the author: {}", author);
        List<String> history = authorHistoryService.getAuthorHistory(author);
        return ResponseEntity.ok(history);
    }
}
