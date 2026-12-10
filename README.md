# 🚗 Vehicle Rental System (VRS)

A Java-based distributed Vehicle Rental System developed using Jakarta EE, SOAP Web Services, RESTful Web Services, and JSON data storage.

The system provides two main applications: a Java Swing desktop application for rental staff and a browser-based customer portal.

## 📌 Project Overview

The Vehicle Rental System (VRS) is designed to manage vehicle information and provide customers with access to available vehicles and their rental history.

The system consists of:

1. **Rental Staff Client:** A Java Swing desktop application that allows staff to view, search, and update vehicle records using SOAP Web Services.
2. **Customer Web Portal:** A browser-based application that allows customers to view available vehicles, their profile, and rental history using RESTful Web Services.
3. **Server Application:** A Java Jakarta EE application responsible for business logic, authentication, web services, and JSON data storage.

## ✨ Main Features

### 1. Rental Staff Client

Developed using Java Swing.

- Staff login and authentication.
- View all vehicles.
- Search for vehicles by Vehicle ID.
- Update vehicle information.
- Update vehicle availability.
- Display vehicle information in a data table.
- Communicate with the server through SOAP Web Services.

### 2. Customer Web Portal

Developed using HTML, CSS, and JavaScript.

- Customer login.
- View customer profile.
- View available vehicles for rent.
- View rental history.
- Display vehicle details and daily rental prices.
- Secure access through HTTP Basic Authentication.
- Customer logout.

### 3. Vehicle Management

The system maintains vehicle information including:

- Vehicle ID
- Make
- Model
- Category
- Price per day
- Availability status

### 4. Web Services

**SOAP Web Services**

The Rental Staff Client communicates with the server using the following operations:

| Operation | Description |
|---|---|
| `getAllVehicles` | Retrieve all vehicles |
| `searchVehicle` | Search for a vehicle by ID |
| `updateVehicle` | Update vehicle information |

**RESTful Web Services**

The Customer Portal communicates with the server through:

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/resources/customers/vehicles` | View available vehicles |
| GET | `/resources/customers/profile` | View customer profile |
| GET | `/resources/customers/history` | View rental history |

All endpoints are accessed through the deployed application context path.

## 🏗️ System Architecture

| Component | Technology | Purpose |
|---|---|---|
| Rental Staff Client | Java Swing | Vehicle management |
| Customer Portal | HTML, CSS, JavaScript | Customer services |
| SOAP Services | JAX-WS | Staff operations |
| REST Services | Jakarta REST (JAX-RS) | Customer operations |
| Business Logic | Java | System operations |
| Data Storage | JSON | Persistent data |
| Application Server | GlassFish | Deploying web services |

## 🛠️ Technologies Used

- Java
- Java Swing
- Jakarta EE 10
- Jakarta REST (JAX-RS)
- JAX-WS / SOAP
- HTML5
- CSS3
- JavaScript
- JSON
- Gson
- Apache Maven
- Apache NetBeans IDE
- GlassFish Server

## 📂 Project Structure

```text
Vehicle-Rental-System/
│
├── VehicleRentalServer/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/tm352/vehiclerentalserver/
│   │       │       ├── config/
│   │       │       ├── model/
│   │       │       ├── resources/
│   │       │       ├── security/
│   │       │       ├── service/
│   │       │       ├── soap/
│   │       │       └── storage/
│   │       └── webapp/
│   │           └── index.html
│   └── pom.xml
│
├── RentalStaffClient/
│   ├── src/
│   │   └── main/
│   │       └── java/
│   │           └── com/tm352/rentalstaffclient/
│   └── pom.xml
│
├── .gitignore
└── README.md
```

## 💾 JSON Data Storage

The server uses JSON files for storing vehicle, customer, and rental information.

Data is stored in the user's home directory:

```text
VehicleData/
├── vehicles.json
├── customers.json
└── rentals.json
```

The application creates these files automatically when they do not exist.

Sample data can be added to the JSON files for testing.

## 🔐 Authentication

The project implements demonstration authentication for both rental staff and customers.

**Demo Staff Account**

- Username: `staff`
- Password: `Staff@123`

**Demo Customer Account**

- Customer ID: `C001`
- Password: `Customer@123`

**Security Notice:** These are academic demonstration credentials, not production credentials. The current implementation uses fixed credentials in the source code and should be replaced with secure, configurable authentication before real-world deployment.

## 🚀 Installation and Setup

### Requirements

- Java Development Kit (JDK).
- Apache Maven.
- Apache NetBeans IDE.
- Jakarta EE 10-compatible GlassFish Server.

### Step 1: Clone the Repository

```bash
git clone https://github.com/YaSSeRSaYeD1/Vehicle-Rental-System.git
```

Navigate to the project directory:

```bash
cd Vehicle-Rental-System
```

### Step 2: Build the Server Application

Navigate to the server directory:

```bash
cd VehicleRentalServer
```

Build the project:

```bash
mvn clean package
```

### Step 3: Deploy
