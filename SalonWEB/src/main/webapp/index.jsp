<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" type="text/css" href="/Salon/styles/style.css">
<meta charset="UTF-8">
<title>Salon Lepote</title>
</head>
<body>
	
	<div class="meni">
		<a href="/Salon/stranice/oNama.jsp">O nama</a><br><br>
	    <a href="/Salon/uslugaController/cenovnik">Pregled usluga</a><br><br>
	    <a href="/Salon/edukacijaController/pregledEdukacija">Pregled edukacija</a><br><br>
	    
	 </div>
	 
	 <div class="center">
            <h1>Dobrodošli u Salon lepote!</h1>

            <div class="usluge-sekcija">
                <h2>Naš Spektar Usluga</h2>
                
                <p class="paragraf">
                    Dobrodošli u naš kutak posvećen lepoti i profesionalnom usavršavanju. Naš salon nudi opsežne edukacije i kurseve za sve one koji žele da ovladaju tehnikama u beauty industriji. U ponudi su stručni kursevi za osnove rada manikira i pedikira, kao i obuke za šminkanje i pravilno izvođenje pilinga tela. Kroz naše edukacije, stičete neophodna teorijska i praktična znanja za samostalan rad.
                </p>
        
                <p class="paragraf">
                    Pored edukativnog programa, fokusirani smo na vrhunske tretmane tela i lica koji garantuju relaksaciju i vidljive rezultate. Naše klijentkinje najčešće biraju profesionalnu masažu celog tela i depilaciju celog tela. Za definisan izgled tu su i popularni tretmani kao što su Lash lift i Brow lift, kao i opcija za Sprej ten. Posetite nas i prepustite se rukama naših iskusnih stručnjaka!
                </p>
        
                <p class="paragraf">
                    Za detaljan cenovnik i slobodne termine, posetite naš Cenovnik u meniju.
                </p>
                
                <p class="paragraf">Radi pristupu vecem broju usluga, molimo prijavite se ili registrujte.</p><br><br>
                
                <div class="dugmad">
                    <a href="/Salon/auth/prijaviSeLink" class="dugme1">Prijavi se</a>
                    <a href="/Salon/auth/registracijaKorisnik" class="dugme1">Registrujte se</a>
                </div>
            </div>
        </div>
</body>
</html>