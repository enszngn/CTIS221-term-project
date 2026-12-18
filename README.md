# CTIS221 Term Project – Pet Shop Management System

Java 21+ · Swing GUI

All code is in the Eclipse project `PetShopSystem_team6/` (`src/`, `doc/`).

## Packages
| Package | Contents |
|---|---|
| `petshop` | `Main` (entry point) |
| `petshop.model` | `Pet` (abstract) → `Dog`, `Cat`, `Bird`; `Vaccination`; `Supply` (abstract) → `Food`, `Litter`, `Toy`; `Customer`, `Sale`, `Adoption` |
| `petshop.interfaces` | `Discountable` (polymorphism), `PetShopListener` (event callback) |
| `petshop.event` | `PetShopEvent`, `EventType` |
| `petshop.system` | `PetShopSystem` (system class, all business logic) |
| `petshop.comparator` | `PetAgeComparator`, `PetFeeComparator`, `SupplyPriceComparator` |
| `petshop.exception` | custom checked/unchecked exceptions |
| `petshop.util` | `Report<T>` (generic class) |
| `petshop.gui` | `MainFrame` and the other frames |

## Run
- **Eclipse:** use this folder as the workspace and import `PetShopSystem_team6` (File → Import → Existing Projects into Workspace), then run `petshop.Main`.
- **Terminal:**
  ```
  cd PetShopSystem_team6
  javac -d bin $(find src -name '*.java')
  java -cp bin petshop.Main
  ```
