# The Strategy Design Pattern

*A guide to creating interchangeable algorithms and behaviors.*

---

## 🗺️ The Core Concept: An Analogy

The Strategy Pattern is like deciding **how to get to the airport**. You have one main goal (get there), but multiple strategies to achieve it:

-   **Take the Bus:** A cheap but slow strategy.
-   **Call a Taxi:** A fast but expensive strategy.
-   **Drive Your Car:** A flexible strategy, but requires parking.

Your main code (you) doesn't need to know the complex details of each travel method. It simply picks a strategy object (`TaxiStrategy`) and tells it to execute.

## ✅ When to Use This Pattern

Use the Strategy Pattern when you need to:

* **Handle a task that can be done in multiple ways.**
    -   *Examples:* Different payment methods (Credit Card, UPI, PayPal), sorting algorithms (Quick Sort, Bubble Sort), or compression formats (ZIP, GZ).

* **Eliminate large `if-else` or `switch` statements.**
    -   It helps you refactor messy conditional logic into clean, separate classes.

    **Before:**
    ```javascript
    function calculatePrice(item, method) {
      if (method === 'standard') {
        // standard pricing logic...
      } else if (method === 'sale') {
        // sale pricing logic...
      } else if (method === 'clearance') {
        // clearance pricing logic...
      }
    }
    ```

    **After:**
    ```javascript
    // The main object uses a strategy chosen at runtime
    const context = new PricingContext(new SaleStrategy());
    const price = context.calculate(item);
    ```

* **Add new options easily without changing existing code.**
    -   To add a new "Loyalty Member" pricing strategy, you just create a new `LoyaltyStrategy` class. The existing code doesn't need to be touched, making your system more maintainable (adhering to the Open/Closed Principle).

## ✨ Key Benefits

-   **Clean Code:** Separates different algorithms from the object that uses them.
-   **Extensibility:** New strategies can be added without modifying the context object.
-   **Flexibility:** Allows you to switch algorithms at runtime.
-   **Reduces Complexity:** Turns a large conditional block into a set of simple, focused classes.

## TL;DR (Too Long; Didn't Read)

> Think of the Strategy Pattern as creating a **"plug-and-play" slot for your algorithms**. You can easily swap them out or add new ones whenever you need to.