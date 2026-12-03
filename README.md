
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
