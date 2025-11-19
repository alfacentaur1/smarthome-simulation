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
3.  **State**: Řídí životní cyklus spotřebičů (`Appliance`) a sportovního vybavení. Každý objekt má vnitřní stav (např. `ApplianceOffState`, `ApplianceOnState`), který definuje jeho chování a dostupné přechody. Vzor odděluje logiku jednotlivých stavů do samostatných tříd, což zjednodušuje kód a zabraňuje např. použití již rozbitého spotřebiče.
4.  **Observer:** Zajišťuje reaktivitu systému. Senzory (`Subject`) automaticky notifikují přihlášené odběratele (`Observer`) o změnách prostředí.
5.  **Visitor:** Odděluje logiku reportování od datových struktur. Umožňuje přidávat nové typy reportů bez zásahu do tříd spotřebičů či obyvatel.
6.  **Strategy:** Pro výpočet ceny energií (`ElectricityPricingStrategy`), umožňující snadnou výměnu algoritmů (např. levný vs. drahý tarif).
7.  **Factory Method:** Zapouzdřuje logiku vytváření instancí spotřebičů a vybavení, což usnadňuje rozšiřování o nové typy.
8.  **Facade (Fasáda):** Poskytuje jednotné a zjednodušené rozhraní pro spouštění komplexních systémových událostí (`BURGLAR_ALARM`, `FIRE_ALARM`), čímž skrývá složitost interakce mezi podsystémy.
9.  **Proxy** (Zástupce): Řídí přístup ke spotřebičům (`Appliance`). `ApplianceProxy` obaluje reálný spotřebič a přidává dodatečnou logiku. Po každém použití kontroluje, zda nedošlo k opotřebení a následné poruše spotřebiče (`ApplianceBrokenState`), a zároveň logguje spotřebu energie.


