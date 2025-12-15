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

## 3. User Manual

### Simulation Concept
This application is a **discrete tick-based simulation**. This means time does not flow continuously but in specific steps (ticks).
*   **1 Tick** represents a unit of time defined by you (the user).
*   It is up to you to decide if 1 tick equals 1 minute, 15 minutes, or 1 hour.
*   **Important:** All configuration parameters (power consumption, duration) must be aligned with your chosen time unit.

### Customizing the Simulation
To tailor the simulation to your specific scenario, you will need to modify specific Java files in the source code.

#### 1. Changing Simulation Duration
To change how long the simulation runs, modify the main simulation loop.
*   **File:** `src/main/java/.../simulation/StartSimulation.java` (or the file containing your `main` method).
*   **Action:** Change the loop condition (e.g., `for (int i = 0; i < 100; i++)`).
    *   *Example:* If you decide 1 tick = 1 hour and you want to simulate a week, set the loop to `24 * 7 = 168` ticks.

#### 2. Adjusting Power Consumption
Power consumption is calculated per tick. You must adjust these values based on what "1 tick" represents to you.
*   **File:** Specific concrete appliance classes (e.g., `src/main/java/.../concreteAppliances/Fridge.java`, `AlarmSystem.java`, etc.).
*   **Action:** Modify the static constant (e.g., `ALARM_POWER_CONSUMPTION`).
    *   *Logic:* If 1 tick = 1 hour, enter the device's kWh consumption. If 1 tick = 1 minute, divide the hourly consumption by 60.

#### 3. Power Saving Threshold
The system automatically switches appliances to a power-saving strategy if total consumption exceeds a certain limit.
*   **File:** `src/main/java/.../abstractEntities/Appliance.java`
*   **Action:** Modify `private static final int POWER_SAVING_THRESHOLD = 25;`.
    *   Adjust this value to fit the scale of your simulation (e.g., increase it if you are simulating a large mansion with high-consumption devices).

### Configuration File Guide (`config.txt`)
The simulation loads the house structure from `config.txt`. The file uses a CSV-like format. Below are the supported keywords and their required parameters.

**General Rules:**
*   Each line represents one entity.
*   Parameters are separated by commas `,`.
*   Entities are added to the last defined `ROOM`.

**Keywords:**

1.  **ROOM**
    *   Defines a new room context. All subsequent items are placed here until a new ROOM is defined.
    *   Format: `ROOM, [Room Name], [Size]`
    *   *Example:* `ROOM, Kitchen, 25`

2.  **MEMBER**
    *   Adds a person or pet to the room.
    *   Format: `MEMBER, [Role], [Name], [Age]`
    *   *Example:* `MEMBER, Mom, Alice, 40`

3.  **APPLIANCE**
    *   Adds an electrical appliance.
    *   Format: `APPLIANCE, [Type], [Name], [Manufacturer], [Model]`
    *   *Supported Types:* `fridge`, `heating`, `coffeemachine`, `blinds`, `alarmsystem`, `door`, `lightningsystem`, `petfeeder`, `ventilation`, `wateringsystem`.
    *   *Example:* `APPLIANCE, fridge, MainFridge, Samsung, CoolMax`

4.  **SENSOR**
    *   Adds a sensor to the room.
    *   Format: `SENSOR, [Type], [Name], [Manufacturer]`
    *   *Supported Types:* `SmokeSensor`, `TimeSensor`, `TemperatureInsideSensor`, `LightSensor`, `HumiditySensor`, `WindSensor`, `MoveSensor`.
    *   *Example:* `SENSOR, SmokeSensor, SmokeDetector, Basic`

5.  **EQUIPMENT**
    *   Adds sports equipment (non-electrical).
    *   Format: `EQUIPMENT, [Type], [Name], [Manufacturer], [SpecificParam]`
    *   *Supported Types:* `dumbbells`, `treadmill`, `pullupbar`, `jogamat`, `hangboard`.
    *   *Example:* `EQUIPMENT, dumbbells, Dumbbells, Decathlon, 5kg`