# CTIS221 Term Project – Pet Shop Management System

A desktop application for managing a pet shop: pets, supplies, customers, sales and adoptions.

**Team 6** · Java 25 · Swing · JUnit 5

## Features
- Add, delete, search, sort and display pets, and record their vaccinations
- Add, delete, search, restock and display supplies, and list the ones with low stock
- Add, delete, search and display customers, who earn loyalty points when they buy supplies
- Sell supplies and adopt pets, with automatic discounts
- Reports: sales, pets by species, money summary and discounted items
- Save the data to a text file and read it back

## Project structure
All code is in the Eclipse project `PetShopSystem_team6/`.

| Package | Contents |
|---|---|
| `petshop` | `Main` (entry point) |
| `petshop.model` | `Pet` (abstract) → `Dog`, `Cat`, `Bird`; `Supply` (abstract) → `Food`, `Litter`, `Toy`; `Vaccination`, `Customer`, `Sale`, `Adoption` |
| `petshop.system` | `PetShopSystem` (system class, holds the data and the business logic) |
| `petshop.interfaces` | `Discountable` (polymorphism), `PetShopListener` (event callback) |
| `petshop.event` | `PetShopEvent`, `EventType` |
| `petshop.comparator` | `PetAgeComparator`, `PetFeeComparator`, `SupplyPriceComparator` |
| `petshop.exception` | `PetAlreadyAdoptedException` (custom unchecked exception) |
| `petshop.annotation` | `BusinessRule` (custom annotation, states the business rule a method applies) |
| `petshop.util` | `Report<T>` (generic class) |
| `petshop.gui` | `MainFrame` and the pet, supply, customer, sale, adoption and report frames |

The GUI does not access the collections directly; every operation goes through `PetShopSystem`. When data changes, `PetShopSystem` fires a `PetShopEvent` and the registered listeners update the GUI.

## Exceptions
| Exception | When it is thrown |
|---|---|
| `IllegalArgumentException` | Invalid input, a record that does not exist, or a data file that is not valid |
| `IllegalStateException` | Not enough stock |
| `PetAlreadyAdoptedException` (custom) | The pet is already adopted |
| `FileNotFoundException` | The data file cannot be opened or written |

The GUI catches them and shows the message to the user.

## Run
**Eclipse**
1. File → Import → Existing Projects into Workspace, then select `PetShopSystem_team6`.
2. Right-click `petshop.Main` → Run As → Java Application.

**Terminal** (macOS / Linux)
```
cd PetShopSystem_team6
javac -d bin $(find src -name '*.java')
java -cp bin petshop.Main
```

## Data
The data is stored in the text file `petshop.txt` in the project folder. It is read when the program starts. Use the **Save File** button to save your changes; they are not saved automatically.

## Test
`test/petshop/system/PetShopSystemTest.java` tests the `sellSupply` method with valid and invalid inputs. In Eclipse, right-click the file → Run As → JUnit Test.

## Documentation
- **Javadoc:** open `PetShopSystem_team6/doc/index.html` in a browser. To generate it again, use Project → Generate Javadoc in Eclipse.
- **UML class diagram:** `UML_diagram_team6.jpg`
