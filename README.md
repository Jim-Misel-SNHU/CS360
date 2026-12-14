# CS 360: Mobile Application Development

## Project Three: Stockroom Inventory App

### App Requirements and Goals

I developed Stockroom, an Android application designed to help users manage equipment and supplies. The goal was to provide a simple way to track inventory, adjust quantities, 
and receive notifications when items run out of stock. The application also allows users to create individual accounts and maintain their own inventory records. This type of
application could be useful in an IT department or a small business.

### User-Centered Design

The application required four main screens: login and account creation, inventory management, adding inventory items, and SMS notification settings. I focused on keeping the design 
consistent and easy to navigate. The inventory screen uses color-coded warnings, alternating row colors, and simple buttons for adjusting quantities. These design choices were successful 
because they allow users to manage their inventory without navigating through unnecessary screens.

### Coding Approach

I developed the application using Java, XML, and SQLite in Android Studio. I broke the development process into smaller sections and separated the database operations from the main 
application logic. I also used reusable methods, input validation, and comments to keep the code organized. These techniques can be applied to future projects to make development, troubleshooting, 
and maintenance easier.

### Testing

My testing approach focused on account creation, login, inventory management, input validation, and SMS permissions. Important scenarios included preventing negative inventory quantities, 
handling incorrect login information, and ensuring the application could continue functioning without SMS permissions. Testing is important because it helps identify unexpected behavior 
and ensures that the application handles different user actions properly.

### Challenges and Innovation

One of the more challenging parts of development was implementing SMS notifications without making them a requirement for using the application. I addressed this by checking permissions 
before sending notifications and allowing users to continue managing their inventory if permission was denied. I also created inventory rows dynamically using information stored in the 
SQLite database instead of relying on static layouts.

### Demonstration of Skills

I believe my strongest accomplishment was the database implementation. I successfully incorporated CRUD operations, individual user accounts, password hashing with unique salts, 
and inventory records tied to specific users. This allowed me to demonstrate my knowledge of database management, programming, and application security while creating a practical 
mobile application.
