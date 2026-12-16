# Author History REST API

A Spring Boot REST service that aggregates an author's profile bio (`about`) and article history (`title` or `story_title`) across paginated responses from the HackerRank mock JSON API.

## Overview

Given an author's username, the service:
1. Queries `/api/article_users?username=<authorName>` and collects non-blank `about` values from `data`.
2. Queries `/api/articles?author=<authorName>&page=<num>` starting at page `1` and iterates through `total_pages` from the articles response.
3. For each article record in `data`, appends `title` if non-null and non-blank; otherwise falls back to `story_title` if non-null and non-blank; otherwise skips the record.
4. Returns the aggregated list of strings.

## Tech Stack

- **Java:** 21
- **Framework:** Spring Boot (Web / `RestClient`)
- **JSON Processing:** Jackson (`JsonNode`)
- **Build Tool:** Maven

## Local Setup Instructions

### Prerequisites
- Java 21 installed and available on your `PATH` (`java -version`)
- Maven installed (or use the included Maven Wrapper `./mvnw`)
- Internet access to reach `https://jsonmock.hackerrank.com`


## Known Limitations
RestClient uses default settings without explicit connect/read timeouts, retries, or circuit breaking for calls to jsonmock.hackerrank.com.

Downstream errors currently log a message and return an empty list rather than returning structured error responses or preserving partial page results.

The endpoint ({author}/history) is exposed without API versioning or dedicated global exception-handling middleware.

## AI Tools Used
Used AI assistance (such as Cursor / Gemini) to help scaffold boilerplate, refine pagination and null-handling logic, and review code structure, with all changes reviewed and verified manually.

## Running the Application

Start the service (runs on port `8080` by default):

```bash
./mvnw spring-boot:run

curl -i "http://localhost:8080/<author>/history"
