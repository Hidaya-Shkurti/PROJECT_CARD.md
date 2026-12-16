
# PROJECT_CARD.md
Platformë dixhitale leximi në Java me plane abonimi, libra dhe pikë leximi.
# Karta e Projektit (Project card)

## Ekipi

| Emri | Përdoruesi në GitHub |
|------|----------------------|
| Hidaya Shkurti | Hidaya-Shkurti |
| Ariselda Hasani | Selda1417 |
| Irina Caca | Irinacaca07 |
| Klea Celiku| Kleaceliku09 |

Repository: https://github.com/Hidaya-Shkurti/PROJECT_CARD.md

## Ideja

Çfarë bën programi:

Një platformë dixhitale leximi i lejon lexuesit të zgjedhë një plan abonimi, të kërkojë në një katalog me libra me figura dhe tregime audio, dhe t'i shënojë artikujt si të lexuar. Çdo libër ose tregim audio i përfunduar jep pikë leximi bazuar në formatin e tij dhe ndjek progresin e përgjithshëm të lexuesit.

Kush e përdor dhe çfarë dëshiron të arrijë:
Lexuesit e përdorin programin për të zgjedhur një plan abonimi, për të gjetur libra ose tregime audio për t'i lexuar, për t'i përfunduar ato dhe për të fituar pikë leximi.

## Klasat

Katër deri në tetë klasa. Përjashtoni klasën e konsolës dhe `main`.

| Klasa / Enum | Përgjegjësia e saj, me një fjali |
|--------------|----------------------------------|
| `ReadingItem` | Ruan të dhënat e përbashkëta të artikullit (`id`, `title`, `author`, `minutesToRead`, gjendjen e leximit) dhe përcakton mënyrën se si llogariten pikët e leximit. |
| `PictureBook` | Përfaqëson një libër me figura me një numër faqesh dhe jep pikë bazuar në numrin e faqeve të lexuara. |
| `AudioStory` | Përfaqëson një tregim të treguar me zë me emrin e tregimtarit dhe jep pikë nga kohëzgjatja e dëgjimit plus një bonus përfundimi. |
| `ReadingPlatform` | Mban katalogun e artikujve të leximit, menaxhon planin aktiv të abonimit dhe zbaton kufijtë e leximit duke dhënë pikët. |
| `PlanType` (enum) | Përcakton nivelet e abonimit (`FREE`, `BASIC`, `UNLIMITED`), ku secili mbart një çmim mujor dhe numrin maksimal të artikujve të lejuar. |

## Marrëdhëniet

- Hierarkia: klasa abstrakte `ReadingItem` me nënklasat `PictureBook` dhe `AudioStory`.
  Metoda që secila nënklasë e bën ndryshe: `calculatePoints()` (`PictureBook` shumëzon `pageCount` me një tarifë për faqe, ndërsa `AudioStory` shumëzon `minutesToRead` me një tarifë dëgjimi dhe shton një bonus përfundimi).
- Zotëron një listë: `ReadingPlatform` mban listën e objekteve `ReadingItem` dhe është e vetmja klasë që shton ose heq elemente prej saj.
- Enum: `PlanType` me konstantet `FREE`, `BASIC` dhe `UNLIMITED`, ku secila mbart një çmim mujor dhe numrin maksimal të artikujve që një lexues mund të zhbllokojë.

## Menyja

Të paktën katër veprime:

1. Kërko ose listo artikujt e katalogut
2. Zgjidh ose përmirëso planin e abonimit
3. Lexo / përfundo një artikull për të fituar pikë
4. Shiko pikët e fituara dhe artikujt e përfunduar
5. Shto një libër me figura ose tregim audio të ri

## Sprint 2

Çfarë do të bëjë programi i përfunduar që ky version nuk e bën, me një fjali:
Në Sprint 2 do të shtohen profile të shumta lexuesish, distinktivë arritjesh (badges), ruajtja e progresit në skedar dhe një ndërfaqe grafike (GUI).

## Kush ndërton çfarë në fillim

| Anëtari | Pjesa që ndërton në fillim |
|---------|-----------------------------|
| Klea | Klasa abstrakte `ReadingItem` (fushat, konstruktori, getter-at, `markAsRead()`, metoda abstrakte `calculatePoints()`) |
| Ariselda | Nënklasat `PictureBook` dhe `AudioStory` (`calculatePoints()`) plus enum-i `PlanType` |
| Irina | Klasa `ReadingPlatform` (lista e katalogut, kufijtë e planeve, ndjekja e pikëve dhe kërkimi) |
| Hidaya | Menyja në konsolë (`Main`), validimi i inputeve dhe të dhënat fillestare shembull |


1. Klea — ReadingItem.java
Skedari: ReadingItem.java
Çfarë ndërton:
Deklaron klasën abstrakte ReadingItem.
Shton fushat bazë (id, title, author, minutesToRead, read) dhe konstruktorin.
Shkruan getter-at (getId(), getTitle(), getAuthor(), getMinutesToRead(), isRead()) dhe metodën markAsRead().
Përcakton metodën abstrakte calculatePoints() dhe metodën bazë getSummary().
Pse nis e para: Ariselda dhe Irina kanë nevojë për këtë skedar që kodi i tyre të kompilohet pa gabime.

2. Ariselda — PictureBook.java, AudioStory.java dhe PlanType.java
Skedarët: PictureBook.java, AudioStory.java, PlanType.java
Çfarë ndërton:
PictureBook: Trashëgon (extends) ReadingItem, shton pageCount dhe zbaton calculatePoints() (pageCount * 2).
AudioStory: Trashëgon (extends) ReadingItem, shton narrator dhe zbaton calculatePoints() (minutesToRead * 3 + 20).
PlanType: Ndërton enum-in me planet FREE, BASIC dhe UNLIMITED, së bashku me çmimin mujor (getMonthlyPrice()) dhe limitin maksimal (getMaxItemsAllowed()).

3. Irina — ReadingPlatform.java
Skedari: ReadingPlatform.java
Çfarë ndërton:
Mban listën e librave/tregimeve (List<ReadingItem> catalog), planin aktiv (currentPlan) dhe pikët totale (totalPoints).
Shkruan metodat për shtimin e artikujve (addItem), kërkimin (searchByKeyword), listimin (getAllItems, getCompletedItems) dhe ndërrimin e planit (setCurrentPlan).
Ndërton logjikën kryesore te readItem(itemId) që kontrollon nëse artikulli ekziston, nëse është lexuar më parë dhe nëse lejohet nga limiti i planit aktiv.

4. Hidaya — Main.java
Skedari: Main.java
Çfarë ndërton:
Ndërton menynë interaktive në konsolë me ciklin while dhe switch për të 5 veprimet e programit.
Shkruan metodën readInt(...) me Scanner që programi të mos bjerë (crash) nëse përdoruesi fut tekst në vend të numrit.
Mbush katalogun fillestar me libra dhe tregime shembull (seedSampleData) që ekipi ta testojë programin menjëherë.

## Class Diagram
![Class Diagram](class-diagram.png)

```mermaid
classDiagram
    class ReadingPlatform {
        -List~ReadingItem~ catalog
        -PlanType currentPlan
        -int totalPoints
        +ReadingPlatform(currentPlan)
        +addItem(item) void
        +searchByKeyword(keyword) List~ReadingItem~
        +getAllItems() List~ReadingItem~
        +getCompletedItems() List~ReadingItem~
        +setCurrentPlan(currentPlan) void
        +readItem(itemId) boolean
        +getTotalPoints() int
        +getCurrentPlan() PlanType
    }

    class ReadingItem {
        <<abstract>>
        -String id
        -String title
        -String author
        -int minutesToRead
        -boolean isRead
        +getId() String
        +getTitle() String
        +getAuthor() String
        +getMinutesToRead() int
        +isRead() boolean
        +markAsRead() void
        +getSummary() String
        +calculatePoints()* int
    }

    class PictureBook {
        -int numberOfPages
        +PictureBook(id, title, author, minutesToRead, numberOfPages)
        +getNumberOfPages() int
        +calculatePoints() int
        +getSummary() String
    }

    class AudioStory {
        -String narrator
        +AudioStory(id, title, author, minutesToRead, narrator)
        +getNarrator() String
        +calculatePoints() int
        +getSummary() String
    }

    class PlanType {
        <<enumeration>>
        FREE
        BASIC
        UNLIMITED
        -double monthlyPrice
        -int maxItems
        +getMonthlyPrice() double
        +getMaxItems() int
    }

    ReadingPlatform --> ReadingItem : manages catalog
    ReadingPlatform --> PlanType : uses plan
    ReadingItem <|-- PictureBook
    ReadingItem <|-- AudioStory
