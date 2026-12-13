# Course-plan mapping (based on supplied image)

| Course-plan topic | QuickKart implementation |
|---|---|
| Classes, objects, methods, constructors | Model, DAO, service and UI classes |
| this/static | Model constructors and shared Java entry point patterns |
| Inheritance, polymorphism | User → Customer; User → Employee → Picker/DeliveryPartner |
| Abstraction/interfaces | Employee, Searchable, Assignable, Printable |
| Multi-dimensional arrays | InventoryService stockGrid |
| String immutability, comparison, search, manipulation, formatting | StringUtil, validation and order labels |
| StringBuilder/StringBuffer | OrderService and report generation |
| Wrapper classes | Integer and Double parsing |
| Checked/unchecked exceptions, try/catch/finally, throw/throws, custom exceptions | DAO/service/UI exception paths and custom exception classes |
| ArrayList, LinkedList, HashSet, LinkedHashSet, TreeSet | Model lists and CollectionUtil |
| HashMap, LinkedHashMap, TreeMap | Substitution map and collection utility examples |
| Queue/Deque/PriorityQueue, Iterator/ListIterator | Picker queue and delivery priority queue |
| Comparable/Comparator and sorting | GroceryOrder and OrderPriorityComparator |
| Program/process/thread, sequential/concurrent work, Thread/Runnable, start/sleep/join/interrupt | Thread demonstration classes |
| Thread lifecycle, daemon threads, priorities | Thread exercise extension point |
| Race conditions, critical sections, synchronized methods/blocks, intrinsic locks, atomicity/visibility | synchronized inventory methods and synchronized DAO update/assignment |

## Additional Java features used (for the project rubric)

| Feature | Where |
|---|---|
| Lambda expressions | UI listeners, `ReportService`, `OrderWorkflowService` thread factory |
| Streams (`filter`, `sorted`, `groupingBy`, `mapToInt`) | `ReportService` |
| Method references | `GroceryOrder::getStatus`, `InventoryBin::getQuantity`, `TreeMap::new` |
| ExecutorService / thread pool | `OrderWorkflowService` |
| File handling (BufferedWriter, try-with-resources) | `CsvExporter` |
| JDBC transactions (commit / rollback) | `OrderDAO.createOrder`, `OrderDAO.cancelOrder` |
