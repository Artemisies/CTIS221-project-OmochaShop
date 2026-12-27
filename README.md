# OmochaShop - CTIS 221 Object Oriented Programming Final Project

A complete, zero-dependency, Eclipse-ready Java OOP & Swing project implementing the OmochaShop UML class diagram and all core **CTIS 221** syllabus requirements.

## Project Structure

```
OmochaShopProject/
├── .settings/                                # Eclipse project settings
├── .classpath                                # Eclipse build path (generic JRE)
├── .gitignore                                # Files Git should not upload
├── .project                                  # Eclipse project descriptor
├── README.md                                 # Project documentation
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
