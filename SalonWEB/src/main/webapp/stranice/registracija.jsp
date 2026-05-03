<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Registracija novog korisnika</title>
</head>
<body>
	<div class="meni">
		<a href="/Salon/stranice/oNama.jsp">O nama</a><br><br>
	    <a href="/Salon/uslugaController/cenovnik">Pregled usluga</a><br><br>
	    <a href="/Salon/edukacijaController/pregledEdukacija">Pregled edukacija</a><br><br>
	    
	 </div>
	 <div class="center">
	    <h2>Registracija</h2>
	    
	    <c:if test="${not empty registracijaUspeh}">
    	<p>
        	${registracijaUspeh}
    	</p>
		</c:if>
	    
	    <c:if test="${not empty lozinkaGreska}">
            <p>${lozinkaGreska}</p>
        </c:if>
        <c:if test="${not empty emailGreska}">
            <p>${emailGreska}</p>
        </c:if>
        <c:if test="${not empty korisnickoImeZauzeto}">
            <p>${korisnickoImeZauzeto}</p>
        </c:if>
		
		<form action="/Salon/auth/registruj" method="post">
			<table>
	            <tr>
	                <td>Ime:</td>
	                <td><input type="text" name="ime"
	                    placeholder="Unesite ime" value="${registracijaDTO.ime}"></td>
	                    
	            </tr>
	            <tr>
	                <td>Prezime:</td>
	                <td><input type="text" name="prezime"
	                    placeholder="Unesite prezime" value="${registracijaDTO.prezime}"></td>
	            </tr>
	            <tr>
					<td>E-mail:</td>
					<td><input type="email" name="email"
						placeholder="Unesite e-mail" value="${registracijaDTO.email}"></td>
				</tr>
				<tr>
					<td>Korisnicko ime:</td>
					<td><input type="text" name="korisnickoIme"
						placeholder="Unesite korisničko ime" value="${registracijaDTO.korisnickoIme}"></td>
				</tr>
				<tr>
					<td>Sifra:</td>
					<td><input type="password" name="lozinka"
						placeholder="Unesite šifru"></td>
				</tr>
	            <tr>
					<td>Potvrda sifre:</td>
					<td><input type="password" name="potvrdaLozinke"
						placeholder="Potvrdite šifru""></td>
				</tr>
				<tr>
					<td><input type="hidden" name="${_csrf.parameterName}"
								value="${_csrf.token}"/></td>
					<td>
						<div class="dugmad">
							<input type="submit" value="Registrujte se" class="dugme2">
						</div>
					</td>
				</tr>
			</table><br><br>
			
			<c:if test="${!empty poruka}">
				<h4>${poruka}</h4>	
				----------------------------
				<c:forEach items="${errors}" var="e">
					<p>${e.defaultMessage}</p>
				</c:forEach>
			</c:if>
	        
		</form>
		
		<div class="dugmad">
            <a href="/Salon/auth/prijaviSeLink" class="dugme1">Prijavi se</a>
		</div>
		        	
	</div>
</body>
</html>