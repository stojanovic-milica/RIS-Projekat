<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Zakazivanje termina</title>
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
		<h1>Zakazivanje termina</h1>

	    <form:form action="/Salon/terminController/sacuvaj" method="POST" modelAttribute="terminDTO">
	
	        <label for="uslugaId">Izaberite uslugu:</label>
	        <form:select path="uslugaId">
	            <form:option value="" label="Izaberite uslugu"/>
	            <form:options items="${usluge}" itemValue="id" itemLabel="naziv"/>
	        </form:select><br>
	        <form:errors path="uslugaId" cssClass="form-error" color=""/><br>
	        
	        <br>
	        
	        <label for="datum">Datum termina:</label>
			<form:input path="datum" type="date"/>
			<form:errors path="datum" cssClass="form-error" color=""/><br>
	        
	        <br><br>
	        
	        <label>Vreme termina:</label>
	        
	        <form:select path="sat">
			    <form:option value="" label="Sat"/>
			    
			    <c:forEach begin="8" end="19" var="h">
			        <form:option value="${h}">
			            <fmt:formatNumber value="${h}" minIntegerDigits="2"/>:00 
	                </form:option>
			    </c:forEach>
			</form:select>
			<form:errors path="sat" cssClass="form-error" color=""/><br>
	        
			
			<br><br>
			<div class="dugmad">
				<button type="submit" class="dugme1">Zakazi termin</button>
            </div>
			
	
	    </form:form>
	    
	    <c:if test="${not empty errors}">
	        <c:forEach items="${errors}" var="e"> 
		        <p>${e.defaultMessage}</p>
		    </c:forEach>
	    </c:if>
	    
	    <c:if test="${!empty poruka}">
		    <h4>${poruka}</h4>	
		    <hr>
		</c:if>
		<br>
	</div>
</body>
</html>