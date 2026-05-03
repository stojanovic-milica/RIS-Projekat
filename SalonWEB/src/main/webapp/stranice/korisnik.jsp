<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Korisnik pocetna</title>
</head>
<body>
	<div class="meni">
		<a href="/Salon/stranice/oNama.jsp">O nama</a><br><br>
	    <a href="/Salon/uslugaController/cenovnik">Pregled usluga</a><br><br>
	    <a href="/Salon/edukacijaController/pregledEdukacija">Pregled edukacija</a><br><br>
	    <a href="/Salon/terminController/zakazi">Zakazi termin</a><br><br>
	 	<a href="/Salon/terminController/mojiTermini">Moji termini</a><br><br>
	 	<a href="/Salon/edukacijaController/novaZakazivanje">Zakazi edukaciju</a><br><br>
	 
	 	<hr> <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
	 </div>
	 <div class="center">
		
	    <sec:authorize access="isAuthenticated()">
        <h1>
            Dobrodosli, 
            <sec:authentication property="principal.username"/>! 
        </h1>
        
    	</sec:authorize>
	 </div>
	 
</body>
</html>