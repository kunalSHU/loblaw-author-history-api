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

### Run the Application
1. Clone the repository:
   ```bash
   git clone <your-github-repository-url>
   cd <your-project-directory>