# Warehouse Order Management

The Java application provides a complete solution for managing orders in a warehouse, with a graphical user interface and database connectivity.

## Main Features

### Customer Management
- Add / edit / delete customers  
- View customer list in a table

### Product Management
- Add / edit / delete products  
- View available stock  
- Automatic stock update when placing orders

### Order Management
- Create orders by associating customer and product  
- Automatic stock availability check  
- Generate an invoice for each order  
- Export invoice in PDF format

### Reporting
- Generate invoice history  
- View all transactions

## Technologies Used
- Layered architecture (Presentation - BusinessLogic - DataAccess - Model)  
- Reflection for dynamic table and SQL query generation  
- Java Records for immutable invoices  
- Swing for the graphical interface  
- iTextPDF for PDF invoice generation

## How to Use

### Database Configuration
1. Create the `orders` database in MySQL  
2. Configure the connection in `ConnectionFactory` (username/password)

### Run the Application
```bash
java Presentation.MainFrame
