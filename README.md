# 💊 Pharma Management System

<img width="1900" height="865" alt="Pharma-Screenshot1" src="https://github.com/user-attachments/assets/5fb85210-6c50-4ac3-bf88-2d2bd4f93edc" />


## 📌 Features

### 👨‍💼 Admin Module
- Secure Admin Login
- View Manufacturer Registration Requests
- Approve or Reject Manufacturer Accounts
- View Wholesaler Registration Requests
- Approve or Reject Wholesaler Accounts
- Manage registered users
- Monitor platform activities

### 🏭 Manufacturer Module

#### Authentication
- Manufacturer Registration
- Secure Login & Logout
- Account activation after Admin approval

#### Product Management
- Add New Products
- Upload Product Images
- Update Product Details
- Delete Products
- View Uploaded Products

#### Order Management
- View Orders from Wholesalers
- Accept or Reject Orders
- Update Order Tracking Status
- Manage Incoming Orders

### 🏪 Wholesaler Module

#### Authentication
- Wholesaler Registration
- Secure Login & Logout
- Account activation after Admin approval

#### Product Purchase
- Browse Products from Multiple Manufacturers
- Select Manufacturer by ID
- Add Multiple Products to Cart
- Automatic Total Price Calculation
- Modify Cart Quantity
- Remove Products from Cart

#### Checkout
- Auto-fill Existing User Information
  - Name
  - Phone Number
  - Delivery Address
  - Email
  - Other Registered Details
- Place Order

#### Order Tracking
- View Order History
- Track Current Order Status
- Receive Updated Status from Manufacturer


## 🔄 Complete Workflow

### Step 1 – Registration
- Manufacturer registers on the platform.
- Wholesaler registers on the platform.
Both accounts remain **Pending** until approved by the Admin.

### Step 2 – Admin Verification

Admin reviews registration requests.
- ✅ Accept Registration
- ❌ Reject Registration
Only approved users can log in.

### Step 3 – Manufacturer Login

After approval, the Manufacturer can:
- Login securely
- Add products
- Upload product images
- Manage product inventory

### Step 4 – Wholesaler Login

After approval, the Wholesaler can:
- Browse products
- Select products from different manufacturers
- Add products to the cart

### Step 5 – Shopping Cart

The shopping cart provides:
- Add products
- Remove products
- Update quantities
- Automatic price calculation
- Grand total calculation

### Step 6 – Checkout

During checkout, the system automatically fills previously registered information such as:
- Customer Name
- Phone Number
- Delivery Address
- Email
- Other Profile Details
The wholesaler only needs to verify the information before placing the order.

### Step 7 – Order Processing

Manufacturer receives the order request.
Available actions:
- Accept Order
- Reject Order

### Step 8 – Order Tracking

If accepted, the Manufacturer updates the order status through the **Track Status** page.
Example statuses:
- Order Received
- Order Confirmed
- Preparing Shipment
- Packed
- Shipped
- Out for Delivery
- Delivered

### Step 9 – Order Tracking by Wholesaler

The wholesaler can view:

- Current Order Status
- Previous Orders
- Delivery Progress

All tracking updates are reflected in real-time based on Manufacturer updates.

# 🛠️ Tech Stack

### Frontend
- HTML5
- CSS3
- JavaScript
- Bootstrap

### Backend
- Java
- JSP
- Servlets

### Database
- MySQL

### Server
- Apache Tomcat

### IDE
- Eclipse IDE
