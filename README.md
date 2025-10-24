# order-processing-system

Building an Order Processing System

### Objective:

The goal of this assignment is to assess your ability to design, implement, and test a backend system in Java that
handles order processing efficiently.

### Scenario:

You have been hired to build the backend for an E-commerce Order Processing System. The system should allow customers to
place orders, track their status, and support basic order operations.
Requirements

### Core Features

- create an order: Customers should be able to place an order with multiple items.
- Retrieve order details: The system should allow fetching order details by order ID.
- Update order status: The order should have statuses like PENDING, PROCESSING, SHIPPED, and DELIVERED. A background job
  should automatically update PENDING orders to PROCESSING every 5 minutes.
- List all orders: Retrieve all orders, optionally filtered by status.
- Cancel an order: Customers should be able to cancel an order, but only if it’s still in PENDING status.

---

### curl commands

1. create order with multiple items:
curl -X POST http://localhost:8080/api/orders ^
-H "Content-Type: application/json" ^
-d "
{\"items\":[{\"name\":\"Book\",\"sku\":\"BK001\",\"quantity\":2,\"price\":300},{\"name\":\"Pen\",\"sku\":\"PN001\",\"quantity\":5,\"price\":20}]}"

2. Retrieve order details:
  curl http://localhost:8080/api/orders/1

3. Update order status:
   curl -X PUT "http://localhost:8080/api/orders/1/status?status=SHIPPED"

4. List all orders:
   curl http://localhost:8080/api/orders

5. Cancel an order:
   curl -X POST http://localhost:8080/api/orders/1/cancel

