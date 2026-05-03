<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Zaposlen pocetna</title>
</head>
<body>
	<div class="meni">
	    <a href="/Salon/uslugaController/nova">Dodajte novu uslugu</a><br><br>
	    <a href="/Salon/edukacijaController/novaUnos">Dodajte novu edukaciju</a><br><br>
	    <a href="/Salon/terminController/nepotvrdjeni">Prihavti termin</a><br><br>
	    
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