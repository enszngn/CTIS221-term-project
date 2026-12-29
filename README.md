## About the System
Pet Shop System is a Java Swing desktop application for the staff of a pet shop.
It keeps the records of the shop's pets, supplies and customers, and it handles
supply sales and pet adoptions from one place.

### What can the user do?
| Window | Purpose |
|---|---|
| Main menu | Opens the other windows, shows the activity log and saves the data |
| Pets | Add, delete, search, display and sort dogs, cats and birds |
| Supplies | Add, delete, search, display and restock food, litter and toys |
| Customers | Add, delete, search and display customers |
| Sales | Sell a supply to a registered customer |
| Adoptions | Record the adoption of an available pet by a customer |
| Reports | Show sales, adoption history, total revenue and pets by species |

### How does it work?
1. When the program starts, it reads the records from `petshop.txt`.
2. The user works in the windows. The windows never change the lists directly;
   every operation goes through the `PetShopSystem` class.
3. `PetShopSystem` checks the input, updates the records and fires an event.
   The main window listens to these events and writes them to the activity log.
4. **Save File** writes all records back to `petshop.txt`.

### Main rules
- Every pet, supply and customer has a unique ID entered by the user.
- A sale cannot exceed the available stock, and expired food cannot be sold.
- A pet can be adopted only once.
- Records that are used in a sale or an adoption cannot be deleted.
- A 10% discount is applied automatically to:
  - dogs aged 8 or over, cats aged 10 or over, birds aged 5 or over
  - food that expires in less than 30 days
  - litter of 10 kg or more
  - toys with more than 20 items in stock

### Project structure
| Package | Content |
|---|---|
| `petshop.model` | Pets, supplies, customers, sales and adoptions |
| `petshop.system` | `PetShopSystem`, the class that manages all data and rules |
| `petshop.gui` | Swing windows |
| `petshop.event`, `petshop.interfaces` | Event mechanism and interfaces |
| `petshop.exception`, `petshop.annotation` | Custom exception and annotation |
| `petshop.comparator`, `petshop.util` | Sorting by age and the generic report class |