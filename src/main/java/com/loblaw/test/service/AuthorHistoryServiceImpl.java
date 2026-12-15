package com.loblaw.test.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class AuthorHistoryServiceImpl implements AuthorHistoryService {

    private final RestClient restClient = RestClient.create("https://jsonmock.hackerrank.com");

    @Override
    public List<String> getAuthorHistory(String name) {

        List<String> history = new ArrayList<>();

        // Call https://jsonmock.hackerrank.com/api/article_users?username=epaga
        JsonNode result = restClient.get()
                .uri("/api/article_users?username={name}", name)
                .retrieve()
                .body(JsonNode.class);
        System.out.println(result);

        if (result == null) {
            log.error("Could not get user data for author: {}", name);
            return List.of();
        }

        JsonNode userData = result.path("data");

        if (userData.isArray()) {
            for (JsonNode item : userData) {
                String about = item.get("about").asString();
                if (about != null && !about.isBlank()) {
                    history.add(about);
                }
            }
        }

        // Call https://jsonmock.hackerrank.com/api/articles?author=epaga&page=1

        int currPage = 1;
        int totalPages = 1;

        while (currPage <= totalPages) {

            JsonNode articlesResult = restClient.get()
                    .uri("/api/articles?author={name}&page={currPage}", name, currPage)
                    .retrieve()
                    .body(JsonNode.class);

            if (articlesResult == null) {
                log.error("Could not get articles for author: {}", name);
                return List.of();
            }

            totalPages = articlesResult.get("total_pages").asInt(1);

            System.out.println(articlesResult);

            JsonNode articlesData = articlesResult.path("data");

            if (articlesData.isArray()) {
                for (JsonNode item : articlesData) {
                    String title = item.get("title").asString();
                    String storyTitle = item.get("story_title").asString();

                    if (title != null && !title.isBlank()) {
                        history.add(title);
                    } else if (storyTitle != null && !storyTitle.isBlank()) {
                        history.add(storyTitle);
                    }
                }
            }

            currPage += 1;
        }

        return history;
    }
}
