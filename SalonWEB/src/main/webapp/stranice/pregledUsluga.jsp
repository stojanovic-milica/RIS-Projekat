<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Pregled usluga</title>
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
		<h2>Cenovnik usluga:</h2>
		
		<table border="1">
			<tr>
				<th>Naziv usluge</th>
				<th>Opis usluge</th>
				<th>Cena usluge</th>
			</tr>
			<c:forEach items="${usluge}" var="usluga">
				<tr>
					<td>${usluga.naziv}</td>
					<td>${usluga.opis}</td>
					<td>${usluga.cena}</td>
				</tr>
			</c:forEach>
		</table><br><br>
		
		<sec:authorize access="!isAuthenticated()">
		
			<p class="paragraf">Radi pristupu vecem broju usluga, molimo prijavite se ili registrujte.</p><br>
	                
	        <div class="dugmad">
		            <a href="/Salon/auth/prijaviSeLink" class="dugme1">Prijavi se</a>
		            <a href="/Salon/auth/registracijaKorisnik" class="dugme2">Registrujte se</a>
		    </div>
        
        </sec:authorize>
		
	</div>
</body>
</html>