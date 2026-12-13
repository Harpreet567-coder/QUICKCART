# QuickKart – Dark Store Control Centre

## Project objective
Build a Java desktop prototype for managing essential dark-store operations: orders, stock locations and operations staff.

## Technology
- Java Swing for the desktop interface.
- Core Java OOP, collections, exception handling and thread examples.
- JDBC for persistence.
- MySQL for customers, employees, products, inventory bins, orders, order items and substitutions.

## Main modules
1. Overview dashboard with database-backed operational counts and recent orders.
2. Order management with customer/product/quantity entry, stock validation, transactional order creation and status updates.
3. Inventory management with aisle/bin records, stock updates and low-stock indicators.
4. Team directory for picker and delivery-partner records.

## Transaction safety
Placing an order locks the selected product's inventory row, checks available stock, inserts the order and its order item, and deducts the requested quantity in one transaction. A failure rolls back the complete operation to avoid a partially created order or incorrect stock count.

## Academic concepts demonstrated
Encapsulation, inheritance, abstraction, polymorphism, interfaces, arrays, collections, comparators, exception handling, threads, synchronization and JDBC/SQL.

## Current scope and future work
Orders can be processed automatically by a background workflow that assigns pickers and delivery partners from shared queues. A stream-based report and CSV export are available. The UI places one product line per order. Future work can add multi-item carts, staff availability tables in the database, substitution approval, customer management and printable reports.
