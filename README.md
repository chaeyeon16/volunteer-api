# 봉사활동 신청 관리 API

Spring Boot를 활용해 봉사활동 모집글과 신청서를 관리하는 백엔드 API 미니 프로젝트입니다.

## 프로젝트 목적

이 프로젝트는 Spring Boot 기반 REST API의 기본 흐름을 익히기 위해 진행한 개인 학습 프로젝트입니다.
봉사활동 정보를 등록, 조회, 수정, 삭제할 수 있으며, 특정 봉사활동에 신청서를 등록하고 조회할 수 있습니다.

이를 통해 REST API, JPA, H2 Database, Controller-Service-Repository 계층 구조, 엔티티 관계 매핑을 학습했습니다.

## 사용 기술

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Maven

## 주요 기능

### 봉사활동 관리

* 봉사활동 등록
* 봉사활동 전체 조회
* 봉사활동 단건 조회
* 봉사활동 수정
* 봉사활동 삭제

### 봉사활동 신청 관리

* 특정 봉사활동에 신청서 등록
* 특정 봉사활동의 신청서 목록 조회

## 프로젝트 구조

```text
src/main/java/volunteer
 ├── VolunteerApplication.java
 ├── Volunteer.java
 ├── VolunteerRepository.java
 ├── VolunteerService.java
 ├── VolunteerController.java
 ├── VolunteerApplicationForm.java
 ├── VolunteerApplicationFormRepository.java
 ├── VolunteerApplicationFormService.java
 └── VolunteerApplicationFormController.java
```

## API 명세

### 봉사활동 전체 조회

```http
GET /volunteers
```

### 봉사활동 단건 조회

```http
GET /volunteers/{id}
```

### 봉사활동 등록

```http
POST /volunteers
```

요청 예시:

```json
{
  "title": "도서관 봉사",
  "location": "인천",
  "recruiting": true
}
```

### 봉사활동 수정

```http
PUT /volunteers/{id}
```

요청 예시:

```json
{
  "title": "주말 도서관 정리 봉사",
  "location": "인천 부평구",
  "recruiting": false
}
```

### 봉사활동 삭제

```http
DELETE /volunteers/{id}
```

### 봉사활동 신청서 등록

```http
POST /volunteers/{volunteerId}/applications
```

요청 예시:

```json
{
  "applicantName": "채연",
  "phone": "010-1234-5678",
  "message": "봉사활동에 참여하고 싶습니다."
}
```

### 특정 봉사활동의 신청서 목록 조회

```http
GET /volunteers/{volunteerId}/applications
```

## 실행 방법

1. 프로젝트를 클론합니다.

```bash
git clone <repository-url>
```

2. 프로젝트 폴더로 이동합니다.

```bash
cd volunteer-api
```

3. Spring Boot 애플리케이션을 실행합니다.

```bash
./mvnw spring-boot:run
```

Windows PowerShell에서는 다음 명령어를 사용할 수 있습니다.

```powershell
.\mvnw.cmd spring-boot:run
```

4. 브라우저 또는 API 테스트 도구에서 아래 주소로 접속합니다.

```text
http://localhost:8080/volunteers
```

## 배운 점

* HTTP Method별 역할을 이해했습니다.

    * GET: 조회
    * POST: 등록
    * PUT: 수정
    * DELETE: 삭제
* Controller, Service, Repository의 역할을 분리했습니다.
* JPA를 활용해 Java 객체를 데이터베이스 테이블과 연결했습니다.
* H2 Database를 사용해 데이터를 저장하고 조회했습니다.
* 봉사활동과 신청서 간의 1:N 관계를 설계했습니다.
* PowerShell을 사용해 직접 API 요청을 보내고 응답을 확인했습니다.

## 한계 및 개선점

* 현재는 인증/인가 기능이 없습니다.
* 신청자 정보에 대한 검증 로직이 부족합니다.
* 예외 응답 형식을 통일하지 않았습니다.
* 운영 환경용 데이터베이스가 아닌 H2 Database를 사용했습니다.
* 추후 MySQL 또는 PostgreSQL로 전환할 수 있습니다.
* 프론트엔드 화면을 추가하면 실제 사용 가능한 서비스 형태로 확장할 수 있습니다.
