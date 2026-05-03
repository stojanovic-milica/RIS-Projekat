<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Unos nove edukacije</title>
</head>
<body>
	<div class="meni">
	    <a href="/Salon/uslugaController/nova">Dodajte novu uslugu</a><br><br>
	    <a href="/Salon/edukacijaController/novaUnos">Dodajte novu edukaciju</a><br><br>
	    <a href="/Salon/terminController/nepotvrdjeni">Prihavti termin</a><br><br>
	    
	    <hr> <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
	</div> 
	<div class="center">
	    <h1>Unos nove edukacije</h1>
	    
	    <form:form action="/Salon/edukacijaController/sacuvaj" method="post" modelAttribute="edukacijaDTO">
			
	        <label>Naziv edukacije:</label>
	        <form:input path="naziv" type="text" /><br>
	        <form:errors path="naziv" cssClass="form-error" color=""/><br>
	        
	        <label>Opis edukacije:</label>
	        <form:textarea path="opis" rows="5" cols="40"/><br>
	        <form:errors path="opis" cssClass="form-error" color=""/><br>
	        
	        <label>Cena (RSD):</label>
	        <form:input path="cena" type="number" step="0.01" /><br>
			<form:errors path="cena" cssClass="form-error" color=""/><br>
	        
	        <label for="datum">Datum termina:</label>
			<form:input path="datum" type="date"/>
			<form:errors path="datum" cssClass="form-error" color=""/><br>
	        
	        <label>Vreme termina:</label>
	        
	        <form:select path="sat">
			    <form:option value="" label="Сат"/>
			    
			    <c:forEach begin="8" end="19" var="h">
			        <form:option value="${h}">
			            <fmt:formatNumber value="${h}" minIntegerDigits="2"/>:00 
	                </form:option>
			    </c:forEach>
			</form:select><br>
			<form:errors path="sat" cssClass="form-error" color=""/><br>
	        
	        
	        <label>Max polaznika:</label>
	        <form:input path="maxPolaznika" type="number" /><br>
			<form:errors path="maxPolaznika" cssClass="form-error" color=""/><br><br>
	               
			<button type="submit" class="dugme1">Sacuvaj edukaciju</button><br>
		</form:form>
	    
	    <c:if test="${!empty poruka}">
	        <h4>${poruka}</h4>	
	        <hr>
	        <c:forEach items="${errors}" var="e"> 
	            <p>${e.defaultMessage}</p>
	        </c:forEach>
	    </c:if>
	    <br>
	    
	    <h2>Trenutne edukacije</h2>
	    <table border="1">
			<tr>
				<th>Naziv edukacije</th>
				<th>Cena</th>
				<th>Datum</th>
				<th>Vreme</th>
				<th>Max polaznika</th>
				<th>Ime predavaca</th>
				<th>Prezime predavaca</th>
                <th>Izvestaj</th>
                <th>Izbrisi</th>
			</tr>
			<c:forEach items="${edukacije}" var="edukacija">
				<tr>
					<td>${edukacija.naziv}</td>
					<td><fmt:formatNumber value="${edukacija.cena}" type="currency" currencySymbol="RSD"/></td>
					<td>${edukacija.datum}</td>
					<td>${edukacija.sat}</td>
					<td>${edukacija.maxPolaznika}</td>
					<td>${edukacija.korisnik.ime}</td>
					<td>${edukacija.korisnik.prezime}</td>
                    
                    <td>
					    <form action="/Salon/edukacijaController/preuzmiIzvestajEdukacije" method="post" target="_blank">
					        
					        <input type="hidden" name="edukacija" value="${edukacija.id}"> 
					        
					        <button type="submit" style="background-color: #F47AA9;">Preuzmi</button>
					    </form>
					</td>
                    <td>
                    	<form action="/Salon/edukacijaController/obrisiEdukaciju/${edukacija.id}" method="post"> 
    					    <button type="submit" style="background-color: #F47AA9;">Obrisi</button>
  					 	</form>
                    </td>
                    </tr>
			</c:forEach>
		</table>
		
		<c:if test="${!empty porukaUspeh}">
	        <h4>${porukaUspeh}</h4>	
	    </c:if>
	    <c:if test="${!empty porukaGreska}">
	        <h4>${porukaUspeh}</h4>	
	    </c:if>
        
        <h2>Statistika ukupne zarade po predavacu na osnovu edukacija</h2>
		<table border="1">
		    <tr>
		        <th>ID</th>
		        <th>Ime i prezime</th>
		        <th>Ukupna zarada</th>
		        <th>Procenat</th>
		    </tr>
		    <c:forEach items="${statistikaZarade}" var="red">
		        <tr>
		            <td>${red.idZaposlenog}</td>
		            <td>${red.ime} ${red.prezime}</td> 
		            <td>
					    Ukupna zarada: 
					     ${red.ukupnaZarada} RSD
					</td>
					<td>
						<fmt:formatNumber value="${red.procenat}" pattern="#,##0.00" /> %
					</td>
		        </tr>
		    </c:forEach>
		</table>
    </div>    
	</body>
</html>