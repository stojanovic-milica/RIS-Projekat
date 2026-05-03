<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Unos nove usluge</title>
</head>
<body>
	<div class="meni">
	    <a href="/Salon/uslugaController/nova">Dodajte novu uslugu</a><br><br>
	    <a href="/Salon/edukacijaController/novaUnos">Dodajte novu edukaciju</a><br><br>
	    <a href="/Salon/terminController/nepotvrdjeni">Prihavti termin</a><br><br>
	    
	    <hr> <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
	 </div>
	 <div class="center">
	    <h1>Unos nove usluge</h1>
	    
	    <form:form action="/Salon/uslugaController/sacuvaj" method="post" modelAttribute="uslugaDTO">
			
	        <label>Naziv usluge:</label>
	        <input name="naziv" type="text" value="${uslugaDTO.naziv}"/><br><br>
	        <form:errors path="naziv" cssClass="form-error" color=""/><br><br>
	        
	        <label>Opis usluge:</label>
	        <input name="opis" type="text" value="${uslugaDTO.opis}"/><br><br>
	        <form:errors path="opis" cssClass="form-error"/><br><br>
	        
	        <label>Cena (RSD):</label>
	        <input name="cena" type="number" step="0.01" value="${uslugaDTO.cena}"/><br><br>
			<form:errors path="cena" cssClass="form-error"/><br><br>
			
			<div class="dugmad">
	        	<button type="submit" class="dugme1">Sacuvaj uslugu</button><br><br>
	        </div>
		</form:form><br>
	    
	    <c:if test="${!empty poruka}">
	        <h4>${poruka}</h4>	
	        <hr>
	        <c:forEach items="${errors}" var="e">
	            <p>${e.defaultMessage}</p>
	        </c:forEach>
	    </c:if>
	    <br>
	    <br>
	    
	    
    <h2>Trenutne usluge</h2>
    <table border="1">
        <tr>
            <th>Naziv usluge</th>
            <th>Opis</th>
            <th>Cena usluge (RSD)</th>
            <th>Nova cena</th>
            <th>Akcija</th>
            <th>Novi opis</th>
            <th>Akcija</th>
        </tr>
        <c:forEach items="${usluge}" var="usluga">
            <tr>
                <td>${usluga.naziv}</td>
                <td>${usluga.opis}</td>
                <td>${usluga.cena}</td>
                
                <form action="/Salon/uslugaController/izmeniCenu" method="post">
                    <input type="hidden" name="id" value="${usluga.id}" /> 
                    <td>
                        <input name="cena" type="number" step="0.01" min="0.01" required />
                    </td>
                    <td>
                    	<button type="submit" color="black" style="background-color: #F47AA9;">Sacuvaj cenu</button>
                    </td>
                </form>
                
                <form action="/Salon/uslugaController/izmeniOpis" method="post">
                    <input type="hidden" name="id" value="${usluga.id}" /> 
                    <td>
                        <input name="opis" type="text" min="10" max="50" required />
                    </td>
                    <td>
	                    <div class="dugmad">
	                        <button type="submit" style="background-color: #F47AA9;">Sacuvaj opis</button>
	                    </div>
                    </td>
                </form>
            </tr>
        </c:forEach>
    </table>
    
    <c:if test="${!empty porukaUspeh}">
        <h4>${porukaUspeh}</h4>	
    </c:if>
    <c:if test="${!empty porukaGreska}">
        <h4>${porukaGreska}</h4>	
   </c:if>
    </div>
</body>
</html>