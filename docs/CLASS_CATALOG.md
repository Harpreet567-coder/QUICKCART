# Class Catalog

## UI
- `DashboardFrame`: main Swing window and navigation tabs.
- `UITheme`: shared dark palette, controls, table and card styling.
- `OverviewPanel`: live database summary and latest order activity.
- `OrderPanel`: order creation, listing and status updates.
- `InventoryPanel`: bin-level stock view, low-stock labels and stock updates.
- `StaffPanel`: picker and delivery-partner directory.

## Database and DAO
- `DatabaseConnection`: configurable JDBC connection.
- `ProductDAO`, `EmployeeDAO`, `InventoryDAO`, `OrderDAO`: database access methods.

## Domain and services
- Model classes represent users, employees, products, orders, inventory bins, substitutions and tasks.
- Service classes hold order, inventory, picker, delivery, substitution and report operations.
- Exception classes represent validation, inventory and order errors.

## Thread and utility examples
- Worker thread classes demonstrate background task concepts.
- Utility classes demonstrate collection operations, validation, string helpers and order comparison.

## Integration status
Order creation, order-item insertion, stock deduction and order status updates are connected to MySQL. Picker/delivery assignment and substitution classes remain extension modules and are not yet integrated into the persisted order workflow.
