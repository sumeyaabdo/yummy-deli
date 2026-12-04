# Yummy Deli

## Project Description

Yummy Deli is a Java console application that allows customers
to create and customize their own deli orders. Customers can
choose their sandwich size, bread, meats, cheeses, toppings,
sauces, drinks, and chips.

The application calculates the total price, displays an order
summary, and saves a receipt after the customer confirms
the order.

This project was developed as part of my Year Up United
Java Capstone 2 to apply the object-oriented programming
concepts I learned during the program.

## Application Features

- Create a new customer order.
- Customize sandwiches with different bread types and sizes.
- Choose meats, cheeses, toppings, sauces, and sides.
- Add extra meat and cheese.
- Choose whether the sandwich is toasted.
- Add drinks and chips to an order.
- Add multiple items to the same order.
- Automatically calculate item prices and the order total.
- Display an order summary before checkout.
- Confirm or cancel an order.
- Save receipts with the current date and time.
- Handle invalid customer input and prevent empty orders.
- Display colored menus, success messages, and error messages for a better user experience.
- Signature sandwiches: BLT and Philly Cheese Steak.
- Customers can add or remove toppings from signature sandwiches.
- Sandwich prices automatically update based on customization.
- Signature sandwiches use inheritance to reuse the Sandwich class.

## Technologies Used

- Java 17
- IntelliJ IDEA
- Maven
- Git and GitHub

## How to Run the Application

1. Clone or download the Yummy Deli GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 17 is installed and configured.
4. Open the Application.java file.
5. Click the Run button.
6. Follow the menu instructions to create an order.

After confirming an order, the receipt will be saved in
the src/main/resources/receipts folder.

## UML Class Diagram

The diagram below shows the classes, interface, and relationships used in the Yummy Deli application.

![Yummy Deli UML Class Diagram](screenshots/uml-class-diagram.png)

## Application Screenshots

### Welcome Screen
![Welcome Screen](screenshots/welcome-screen.png)

### Order Menu
![Order Menu](screenshots/order-menu.png)

### Sandwich Customization
![Sandwich Customization](screenshots/sandwich-customization.png)

### Checkout and Order Summary
![Order Summary](screenshots/order-summary.png)

### Generated Receipt
![Generated Receipt](screenshots/generated-receipt.png)

### Signature Sandwich

![Signature Sandwich](screenshots/signature-sandwich.png)
