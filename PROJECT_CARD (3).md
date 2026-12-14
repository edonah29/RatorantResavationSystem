# Project card

## Team

Team name: Table Talk

| Name | GitHub username |
|------|-----------------|
| Edona Hasula | edonah29 |
| Nikoleta Dame | nikoleta19 |
| Oliver Cengu | olivercengu3 |
| Estela Sade | estela.sade25 |

Repository: https://github.com/your-username/restaurant-orders

## The idea

What the program does, in two sentences:
A console program for a small restaurant where the waiter registers customers, books tables for a date and time, and takes an order for each table with a correct bill at the end. It refuses a booking that does not fit the table or clashes with another one, and it keeps each table's order separate.

Who uses it, and what they want to get done:
The waiter or host wants to confirm a booking in seconds without double-booking a table, and to open an order, add drinks, dishes and desserts, and close it with the right bill.

## Classes

Four to eight classes. Leave out the console class and main.

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| `Restaurant` | Keeps the menu, the tables, the customers, the reservations and the open orders, and carries out the rules. |
| `Customer` | Holds a customer's ID, name and a valid phone number. |
| `DiningTable` | Knows its number and how many seats it has. |
| `Reservation` | Records which customer booked which table, on which date and time, for how many guests. |
| `Order` | Holds the items ordered at one table, works out the total and prints the bill. |
| `MenuItem` (abstract) | Holds what every menu item has in common: a name and a base price. |
| `Drink` | A kind of menu item whose price depends on its size. |
| `Dish` | A kind of menu item with a preparation time, which costs a little more when it takes long. |

`Dessert` is the third subclass of `MenuItem`: a single or shared dessert, which costs more when shared.

## Relationships

- Hierarchy: abstract class `MenuItem` with subclasses `Drink`, `Dish` and `Dessert`.
  The method each subclass does differently: `getPrice()`, because a drink's price follows its size, a dish adds a surcharge for long preparation, and a shared dessert costs more.
- Owns a list: `Order` holds a list of `MenuItem` objects and is the only class that changes it. `Restaurant` holds the lists of customers, tables, reservations, menu items and open orders.
- Enum: `Size` with the constants SMALL, MEDIUM and LARGE, each carrying a label and a price factor.

## Menu

At least four actions:

1. Add customer
2. View customers
3. View tables
4. Make reservation
5. View all reservations
6. Cancel reservation
7. Change reservation date/time
8. Search reservation
9. Show the menu
10. Open an order for a table
11. Add an item to an order
12. Close the order and print the bill

## Sprint 2

What the finished program will do that this version will not, in one sentence:
It will save the restaurant's data to a file, refuse bad input everywhere, have tests for the price and booking rules, and show the tables, reservations and orders in a window.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Edona Hasula | `MenuItem`, `Drink`, `Dessert` and the `Size` enum |
| Nikoleta Dame | `Dish` and `Order` |
| Oliver Cengu | `DiningTable`, `Customer` and the console menu |
| Estela Sade | `Reservation` and `Restaurant` |
