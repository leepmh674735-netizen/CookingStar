# Cooking Star ⭐️

> **귀엽고 환상적인 무지개 캐릭터 컨셉의 쿠킹 레시피 & 요리자랑 커뮤니티 플랫폼**

![Cooking Star Mockup](mockup.jpg)

---

## 🌈 프로젝트 소개 (Project Overview)
**Cooking Star ⭐️**는 귀여운 만화 캐릭터들과 무지개 테마로 아기자기하게 꾸며진 요리 커뮤니티 플랫폼입니다.  
사용자들이 자신만의 레시피를 작성하고, 요리자랑 갤러리에 요리 사진을 뽐내며, 카카오 로컬 API를 기반으로 주변 맛집을 탐색할 수 있습니다. 또한, **Gemini AI**를 탑재하여 한국인 맞춤형 식사 메뉴를 실시간으로 추천해 드립니다.

---

## 🎨 주요 캐릭터 및 디자인 하이라이트 (Design Themes)
- **⚡️ 피카츄 (Pikachu)**: 메인 헤더 배너의 공중에서 둥실둥실 떠다니는 활기찬 노란색 피카츄!
- **🎵 푸린 (Jigglypuff)**: 사랑스러운 눈망울로 별빛 아래에서 노래 부르는 귀여운 핑크빛 푸린!
- **👦 짱구 (Shin-chan)**: 짱구 특유의 장난기 가득한 표정과 송곳 눈썹으로 페이지에 유쾌함 추가!
- **🐱 도라에몽 (Doraemon)**: 미소를 지으며 무지개 하늘을 둥둥 떠다니는 든든한 도라에몽!
- **💕 하츄핑 (Hatchuping)**: 하트 머리와 깜찍한 왕관을 쓴 반짝반짝 티니핑 하츄핑!
- **🌈 무지개 그라데이션**: 
  - 마우스를 올릴 때마다 3D 각도로 부드럽게 회전 및 확대되는 요리 카드와 무지개색 경계선 효과.
  - 상단 브랜드 타이틀에 서서히 변하는 색감의 `rainbowShift` 그라데이션 애니메이션 적용.
  - 귀여운 폰트(`Gaegu`, `Nunito`)와 아기자기한 요리 데코 이모지 대거 배치.

---

## ✨ 핵심 기능 (Key Features)
1. **🤖 Gemini AI 실시간 메뉴 추천**: 
   - Gemini 3.1 Flash-Lite 모델을 연동하여 아침, 점심, 저녁 각각에 알맞은 맞춤 식사 메뉴를 한 문장으로 추천합니다.
2. **🍽️ 요리 왕 갤러리**: 
   - 회원들이 직접 업로드한 요리 자랑 포스트들을 3D 롤링 효과와 무지개 테두리 카드로 시각화하여 순위별로 전시합니다.
3. **📍 맛집 검색 (Spot Search)**: 
   - 카카오 로컬 API(Keyword Search)를 기반으로 주변 위치의 음식점(FD6 카테고리) 리스트를 제공합니다.
4. **🔥 인기 검색어 랭킹**: 
   - 데이터베이스 집계를 통한 실시간 레시피 인기 검색어 순위를 제공합니다.
5. **👀 최근 본 레시피**: 
   - 사용자가 최근 열람했던 레시피를 로컬 기록 기반으로 한눈에 파악합니다.

---

## 🛠️ 기술 스택 (Tech Stack)
* **Backend**: Java 21, Spring Boot 3.4.3, Spring Security
* **Frontend**: JSP, Bootstrap 5.3.3, Tailwind CSS (via dev-cdn), Custom CSS Animation
* **Database**: PostgreSQL (Supabase)
* **ORM/Mapper**: MyBatis 3.0.4
* **AI API**: Google Gemini API (v1beta)
* **Local API**: Kakao Local API

---

## 🚀 시작 가이드 (How to Run)

### 1. 환경 설정 (application.properties)
아래의 API 키 및 업로드 경로 정보를 작성합니다.
```properties
app.upload.base=C:/upload/
app.upload.url=/files/**
app.upload.path=file:///C:/upload/

naver.api.id=YOUR_NAVER_API_ID
naver.secret=YOUR_NAVER_SECRET
kakao.apikey=YOUR_KAKAO_API_KEY
gemini.api.key=YOUR_GEMINI_API_KEY
```

### 2. 빌드 및 실행
```bash
# Windows
.\gradlew.bat bootRun

# Linux / macOS
./gradlew bootRun
```
