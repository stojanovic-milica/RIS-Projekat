<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Prihvati Termina</title>
</head>
<body>

	<div class="meni">
	    <a href="/Salon/uslugaController/nova">Dodajte novu uslugu</a><br><br>
	    <a href="/Salon/edukacijaController/novaUnos">Dodajte novu edukaciju</a><br><br>
	    <a href="/Salon/terminController/nepotvrdjeni">Prihavti termin</a><br><br>
	    
	    <hr> <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
	 </div>
	 <div class="center">
	    <h1>Termini koji cekaju na potvrdu</h1>
	    
	    <c:if test="${not empty poruka}">
	        <p style="color: blue;">${poruka}</p>
	    </c:if>
	
	    <c:choose>
	        <c:when test="${empty terminiZaPotvrdu}">
	            <p>Trenutno nema termina koji cekaju na potvrdu.</p>
	        </c:when>
	        <c:otherwise>
	            <table border="1">
	                <thead>
	                    <tr>
	                    	<th>ID Termina</th>
	                    	<th>Klijent</th>
	                        <th>Usluga</th>
	                        <th>Datum</th>
	                        <th>Vreme</th>
	                        <th>Status</th>
	                        <th>Opcija</th>
	                    </tr>
	                </thead>
	                <tbody>
	                <c:forEach items="${terminiZaPotvrdu}" var="t">
	                
						<tr>
						    <td>${t.id}</td>
						    
							<td>${t.korisnik1.ime} ${t.korisnik1.prezime}</td>
						    
							<td>${t.usluga.naziv}</td>
							
	                        <td>
								${t.datum}
	                        </td>
							
	                        <td>
	                            <c:if test="${t.sat < 10}">0</c:if>${t.sat}
	                            ${formattedSat}:00
	                        </td>
	                        
							<td>
	                            <span style="color: #F47AA9; font-weight: bold;">
	                                ${t.status.name()}
	                            </span>
	                        </td>
	                        
							<td>
	                            <form action="/Salon/terminController/prihvati" method="post">
	                                
	                                <input type="hidden" name="idTermina" value="${t.id}"/>
	                                
	                                <input type="hidden" name="zaposleniId" value="${zaposleniId}"/>
	                                
	                                <button type="submit" style="background-color: #F47AA9">PRIHVATI TERMIN</button>
	                            </form>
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