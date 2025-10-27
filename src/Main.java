/*
🚀 Zadatak za Vježbu: Kalkulator putovanja planetima
Cilj ovog programa je izračunati simuliranu cijenu jednosmjernog putovanja na određeni planet i primijeniti popuste na temelju korisnikovog statusa vjernosti i dobi.
📝 Zahtjevi programa
1.	Prikupljanje unosa: Zatražite od korisnika da unese sljedeće tri stavke:
 	Odredišni planet (Jedan znak: 'M' za Mars, 'J' za Jupiter, 'S' za Saturn).
 	Status vjernosti (Jedan znak: 'G' za Zlatni, 'S' za Srebrni, 'N' za Nikakav/Nema).
 	Dob (Cijeli broj/Integer).
2.	Izračun osnovne cijene (switch naredba):
 	Koristite switch naredbu na znaku za Odredišni planet kako biste odredili osnovnuCijenu putovanja:
	case 'M' (Mars): Osnovna cijena = €50.000
	case 'J' (Jupiter): Osnovna cijena = €80.000
	case 'S' (Saturn): Osnovna cijena = €120.000
	default: Ispišite poruku o pogrešci, postavite cijenu na €0 i preskočite daljnje izračune.
3.	Popust za vjernost (if...else naredba):
 	Koristite if...else naredbu na znaku za Status vjernosti (primjenjuje se na osnovnuCijenu):
	Ako je status 'G' (Zlatni): Primijenite 15% popusta.
	Ako je status 'S' (Srebrni): Primijenite 10% popusta.
	Ako je status 'N' (Nikakav): Primijenite bez popusta (0%).
4.	Bonus popust na temelju dobi (if naredba):
 	Koristite konačnu, zasebnu if naredbu (ili dvije) za primjenu dodatnog, nekumulativnog popusta na temelju Dobi:
	if je dob manja od 16: Primijenite dodatnih €5.000 popusta (Popust za djecu).
	else if je dob veća od 60: Primijenite dodatnih €2.000 popusta (Popust za seniore).
5.	Ispis rezultata: Ispišite početnu osnovnuCijenu, ukupan iznos ušteđen popustima i konačnu izračunatu cijenu putovanja.
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Odaberite odrediste upisivanjem imena ili pocetnog slova odredista.\r\nPonudjena odredista su:\r\nMars\r\nJupiter\r\nSaturn");
        String odredisteUserInput = scanner.nextLine();
        char odrediste;
        if (!odredisteUserInput.isEmpty()) {
            odrediste = odredisteUserInput.trim().toUpperCase().charAt(0);
        } else {
            odrediste = 'X';
        }


        int osnovnaCijena;
        switch (odrediste) {
            case 'M':
                osnovnaCijena = 50_000;
                break;
            case 'J':
                osnovnaCijena = 80_000;
                break;
            case 'S':
                osnovnaCijena = 120_000;
                break;
            default:
                osnovnaCijena = 0;
                System.out.println("Neispravno odrediste! Cijena: " + osnovnaCijena + "€.");
        }


        if (osnovnaCijena != 0) {


            System.out.println("Navedite steceni status vjernosti (ukoliko ga posjedujete) upisivanjem imena statusa ili pocetnog slova:\r\nGold\r\nSilver");
            String statusUserInput = scanner.nextLine();
            char status;
            if (!statusUserInput.isEmpty()) {
                char statusChar = statusUserInput.trim().toUpperCase().charAt(0);
                status = (statusChar == 'G' || statusChar == 'S') ? statusChar : 'N';
            } else {
                status = 'N';
            }


            int i = 0;
            int dob;
            do {
                String pitanje = (i == 0) ? "Unesite svoju starosnu dob:" : "Neispravan unos! Unesite ispravanu starosnu dob:";
                System.out.println(pitanje);
                dob = scanner.nextInt();
                i++;
            } while (dob < 0);


            double konacnaCijena = osnovnaCijena;
            if (status == 'G') {
                konacnaCijena *= 0.85;
            } else if (status == 'S') {
                konacnaCijena *= 0.90;
            }

            if (dob < 16) {
                konacnaCijena -= 5000;
            } else if (dob > 60) {
                konacnaCijena -= 2000;
            }

            double ukupanPopust = osnovnaCijena - konacnaCijena;
            System.out.println("Osnovna cijena putovanja je: " + osnovnaCijena + "€.\r\nNa temelju svojeg statusa vjernosti i dobi ostvarili ste ukupan popust od: " + ukupanPopust + "€.\r\nKonacna cijena Vaseg putovanja iznosi: " + konacnaCijena + "€.");
        }
    }
}