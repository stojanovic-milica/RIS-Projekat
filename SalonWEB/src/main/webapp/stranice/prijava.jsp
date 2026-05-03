<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Prijava stranica</title>
</head>
<body>

	<div class="meni">
		<a href="/Salon/stranice/oNama.jsp">O nama</a><br><br>
		<a href="/Salon/uslugaController/cenovnik">Pregled usluga</a><br><br>
	    <a href="/Salon/edukacijaController/pregledEdukacija">Pregled edukacija</a><br><br>
	    
	 </div>
	 <div class="center">
		<h2>Prijava</h2>
		
		<c:if test="${not empty registracijaUspeh}">
	    	<p style="color: green; font-weight: bold;">
	        	${registracijaUspeh}
	    	</p>
    	</c:if>
    	
    	<c:if test="${not empty greskaPrijava}">
	        <p style="color: red; font-weight: bold;">
	            ${greskaPrijava}
	        </p>
  	    </c:if>
    
	    <c:if test="${param.error != null}">
	        <p style="color: red; font-weight: bold;">
	            Pogresno korisnicko ime ili lozinka.
	        </p>
	    </c:if>

    	
		<form action="${pageContext.request.contextPath}/login" method="post">
			<table>
				<tr>
					<td>Korisnicko ime:</td>
					<td><input type="text" name="username"
						placeholder="Unesite korisnicko ime" required"></td>
				</tr>
				<tr>
					<td>Sifra:</td>
					<td><input type="password" name="password"
						placeholder="Unesite sifru" required"></td>
				</tr>
				<tr>
					<td><input type="hidden" name="${csrf.parameterName}"
								value="${csrf.token}"/></td>
					<td>
						<div class="dugmad">
							<input type="submit" value="Prijava" class="dugme2">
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
		<br><br>
		
		<div class="dugmad">
			<a href="/Salon/auth/registracijaKorisnik" class="dugme1">Registrujte se</a>
		</div>
	</div>
</body>
</html>