<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>O nama</title>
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
		<h1>Dobrodošli u Salon lepote!</h1><br><br>
	 		
	 		<p class="paragraf">
                   Mi smo ekipa posvecena Vasem dobrom raspolozenju i blistavom izgledu. U Salonu verujemo da lepota pocinje opustanjem, zato smo stvorili prijatno mesto gde mozete da zaboravite na obaveze i prepustite se nasim rukama.
            </p>
        
            <p class="paragraf">
                    Nas salon nudi sirok spektar usluga, pazljivo biranih da zadovolje sve Vase estetske i edukativne potrebe. Pored klasicnih tretmana tela i lica koji garantuju relaksaciju i vidljive rezultate, kao sto su profesionalna masaza i depilacija celog tela, specijalizovani smo i za popularne tretmane definisanja izgleda: Lash lift i Brow lift. Za postizanje savrsenog tena, nudimo i uslugu Sprej ten.
            </p>
            
            <p class="paragraf">
                   Takodje, za sve one koji zele da udju u svet lepote, organizujemo strucne edukacije i kurseve. Mozete steci prakticna znanja iz oblasti manikira i pedikira, sminkanja i pravilnog pilinga tela. Posetite nas Cenovnik u meniju i zakazite svoj termin za tretman ili obuku vec danas!
            </p>
            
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