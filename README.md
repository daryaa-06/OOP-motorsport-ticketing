# OOP-motorsport-ticketing

Aplicație desktop implementată cu Java Swing pentru cumpărarea de bilete la o serie de curse din calendarul MotoGP din sezonul 2027.
Datele se păstrează în memorie, fără bază de date.

## Funcționalități

- **Curse:** filtrare după țară, după perioadă sau după preț maxim pe bilet, sortare după dată
- **Harta tribunei:** locurile libere, ocupate, selectate și cele deja puse în coș
- **Bilete:** o zi, la alegere (vineri, sâmbătă, duminică) sau pentru tot weekend-ul de cursă
- **Preț dinamic:** depinde de zi și de cât de plină e tribuna
- **Recomandare de tribună:** după buget și preferințe (vedere la Start/Finish, zona de depășiri, tribuna să fie acoperită)
- **Coș:** eliminarea biletelor, reduceri cumulative (statutul de student aduce o reducere de 15% la întreaga comandă; achiziționarea a minimum 4 bilete intră în categoria biletelor de grup, cu reducere de 10% la întreaga comandă)
- **Plată:** biletele plătite devin o comandă
- **Biletele mele:** vizualizarea biletelor deja achitate; modificarea sau returnarea unui bilet

## Rulare 
 
1. Clonați repository-ul și deschideți proiectul în IntelliJ IDEA.
2. Rulați clasa `Main` din `src`.

## Structură (MVC)

- **model:** logica aplicației (bilete, coș, reduceri, curse, tribune, calculul prețului, recomandarea tribunei)
- **view:** interfața grafică (fereastra principală și tab-urile Curse, Coș și Biletele mele)
- **controller:** legătura dintre interfață și model

## Concepte POO folosite

- **Clasă abstractă:** `Bilet`, extinsă de `BiletOZi` și `BiletWeekend`
- **Interfață:** `Reducere`, implementată de `ReducereStudent` și `ReducereGrup`
- **Polimorfism:** coșul calculează prețul oricărui tip de bilet și aplică orice tip de reducere
- **Excepții:** `ExceptieDateInvalide`, `ExceptieLocIndisponibil`
- **Supraîncărcare:** `adaugaBilet`, `pretCurent`, `filtreazaCurse`
- **Colecții generice:** `ArrayList`, `LinkedHashMap`

## Echipa

- Condurache Daria
- Dobrin Mara - Anastasia
