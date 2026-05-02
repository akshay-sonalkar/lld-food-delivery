# LLD: Food Delivery App (like Swiggy)

Restaurant ordering, delivery agent assignment, and real-time order status notifications.

## Key Classes
| Class | Responsibility |
|-------|---------------|
| `FoodDeliveryService` | Orchestrates orders, restaurants, agents |
| `Restaurant` | Menu management |
| `Order` | Full lifecycle with Observer notifications |
| `DeliveryAgent` | Availability tracking |
| `OrderObserver` | Interface for status change callbacks |
| `CustomerNotifier` | SMS notification on status change |

## Design Patterns
- **Observer** — `Order` notifies all registered `OrderObserver`s on every status change
- **Strategy** — pluggable delivery agent selection

## Order Lifecycle
```
PLACED → ACCEPTED → PREPARING → OUT_FOR_DELIVERY → DELIVERED
```

## How to Run
```bash
javac -d out $(find src -name "*.java")
java -cp out com.lld.fooddelivery.Main
```
