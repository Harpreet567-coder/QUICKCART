# Test evidence

## 1. Automated tests (no database needed)

Command: `run_tests.bat`

Output (paste your own run here before submission):

```text
PASS  InputValidator accepts a positive number
PASS  InputValidator rejects zero
PASS  InputValidator rejects negative
PASS  InputValidator rejects text
PASS  InputValidator rejects negative price
PASS  StringUtil.clean handles null and spaces
PASS  StringUtil.orderLabel
PASS  CollectionUtil.uniqueList keeps order, removes duplicates
PASS  CollectionUtil.sort
PASS  GroceryOrder total = sum(quantity x price)
PASS  Comparable / Comparator sort orders by id
PASS  ReportService.statusCounts (streams groupingBy)
PASS  ReportService.lowStock filters and sorts
PASS  CsvExporter writes header + rows
PASS  PickerService FIFO assign / release
PASS  DeliveryService gives lowest id first
PASS  Race condition check: 50 threads, 5 pickers -> exactly 5 assigned

Passed: 17  Failed: 0
```

## 2. Manual tests (MySQL + Swing)

Fill the Result column after running each case on your machine.

| # | Test | Expected | Result |
|---|---|---|---|
| 1 | Place order, qty within stock | Order created, stock reduced | |
| 2 | Place order, qty > stock | Error "Insufficient stock", no order row, stock unchanged | |
| 3 | Place order, qty = 0 or text | Validation error | |
| 4 | Cancel a PLACED order | Status CANCELLED, stock restored | |
| 5 | Cancel a DELIVERED order | Error "Only PLACED orders can be cancelled" | |
| 6 | Update inventory to negative | Rejected | |
| 7 | Auto-process a PLACED order | Status moves to DELIVERED step by step | |
| 8 | Auto-process an already DELIVERED order | Workflow stops with message | |
| 9 | Auto-process 3 orders quickly | Picked up in parallel; pickers/partners reused | |
| 10 | Report button | Status counts + low-stock list shown | |
| 11 | Export CSV | File saved with header and rows | |

## 3. Bugs found and fixed

- `OrderService.createReport()` printed a literal `\n` instead of a new line - fixed.
- Picker/delivery assignment never freed staff and was not connected to orders - added `release()` and the workflow.
