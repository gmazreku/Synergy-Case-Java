# Överlämning

Skriv kort, som till en kollega. Punktform går bra.

## Ärende 1: Buggen
**Vad var orsaken?**
- Lagerkontrollen i checkout jämförde varje rad i varukorgen för sig med lagret, inte totalt antal per produkt.
- Lägger kunden till samma produkt i flera omgångar (t.ex. 1 st, sedan 2 st) hamnar den på två rader. Varje rad klarar kontrollen, men tillsammans blir det fler än lagret och saldot blir negativt.
- Kundtjänst la till 3 st på en gång, alltså en rad, och då fick de felmeddelandet som vanligt. Därför gick det inte att återskapa varje gång.

**Hur rättade du den, och varför på just det sättet?**
- Jag kollade igenom alla klasser och försökte hitta checkout metoden, när jag hittade den i OrderService klassen så såg jag att den kontrollerade på fel sätt. Så jag tyckte att kontrollera med Map innan det jämförs med lagret var rätt sätt, så jag skrev om lite kod i den metoden.(Kommenterat i koden)
- Map använde jag för att räkna ihop totalt antal per produkt, även om samma produkt ligger på flera rader i varukorgen. Checkout är sista steget innan lagret ändras, så det är där kontrollen måste vara rätt.
- Sen la jag till test i OrderServiceTest som lägger till samma produkt i två omgångar och kollar  att checkout misslyckas och lagret är orört.

## Ärende 2: Rabattkoder
**Vilka antaganden gjorde du?**
- Koderna anges i procent, JUL20 = 20 %.
- En rabattkod per varukorg. Fel kod eller en andra kod ger felmeddelande.
- Koden är inte skiftlägeskänslig (jul20 = JUL20).
- Rabatten gäller bara varorna, inte frakten.
- Fri frakt räknas på summan efter rabatt (500 kr eller mer).
- Koderna är hårdkodade i Store (JUL20, JUL40).
- Samma kod kan användas igen i en ny varukorg, eftersom det saknas kundkonton.

**Vad byggde du?**
- Ny modell DiscountCode (code + percent), koderna ligger i Store.
- Cart kan hålla en rabattkod.
- Ny endpoint: POST /carts/{id}/discount med { "code": "JUL20" }. Finns i requests.http.
- Checkout räknar ut rabatten och visar discountCode och discount på ordern.

## Vad hann du inte, eller valde bort?
- Automatiska tester för rabattkoderna. Testat manuellt via requests.http.
- "En gång per kund" – kräver kundkonton, behöver stämmas av med Sara.
- Admin-stöd för att lägga till/ta bort koder.

## Vad märkte du i koden?
Något du tycker är bra, något som ser konstigt ut eller som du skulle ändra, och en fråga du skulle vilja ställa till den som skrev koden.

- Bra: Koden var väldigt tydlig och lätt att läsa och undersöka.
- Konstigt: addItem skapar en ny rad varje gång i stället för att öka antalet på en befintlig rad, och det gjorde buggen möjlig.
- Fråga: Är BigDecimal.ZERO bästa användningen för de instansvariablerna? Jag har personligen aldrig använt det.

## AI och andra hjälpmedel
Vad använde du till exempel ChatGPT, Copilot eller Google till? Var det något förslag du valde bort?
- Jag använde Claude som handledare när jag körde fast, till exempel i vilken ordning jag skulle köra requesten för att se felet med minus saldot. Samt för att hjälpa mig hur jag ska skriva testen.

## Tid
Ungefär hur lång tid lade du totalt?

- Jag la ca 30 min på första ärendet och ca 60 på ärende 2 då jag valde att göra lite extra.