**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminLoginServlet` | `doPost` method | Redirects to admin page for correct credentials |
| `AdminLoginServlet` | `doPost` method | Displays error message for incorrect credentials |
| `AdminLogoutServlet` | `doGet` method | Removes "adminObj" from session and redirects to login page |
| `Appointment` | Constructor | Initializes object with provided values |
| `Appointment` | Constructor | Throws exception for null values |

### Automated Test Plan

#### Integration/API Checks

*   Verify `AdminLoginServlet` redirects to admin page for correct credentials
*   Verify `AdminLoginServlet` displays error message for incorrect credentials
*   Verify `AdminLogoutServlet` removes "adminObj" from session and redirects to login page

#### Regression Suite

*   Verify `Appointment` constructor initializes object with provided values
*   Verify `Appointment` constructor throws exception for null values

### Manual Test Cases

#### Top User Flows

| Test Case | Steps | Expected Result |
| --- | --- | --- |
| Login as Admin | 1. Navigate to admin login page 2. Enter correct credentials 3. Click login button | Redirects to admin page |
| Login with Incorrect Credentials | 1. Navigate to admin login page 2. Enter incorrect credentials 3. Click login button | Displays error message |
| Logout as Admin | 1. Navigate to admin page 2. Click logout button | Removes "adminObj" from session and redirects to login page |
| Create Appointment | 1. Navigate to admin page 2. Click create appointment button 3. Enter appointment details | Creates new appointment |

### Version-Migration Focus

*   Tests likely to break due to dependency/runtime version changes:
    *   `jakarta.servlet` package changes
    *   Java 17 specific features and changes
    *   Database connection changes (if applicable)
    *   Any third-party library changes