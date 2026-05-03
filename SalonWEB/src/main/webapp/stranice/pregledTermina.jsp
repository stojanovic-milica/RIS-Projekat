<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Moji Termini</title>
</head>
<body>

	<div class="meni">
	    <a href="/Salon/stranice/oNama.jsp">O nama</a><br><br>
	    <a href="/Salon/uslugaController/cenovnik">Pregled usluga</a><br><br>
	    <a href="/Salon/edukacijaController/pregledEdukacija">Pregled edukacija</a><br><br>
	    
		<sec:authorize access="isAuthenticated()">
	    	<a href="/Salon/terminController/zakazi">Zakazi termin</a><br><br>
		 	<a href="/Salon/terminController/mojiTermini">Moji termini</a><br><br>
	 		<a href="/Salon/edukacijaController/novaZakazivanje">Zakazi edukaciju</a><br><br>
	    	<hr> <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
	    </sec:authorize>
	</div>
	 <div class="center">
	    <h1>Moji zakazani termini</h1>
	    
	    <c:if test="${not empty poruka}">
	        <p>${poruka}</p>
	    </c:if>
	 
	    <c:choose>
	        <c:when test="${empty termini}">
	            <p>Trenutno nemate zakazanih termina.</p>
	        </c:when>
	        <c:otherwise>
	            <table border="1">
	                <thead>
	                    <tr style="background-color: #F47AA9;">
	                    	<th>Usluga</th>
	                        <th>Datum</th>
	                        <th>Vreme</th>
	                        <th>Status</th>
	                    </tr>
	                </thead>
	                <tbody>
	                <c:forEach items="${termini}" var="t">
						<tr>
							<td>${t.usluga.naziv}</td>
							<td>${t.datum}</td>
							<td>${t.sat}:00</td>
							<td>
		                         <c:choose>
		                             <c:when test="${t.status.name() == 'POTVRDJEN' || t.status.name() == 'CEKA_POTVRDU'}">
		                                 <a href="/Salon/terminController/otkazi?id=${t.id}">
		                                     OTKAŽI
		                                 </a>
		                             </c:when>
		                             <c:otherwise>
		                                 ${t.status.name()}
		                             </c:otherwise>
		                         </c:choose>
		                    </td>
						</tr>
					</c:forEach>
	                </tbody>
	            </table>
	        </c:otherwise>
	    </c:choose>
	 </div>
</body>
</html>