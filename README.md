# 🏠 Specifikace systémových požadavků – Smart Home System

Tento dokument definuje funkční a nefunkční požadavky na systém simulace chytré domácnosti.

## 1. Funkční požadavky (Functional Requirements)

### F1: Konfigurace a struktura domu
* **Plochá hierarchie:** Systém modeluje dům jako jeden celek obsahující sadu místností (`Room`), bez dělení na patra.
* **Entity:** V místnostech se nachází:
    * **Spotřebiče (`Appliance`):** Zařízení se stavy a spotřebou (např. lednička, žaluzie).
    * **Senzory (`Sensor`):** Prvky monitorující prostředí (teplota, vítr, kouř).
    * **Sportovní vybavení (`SportsEquipment`):** Pomůcky pro aktivitu obyvatel.
* **Role:** Dům obývají členové domácnosti (`HouseHoldMember`) s definovanými rolemi (např. Táta, Máma, Dítě, Pes) a specifickou sadou povolených akcí.

### F2: Simulace a běh času
* **Diskrétní simulace:** Čas v simulaci plyne v diskrétních krocích (ticích).
* **Update Loop:** V každém kroku entity aktualizují svůj stav (spotřeba energie, opotřebení) a obyvatelé se rozhodují o další akci.
* **Autonomie:** Obyvatelé se chovají autonomně na základě svých potřeb a příchozích událostí.

### F3: Zpracování událostí a Prioritizace
* **Generování událostí:** Události vznikají nahodile (senzory, potřeby obyvatel) nebo deterministicky (porucha zařízení).
* **Kritické události (Alarmy):** Systém umožňuje centralizované spuštění komplexních poplachů (Požár, Zloděj) přes zjednodušené rozhraní (**Fasáda**), které automaticky aktivuje všechny relevantní bezpečnostní složky (sirény, odemčení dveří, volání záchranných složek).
* **Prioritní fronta úkolů:** Každý člen domácnosti má vlastní **Priority Queue** (`todoList`). Kritické události (např. `REPAIR_NEEDED` při rozbití spotřebiče nebo `FIRE_ALARM`) mají nejvyšší prioritu a jsou řešeny přednostně před běžnými aktivitami.

### F4: Životní cyklus zařízení a správa dat
* **Opotřebení a poruchy:** Používání spotřebičů snižuje jejich životnost. Při dosažení nulové životnosti se spotřebič přepne do stavu `ApplianceBrokenState` a vygeneruje prioritní požadavek na opravu.
* **Optimalizace a Logování:** U vybraných senzorů systém využívá **Proxy**, které optimalizuje přístup k datům (cachování naměřených hodnot pro snížení zátěže) a automaticky loguje přístupy pro auditní účely, aniž by se měnila vnitřní logika senzoru.

### F5: Reporting
Systém po skončení simulace generuje reporty pomocí visitorů:
1.  **House Configuration Report:** Přehled struktury a vybavení domu.
2.  **Activity Report:** Seznam akcí vykonaných jednotlivými členy.
3.  **Event Report:** Statistiky výskytu událostí.
4.  **Consumption Report:** Celková spotřeba energií a finanční náklady.

---

## 2. Nefunkční požadavky (Technické řešení)

Architektura systému je založena na **objektově orientovaném návrhu (OOP)** a prokazatelně využívá následující **návrhové vzory (Design Patterns)**:

### NF1: Použité návrhové vzory
1.  **Priority Queue:** Klíčový mechanismus pro řazení úkolů v `todoList` obyvatel. Zajišťuje, že urgentní eventy (rozbití, alarmy) jsou vyřešeny jako první.
2.  **Builder:** Třída `HouseBuilder` s fluent interface pro přehlednou a postupnou inicializaci domu a jeho místností.
3.  **State**: Řídí životní cyklus spotřebičů (`Appliance`) a sportovního vybavení. Každý objekt má vnitřní stav (např. `ApplianceOffState`, `ApplianceOnState`), který definuje jeho chování a dostupné přechody. Vzor odděluje logiku jednotlivých stavů do samostatných tříd, což zabraňuje např. použití již rozbitého spotřebiče.
4.  **Observer:** Zajišťuje reaktivitu systému. Senzory (`Subject`) automaticky notifikují přihlášené odběratele (`Observer`) o změnách prostředí.
5.  **Visitor:** Odděluje logiku reportování od datových struktur. Umožňuje přidávat nové typy reportů bez zásahu do tříd spotřebičů či obyvatel.
6.  **Strategy:** Řídí logiku spotřeby energie (`PowerConsumptionStrategy`) a umožňuje automatické přepnutí do úsporného režimu při vysokém odběru.
7.  **Factory Method:** Zapouzdřuje logiku vytváření instancí spotřebičů a vybavení, což usnadňuje rozšiřování o nové typy.
8.  **Facade (Fasáda):** Poskytuje jednotné a zjednodušené rozhraní pro spouštění komplexních systémových událostí (`BURGLAR_ALARM`, `FIRE_ALARM`), čímž skrývá složitost interakce mezi podsystémy.
9.  **Proxy** (Zástupce): Dočasný zástupce vznikající pouze při použití `Appliance`. Detekuje poruchy a automaticky vytváří prioritní požadavek na opravu.


## Objektový model
![img.png](img.png)

## Use Case Diagram
![img_1.png](img_1.png)

## 3. Uživatelská příručka
Javadoc: https://alfacentaur1.github.io/omo_objectModel/

### Koncept simulace
Tato aplikace je **diskrétní simulace založená na krocích (ticích)**. Simulace neprobíhá "spojitě" v čase, ale v konkrétních krocích.
* **1 Tik** představuje časovou jednotku definovanou uživatelem.
* Je na Vás, zda 1 tik odpovídá 1 minutě, 15 minutám nebo 1 hodině.
* **Důležité:** Všechny konfigurační parametry (spotřeba energie, trvání simulace) musí být sladěny s Vámi zvolenou časovou jednotkou.

**Tip pro ladění času:**
Pro jemné doladění časové jednotky doporučujeme po spuštění simulace zkontrolovat soubor `activity.txt`. Zde uvidíte, kolik akcí jednotliví členové domácnosti vykonali. Pokud se vám zdá, že toho stihli příliš málo nebo naopak nereálně mnoho na Vámi zamýšlený časový úsek (např. 1 den), upravte délku trvání simulace.

### Přizpůsobení simulace
Chcete-li simulaci přizpůsobit vašemu konkrétnímu scénáři, budete muset upravit specifické Java soubory ve zdrojovém kódu.

#### 1. Změna délky simulace
Chcete-li změnit, jak dlouho simulace běží, upravte hlavní smyčku simulace.
* **Soubor:** `src/main/java/.../simulation/StartSimulation.java`.
* **Akce:** Změňte podmínku smyčky (např. `for (int i = 0; i < 100; i++)`).
    * *Příklad:* Pokud se rozhodnete, že 1 tik = 1 hodina a chcete simulovat týden, nastavte smyčku na `24 * 7 = 168` tiků.

#### 2. Úprava spotřeby energie
Spotřeba energie se počítá za jeden tik. Tyto hodnoty musíte upravit podle toho, co pro vás "1 tik" představuje.
* **Soubor:** Konkrétní třídy spotřebičů (např. `src/main/java/.../concreteAppliances/Fridge.java`, `AlarmSystem.java` atd.).
* **Akce:** Upravte statickou konstantu (např. `ALARM_POWER_CONSUMPTION`).
    * *Logika:* Pokud 1 tik = 1 hodina, zadejte spotřebu zařízení v kWh. Pokud 1 tik = 1 minuta, vydělte hodinovou spotřebu 60.
    * **Poznámka k ladění (Fine Tuning):** Mějte na paměti, že spotřebiče typu **Lednice (`Fridge`)** a **Alarm (`AlarmSystem`)** jsou zapnuté **nepřetržitě (24/7)**. Jejich spotřeba se tedy započítává v každém tiku simulace, na rozdíl od ostatních zařízení, která spotřebovávají energii pouze při aktivním používání.

#### 3. Práh úspory energie (Power Saving Threshold)
Systém automaticky přepne spotřebiče do úsporného režimu, pokud celková spotřeba překročí určitý limit.
* **Soubor:** `src/main/java/.../abstractEntities/Appliance.java`
* **Akce:** Upravte `private static final int POWER_SAVING_THRESHOLD = 25;`.
    * Upravte tuto hodnotu tak, aby odpovídala měřítku vaší simulace (např. zvyšte ji, pokud simulujete velké sídlo se spotřebiči s vysokou spotřebou).

### Průvodce konfiguračním souborem (`config.txt`)
Simulace načítá strukturu domu ze souboru `config.txt`. Soubor používá formát podobný CSV. Níže jsou uvedena podporovaná klíčová slova a jejich povinné parametry.

**Obecná pravidla:**
* Každý řádek představuje jednu entitu.
* Parametry jsou odděleny čárkami `,`.
* Entity jsou přidány do naposledy definované místnosti (`ROOM`).
* **Unikátní názvy:** Dvě entity (ať už jde o spotřebiče, místnosti nebo osoby) **nesmí mít stejný název**. Názvy musí být v rámci celého domu unikátní, aby nedocházelo ke kolizím v reportech a vyhledávání.

**Klíčová slova:**

1.  **ROOM (Místnost)**
    * Definuje nový kontext místnosti. Všechny následující položky jsou umístěny zde, dokud není definována nová ROOM.
    * Formát: `ROOM, [Název místnosti], [Velikost v metrech čtverčních]`
    * *Příklad:* `ROOM, Kitchen, 25`
    * **Důležité:** Pro správnou funkčnost globálních událostí (jako je požár nebo vloupání) musí konfigurace obsahovat místnosti s názvy **`Garden`** (Zahrada) a **`Living Room`** (Obývák). Tyto místnosti slouží jako výchozí body pro generování těchto událostí.

2.  **MEMBER (Člen domácnosti)**
    * Přidá osobu nebo zvíře do místnosti.
    * Formát: `MEMBER, [Role v rodině], [Jméno], [Věk]`
    * *Podporované role v rodině:* `Dad`, `Mom`, `Son`, `Daughter`, `Granny`, `Pet`
    * *Příklad:* `MEMBER, Mom, Alice, 40`

3.  **APPLIANCE (Spotřebič)**
    * Přidá elektrický spotřebič.
    * Formát: `APPLIANCE, [Typ], [Název], [Výrobce], [Model]`
    * *Podporované typy:* `fridge`, `heating`, `coffeemachine`, `blinds`, `alarmsystem`, `door`, `lightningsystem`, `petfeeder`, `ventilation`, `wateringsystem`.
    * *Příklad:* `APPLIANCE, fridge, MainFridge, Samsung, CoolMax`

4.  **SENSOR (Senzor)**
    * Přidá senzor do místnosti.
    * Formát: `SENSOR, [Typ], [Název], [Výrobce]`
    * *Podporované typy:* `SmokeSensor`, `TimeSensor`, `TemperatureInsideSensor`, `LightSensor`, `HumiditySensor`, `WindSensor`, `MoveSensor`.
    * *Příklad:* `SENSOR, SmokeSensor, SmokeDetector, Basic`

5.  **EQUIPMENT (Vybavení)**
    * Přidá sportovní vybavení (neelektrické).
    * Formát: `EQUIPMENT, [Typ], [Název], [Výrobce], [SpecifickýParametr]`
    * *Podporované typy:* `dumbbells`, `treadmill`, `pullupbar`, `jogamat`, `hangboard`.
    * *Příklad:* `EQUIPMENT, dumbbells, Dumbbells, Decathlon, 5kg`
    *   *Podporované typy:* `SmokeSensor`, `TimeSensor`, `TemperatureInsideSensor`, `LightSensor`, `HumiditySensor`, `WindSensor`, `MoveSensor`.
    *   *Příklad:* `SENSOR, SmokeSensor, SmokeDetector, Basic`

5.  **EQUIPMENT (Vybavení)**
    *   Přidá sportovní vybavení (neelektrické).
    *   Formát: `EQUIPMENT, [Typ], [Název], [Výrobce], [SpecifickýParametr]`
    *   *Podporované typy:* `dumbbells`, `treadmill`, `pullupbar`, `jogamat`, `hangboard`.
    *   *Příklad:* `EQUIPMENT, dumbbells, Dumbbells, Decathlon, 5kg`
