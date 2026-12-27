# OmochaShop - CTIS 221 Object Oriented Programming Final Project

A complete, zero-dependency, Eclipse-ready Java OOP & Swing project implementing the **OmochaShop** UML class diagram and all core **CTIS 221** syllabus requirements.

## How to Import & Run in Eclipse

### Option A: Import Directly from ZIP (Fastest)
1. Open **Eclipse IDE**.
2. Go to **File > Import...**
3. Select **General > Existing Projects into Workspace** and click **Next**.
4. Choose **Select archive file**, click **Browse...**, and pick `OmochaShopProject.zip`.
5. Make sure `OmochaShopProject` is checked and click **Finish**.

### Option B: Unzip First
1. Extract `OmochaShopProject.zip` to your preferred folder.
2. In Eclipse, go to **File > Import... > General > Existing Projects into Workspace**.
3. Choose **Select root directory**, pick the extracted `OmochaShopProject` folder, and click **Finish**.

### Running the Project
* **Full GUI Application (Recommended):** Right-click `src/com/omochashop/main/Main.java` -> **Run As > Java Application**.
* **Automated Console UML & OOP Test:** Right-click `src/com/omochashop/main/ConsoleTestMain.java` -> **Run As > Java Application**.

## Project Structure

```
OmochaShopProject/
├── .project                                  # Eclipse project descriptor
├── .classpath                                # Eclipse build path (generic JRE)
├── data/
│   ├── toys.txt                              # Starter LPS & Sylvanian Families inventory
│   └── customers.txt                         # Starter registered customers
└── src/com/omochashop/
    ├── annotation/ShopEntity.java            # Custom runtime annotation
    ├── comparator/                           # Comparable/Comparator sorting classes
    │   ├── ToyNameComparator.java
    │   ├── ToyPriceComparator.java
    │   └── ToyStockComparator.java
    ├── exception/                            # Custom exceptions
    │   ├── DuplicateIdException.java
    │   ├── InvalidInputException.java
    │   └── OutOfStockException.java
    ├── gui/                                  # Multi-frame Java Swing GUI
    │   ├── MainFrame.java
    │   ├── AddToyFrame.java
    │   ├── AddCustomerFrame.java
    │   ├── SalesHistoryFrame.java
    │   └── AboutDialog.java
    ├── io/FileManager.java                   # UTF-8 text file persistence
    ├── main/
    │   ├── Main.java                         # UML Main entry point (launches GUI)
    │   └── ConsoleTestMain.java              # Automated console test & getInput() demo
    └── model/                                # Exact UML classes + interfaces
        ├── OmochaShop.java
        ├── Inventory.java
        ├── Toy.java
        ├── LPS.java
        ├── SylvanianFamilies.java
        ├── Person.java
        ├── Customer.java
        ├── SaleRecord.java
        ├── Sellable.java
        └── ToyFilter.java
```
# CTIS221-project-OmochaShop
# CTIS221-project-OmochaShop
