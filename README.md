[README.md](https://github.com/user-attachments/files/35588190/README.md)
# Java E-Commerce System (Assignment 1)

Command-line e-commerce system: Model -> Operation (Singleton) -> Main control -> IOInterface.
`System.out` / `Scanner` exist **only** in `IOInterface`; file access exists only in the Operation classes (via `FileHelper`).

## Run (from the project root, so `data/` and `data-sample/` are found)
```bash
javac -d out src/*.java
java -cp out Main
```
Default admin account: `admin` / `admin123` (created automatically on first start).
Products are loaded from `data-sample/product.txt` into `data/products.txt` when the product file is empty.
Generated data and PNG figures are written to `data/` and `data/figure/` (git-ignored).

## Project layout
| Layer | Files |
|---|---|
| Model | `User`, `Customer`, `Admin`, `Product`, `Order`, `PagedResult`, `CustomerListResult`, `ProductListResult`, `OrderListResult` |
| Operation (Singleton) | `UserOperation`, `CustomerOperation`, `AdminOperation`, `ProductOperation`, `OrderOperation` |
| Helpers | `FileHelper`, `JsonHelper`, `TimeHelper`, `ChartUtil` (Java2D charts, no external jar) |
| I/O + control | `IOInterface`, `Main` |
