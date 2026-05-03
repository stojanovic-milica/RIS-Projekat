<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Lista edukacija</title>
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
	    
	    <c:if test="${not empty uspehPoruka}">
            <div style="color: green; border: 1px solid green; padding: 10px;">${uspehPoruka}</div>
        </c:if>
        <c:if test="${not empty greskaPoruka}">
            <div style="color: red; border: 1px solid red; padding: 10px;">${greskaPoruka}</div>
        </c:if>
        
        <br>
        
        <h2>1. Nove dostupne edukacije</h2>
        
        <c:choose>
            <c:when test="${not empty noveDostupne}">
                <table border="1" cellpadding="10">
                    <thead>
                        <tr>
                            <th>Naziv</th>
                            <th>Opis</th>
                            <th>Datum</th>
                            <th>Vreme</th>
                            <th>Ime predavaca</th>
                            <th>Prezime predavaca</th>
                            <th>Cena</th>
                            <th>Slobodnih mesta</th>
                            <th>Akcija</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="edukacija" items="${noveDostupne}">
                            <tr>
                                <td>${edukacija.naziv}</td>
                                <td>${edukacija.opis}</td>
                                <td>${edukacija.datum}</td>
                                <td>${edukacija.sat}:00</td>
                                <td>${edukacija.korisnik.ime}</td>
                                <td>${edukacija.korisnik.prezime}</td>
                                <td>${edukacija.cena} RSD</td>
                                
                                <c:set var="zauzeto" value="${edukacija.prijavas.size()}" />
                                <c:set var="max" value="${edukacija.maxPolaznika}" />
                                <td>${max - zauzeto}</td>
                                
                                <td>
                                <div class="dugmad">
                                    <form action="/Salon/edukacijaController/prijavi" method="post">
                                        <input type="hidden" name="idEd" value="${edukacija.id}">
                                        <button type="submit" class="dugme1">Prijavi se</button>
                                    </form>
                                </div>    
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p>Trenutno nema novih edukacija na koje se mozete prijaviti.</p>
            </c:otherwise>
        </c:choose>
        
        <br><br>
        
        <h2>2. Moje predstojece edukacije</h2>
        
        <c:choose>
            <c:when test="${not empty mojeNezavrsene}">
                <table border="1">
                    <thead>
                        <tr>
                            <th>Naziv</th>
                            <th>Opis</th>
                            <th>Datum</th>
                            <th>Vreme</th>
                            <th>Ime predavaca</th>
                            <th>Prezime predavaca</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="edukacija" items="${mojeNezavrsene}">
                            <tr>
                                <td>${edukacija.naziv}</td>
                                <td>${edukacija.opis}</td>
                                <td>${edukacija.datum}</td>
                                <td>${edukacija.sat}:00</td>
                                <td>${edukacija.korisnik.ime}</td>
                                <td>${edukacija.korisnik.prezime}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p>Niste prijavljeni ni na jednu predstojecu edukaciju.</p>
            </c:otherwise>
        </c:choose>
        
        <br><br>
        
        <h2>3. Završene edukacije</h2>
        
        <c:choose>
            <c:when test="${not empty mojeZavrsene}">
                <table border="1">
                    <thead>
                        <tr>
                            <th>Naziv</th>
                            <th>Opis</th>
                            <th>Datum</th>
                            <th>Vreme</th>
                            <th>Predavac</th>
                            <th>Sertifikat</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="edukacija" items="${mojeZavrsene}">
                            <tr>
                                <td>${edukacija.naziv}</td>
                                <td>${edukacija.opis}</td>
                                <td>${edukacija.datum}</td>
                                <td>${edukacija.sat}:00</td>
                                <td>${edukacija.korisnik.ime} ${edukacija.korisnik.prezime}</td>
                                
                                <td>
                                    <a href="/Salon/edukacijaController/getSertifikat/${edukacija.id}">Preuzmi</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p>Trenutno nemate zavrsenih edukacija na koje ste bili prijavljeni.</p>
            </c:otherwise>
        </c:choose>
	    
	</div>
</body>
</html>