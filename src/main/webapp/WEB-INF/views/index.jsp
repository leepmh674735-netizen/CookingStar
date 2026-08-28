<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<jsp:include page="./common/header.jsp" />
<jsp:include page="./common/navbar.jsp" />

<!-- Hero Start -->
<div class="container-fluid py-5 mb-5 hero-header">
	<!-- Floating Rainbow Characters -->
	<div class="floating-rainbow-chars">
		<span class="char-item" style="top: 15%; left: 8%; animation-delay: 0s;">🌈</span>
		<span class="char-item" style="top: 25%; right: 12%; animation-delay: 1.5s;">⭐</span>
		<span class="char-item" style="top: 70%; left: 5%; animation-delay: 0.8s;">🧁</span>
		<span class="char-item" style="top: 60%; right: 8%; animation-delay: 2.2s;">🍪</span>
		<!-- Pikachu SVG -->
		<div class="char-item" style="top: 10%; right: 40%; animation-delay: 3s; width: 50px; height: 50px;">
			<svg viewBox="0 0 100 100" class="w-100 h-100">
				<path d="M 25,35 L 10,5 L 35,25 Z" fill="#FEE135" stroke="#333" stroke-width="3"/>
				<path d="M 10,5 L 18,15 L 20,5 Z" fill="#333"/>
				<path d="M 75,35 L 90,5 L 65,25 Z" fill="#FEE135" stroke="#333" stroke-width="3"/>
				<path d="M 90,5 L 82,15 L 80,5 Z" fill="#333"/>
				<circle cx="50" cy="55" r="30" fill="#FEE135" stroke="#333" stroke-width="3"/>
				<circle cx="40" cy="50" r="4" fill="#333"/>
				<circle cx="40" cy="49" r="1.5" fill="white"/>
				<circle cx="60" cy="50" r="4" fill="#333"/>
				<circle cx="60" cy="49" r="1.5" fill="white"/>
				<circle cx="30" cy="62" r="6" fill="#FF1A1A"/>
				<circle cx="70" cy="62" r="6" fill="#FF1A1A"/>
				<polygon points="50,58 48,56 52,56" fill="#333"/>
				<path d="M 45,62 Q 50,65 50,62 Q 50,65 55,62" fill="none" stroke="#333" stroke-width="2" stroke-linecap="round"/>
			</svg>
		</div>
		<!-- Jigglypuff SVG -->
		<div class="char-item" style="top: 50%; left: 35%; animation-delay: 1s; width: 50px; height: 50px;">
			<svg viewBox="0 0 100 100" class="w-100 h-100">
				<polygon points="20,40 10,15 35,25" fill="#FFC0CB" stroke="#333" stroke-width="3"/>
				<polygon points="20,35 15,22 28,28" fill="#A35467"/>
				<polygon points="80,40 90,15 65,25" fill="#FFC0CB" stroke="#333" stroke-width="3"/>
				<polygon points="80,35 85,22 72,28" fill="#A35467"/>
				<circle cx="50" cy="55" r="32" fill="#FFC0CB" stroke="#333" stroke-width="3"/>
				<circle cx="36" cy="50" r="9" fill="#333"/>
				<circle cx="36" cy="50" r="7" fill="#00C5CD"/>
				<circle cx="34" cy="47" r="3.5" fill="white"/>
				<circle cx="64" cy="50" r="9" fill="#333"/>
				<circle cx="64" cy="50" r="7" fill="#00C5CD"/>
				<circle cx="62" cy="47" r="3.5" fill="white"/>
				<path d="M 42,28 Q 50,15 58,25 Q 50,30 42,28" fill="#FFC0CB" stroke="#333" stroke-width="3" stroke-linecap="round"/>
				<path d="M 47,66 Q 50,70 53,66" fill="none" stroke="#333" stroke-width="2" stroke-linecap="round"/>
			</svg>
		</div>
		<!-- 짱구 (Shin-chan) SVG -->
		<div class="char-item" style="top: 25%; left: 22%; animation-delay: 2s; width: 50px; height: 50px;">
			<svg viewBox="0 0 100 100" class="w-100 h-100">
				<path d="M 15,45 Q 25,15 70,30 Q 85,45 80,65 L 75,55 Q 70,40 50,40 Q 30,40 25,50 Z" fill="#333" stroke="#333" stroke-width="2"/>
				<path d="M 25,50 C 15,65 20,80 35,85 C 50,90 70,88 75,70 C 85,72 82,55 75,55" fill="#FFE0B2" stroke="#333" stroke-width="3"/>
				<path d="M 28,48 Q 38,40 45,46" fill="none" stroke="#333" stroke-width="6" stroke-linecap="round"/>
				<path d="M 52,47 Q 60,40 68,49" fill="none" stroke="#333" stroke-width="6" stroke-linecap="round"/>
				<circle cx="38" cy="56" r="4.5" fill="#333"/>
				<circle cx="36" cy="54" r="1.5" fill="white"/>
				<circle cx="58" cy="57" r="4.5" fill="#333"/>
				<circle cx="56" cy="55" r="1.5" fill="white"/>
				<ellipse cx="28" cy="70" rx="8" ry="5" fill="#FF8A80" opacity="0.8"/>
				<ellipse cx="48" cy="74" rx="4" ry="7" fill="#D32F2F" stroke="#333" stroke-width="2"/>
			</svg>
		</div>
		<!-- 도라에몽 (Doraemon) SVG -->
		<div class="char-item" style="top: 40%; right: 20%; animation-delay: 0.5s; width: 50px; height: 50px;">
			<svg viewBox="0 0 100 100" class="w-100 h-100">
				<circle cx="50" cy="50" r="32" fill="#29B6F6" stroke="#333" stroke-width="3"/>
				<circle cx="50" cy="56" r="24" fill="white" stroke="#333" stroke-width="2"/>
				<ellipse cx="43" cy="38" rx="6" ry="8" fill="white" stroke="#333" stroke-width="2.5"/>
				<circle cx="45" cy="38" r="2" fill="#333"/>
				<ellipse cx="57" cy="38" rx="6" ry="8" fill="white" stroke="#333" stroke-width="2.5"/>
				<circle cx="55" cy="38" r="2" fill="#333"/>
				<circle cx="50" cy="45" r="5" fill="#EF5350" stroke="#333" stroke-width="2"/>
				<circle cx="48" cy="43" r="1.5" fill="white"/>
				<line x1="50" y1="50" x2="50" y2="68" stroke="#333" stroke-width="2.5"/>
				<line x1="28" y1="50" x2="16" y2="46" stroke="#333" stroke-width="2" stroke-linecap="round"/>
				<line x1="26" y1="56" x2="14" y2="56" stroke="#333" stroke-width="2" stroke-linecap="round"/>
				<line x1="28" y1="62" x2="16" y2="66" stroke="#333" stroke-width="2" stroke-linecap="round"/>
				<line x1="72" y1="50" x2="84" y2="46" stroke="#333" stroke-width="2" stroke-linecap="round"/>
				<line x1="74" y1="56" x2="86" y2="56" stroke="#333" stroke-width="2" stroke-linecap="round"/>
				<line x1="72" y1="62" x2="84" y2="66" stroke="#333" stroke-width="2" stroke-linecap="round"/>
				<path d="M 32,58 Q 50,78 68,58" fill="none" stroke="#333" stroke-width="3" stroke-linecap="round"/>
			</svg>
		</div>
		<!-- 하츄핑 (Hatchuping) SVG -->
		<div class="char-item" style="top: 70%; right: 40%; animation-delay: 2.5s; width: 50px; height: 50px;">
			<svg viewBox="0 0 100 100" class="w-100 h-100">
				<circle cx="24" cy="40" r="15" fill="#FF80AB" stroke="#333" stroke-width="2"/>
				<circle cx="76" cy="40" r="15" fill="#FF80AB" stroke="#333" stroke-width="2"/>
				<circle cx="50" cy="55" r="30" fill="#FFF3E0" stroke="#333" stroke-width="3"/>
				<path d="M 20,40 Q 50,20 80,40 Q 50,45 20,40" fill="#FF80AB" stroke="#333" stroke-width="2"/>
				<path d="M 45,20 C 40,10 50,5 50,12 C 50,5 60,10 55,20 Z" fill="#FFD54F" stroke="#333" stroke-width="2"/>
				<circle cx="38" cy="54" r="8" fill="#880E4F"/>
				<circle cx="36" cy="51" r="3" fill="white"/>
				<circle cx="40" cy="56" r="1" fill="white"/>
				<circle cx="62" cy="54" r="8" fill="#880E4F"/>
				<circle cx="60" cy="51" r="3" fill="white"/>
				<circle cx="64" cy="56" r="1" fill="white"/>
				<path d="M 28,66 C 26,62 30,60 30,63 C 30,60 34,62 32,66 L 30,68 Z" fill="#FF4081"/>
				<path d="M 72,66 C 70,62 74,60 74,63 C 74,60 78,62 76,66 L 74,68 Z" fill="#FF4081"/>
				<path d="M 47,68 Q 50,72 53,68" fill="none" stroke="#333" stroke-width="2.5" stroke-linecap="round"/>
			</svg>
		</div>
	</div>
	<div class="container py-5">
		<div class="row g-5 align-items-center">
			<div class="col-md-12 col-lg-7" style="position: relative; z-index: 10;">
				<h4 class="mb-3 text-secondary">🌈 100% Healthy & Delicious 🌈</h4>
				<h1 class="mb-5 display-3 text-primary">${gemini}</h1>

				<div class="position-relative mx-auto">
					<form action="${pageContext.request.contextPath}/search/result"
						method="get">
						<input
							class="form-control border-2 border-secondary w-75 py-3 px-4 rounded-pill"
							type="text" placeholder="레시피 검색" id="recipesearch" name="query">
						<button type="submit" id="recipebtn"
							class="btn btn-primary border-2 border-secondary py-3 px-4 position-absolute rounded-pill text-white h-100"
							style="top: 0; right: 25%;">검색</button>
					</form>
				</div>
			</div>

			<div class="col-md-12 col-lg-5">
				<div class="card border-secondary shadow-sm rounded">
					<div class="card-header bg-primary text-white py-3">
						<h5 class="mb-0 text-center text-white">
							<i class="fas fa-fire me-2"></i>실시간 인기 레시피
						</h5>
					</div>
					<div class="card-body p-0">
						<ul class="list-group list-group-flush">
							<c:choose>
								<c:when test="${not empty ranking}">
									<c:forEach items="${ranking}" var="rank" varStatus="vs">
										<li
											class="list-group-item d-flex justify-content-between align-items-center py-3">
											<div>
												<span class="badge bg-secondary me-3" style="width: 30px;">${vs.count}</span>
												<strong class="text-dark">${rank.keyword}</strong>
											</div> <span
											class="badge bg-light text-primary border border-primary rounded-pill">
												${rank.count}회 검색 </span>
										</li>
									</c:forEach>
								</c:when>
								<c:otherwise>
									<li class="list-group-item text-center py-5 text-muted">
										아직 검색 기록이 없습니다.</li>
								</c:otherwise>
							</c:choose>
						</ul>
					</div>
					<div class="card-footer bg-white text-center py-2">
						<jsp:useBean id="now" class="java.util.Date" />
						<small class="text-muted"> <fmt:formatDate value="${now}"
								pattern="yyyy년 MM월 dd일" /> 집계된 데이터입니다.
						</small>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
<!-- Hero End -->

<!-- My Cooking Section Start -->
<div class="container-fluid featurs py-5">
	<div class="container py-5">
		<div class="text-center mx-auto mb-5" style="max-width: 700px;">
			<h1 class="display-4"><span class="food-icon-decor">👩‍🍳</span> 요리 왕 갤러리 <span class="food-icon-decor">🍽️</span></h1>
			<p class="lead">회원님들이 직접 만든 정성 가득한 요리를 만나보세요! ✨</p>
		</div>
		<div class="row g-4">
			<c:forEach items="${myCookingList}" var="dto" varStatus="status">
				<div class="col-md-6 col-lg-3">
					<div
						class="featurs-item text-center rounded bg-light p-4 h-100 border border-secondary">
						<div class="mb-4">
							<a
								href="${pageContext.request.contextPath}/mycooking/detail?cookingNum=${dto.cookingNum}">
								<c:choose>
									<c:when
										test="${not empty dto.list and not empty dto.list[0].fileName}">
										<div class="card-header text-center mb-2">
											<strong>${status.count}위</strong>
										</div>
										<img
											src="${pageContext.request.contextPath}/files/mycooking/${dto.list[0].fileName}"
											alt="${dto.cookingTitle}" class="img-fluid rounded"
											style="width: 100%; height: 180px; object-fit: cover;">
									</c:when>
									<c:otherwise>
										<div class="card-header text-center mb-2">
											<strong>${status.count}위</strong>
										</div>
										<img
											src="${pageContext.request.contextPath}/files/mycooking/noimage.jpg"
											alt="기본 이미지" class="img-fluid rounded"
											style="width: 100%; height: 180px; object-fit: cover;">
									</c:otherwise>
								</c:choose>
							</a>
						</div>
						<div class="featurs-content text-center">
							<h5>
								<a
									href="${pageContext.request.contextPath}/mycooking/detail?cookingNum=${dto.cookingNum}"
									class="text-dark text-decoration-none"> ${dto.cookingTitle}
								</a>
							</h5>
						</div>
					</div>
				</div>
			</c:forEach>
		</div>
	</div>
</div>
<!-- My Cooking Section End -->

<!-- Spot Search Start -->
<div class="container-fluid py-5 bg-light" style="border-top: 5px dashed var(--rainbow-blue); border-bottom: 5px dashed var(--rainbow-blue);">
	<div class="container py-5">
		<div class="text-center mx-auto mb-5" style="max-width: 700px;">
			<h1 class="display-4"><span class="food-icon-decor">📍</span> 맛집 검색 <span class="food-icon-decor">✨</span></h1>
			<p class="lead">내 주변의 맛있는 맛집을 찾아보세요! 🍔🍕🍰</p>
		</div>
		<form action="${pageContext.request.contextPath}/spot/search"
			method="get" class="d-flex justify-content-center">
			<input type="text" name="query"
				class="form-control border-secondary w-50 py-3 px-4 rounded-pill me-2"
				value="${query}" placeholder="예: 강남역 맛집, 홍대 파스타">
			<button type="submit"
				class="btn btn-primary border-secondary py-3 px-4 rounded-pill text-white">검색</button>
		</form>
	</div>
</div>
<!-- Spot Search End -->

<sec:authorize access="isAuthenticated()">
	<input type="hidden" id="mainUsername"
		value="${pageContext.request.userPrincipal.name}">

	<div class="container py-5">
		<h2 class="mb-4"><span class="food-icon-decor">👀</span> 최근 본 레시피 <span class="food-icon-decor">⭐️</span></h2>
		<div id="noRecentMessage" class="text-muted py-3"
			style="display: none;">최근에 본 레시피가 없습니다. 마음에 드는 요리를 찾아보세요!</div>

		<div id="recentRecipeContainer" class="row g-4"></div>
	</div>
</sec:authorize>

<jsp:include page="./common/footer.jsp" />
<jsp:include page="./common/scripts.jsp" />
<script src="${pageContext.request.contextPath}/js/search.js"></script>
<sec:authorize access="isAuthenticated()">
	<script
		src="${pageContext.request.contextPath}/js/myRecipe/recentDisplay.js"></script>
</sec:authorize>