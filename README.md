# Ticket Booking System

A small Java low-level design for cinema-style show booking with seat locking, pluggable pricing and payments, and basic admin scheduling.

## Features

- Create bookings for a show with multiple seats; temporary seat locks with expiry before confirmation.
- Confirm bookings via interchangeable payment methods (UPI, card implementations).
- Per-show pricing via strategy (e.g. base price vs demand multiplier).
- Admin adds shows while rejecting duplicate start times for the same schedule list.

## Design patterns

- **Strategy** — `IPricingStrategy` for seat/show pricing; `IPaymentStrategy` for how payment is executed.
- **Service layer** — `BookingService`, `SeatLockService`, and `AdminService` encapsulate booking, locking, and scheduling rules.
- **Template-style payment flow** — `Payment` delegates processing to the injected strategy.

## System concepts

- **Show & inventory** — A `Show` owns `ShowSeat` instances (wrapping physical `Seat`s); prices are computed when the show is constructed.
- **Seat lifecycle** — Seats move through AVAILABLE → LOCKED (with timestamp and owner) → BOOKED, or back to AVAILABLE on failed payment or unlock.
- **Concurrency / consistency (single JVM)** — `SeatLockService` uses `synchronized` methods and lock expiry to reduce double-booking in demos.
- **Users** — `Customer` and `Admin` extend abstract `User`; booking and lock ownership reference `User`.

## Class diagram

![alt text](<Ticket Booking System.drawio.png>)

## Usage

Wire a `Show` with `Movie`, `ShowSeat` list, start time, and an `IPricingStrategy`. Pass a `SeatLockService` into `BookingService`, then call `createBooking(user, show, seats)` and `confirmBooking(booking, paymentStrategy)`. Use `AdminService.addShow(shows, newShow)` to maintain a list of shows without overlapping start times.

## Running

From the project directory:

```bash
javac *.java
java Main
```

## Example output

```
Seats locked for user: Adam
Seats not available!
Payment done via UPI: 300.0
Booking confirmed!
Seats not available!
Show added successfully
Time clash! Cannot add show.
```

## Key design principles

- **Separation of concerns** — Domain objects (`Show`, `Booking`) stay thin; policies live in strategies and services.
- **Open for extension** — New pricing or payment behaviors add types, not changes to core booking flow.
- **Explicit state** — Seat and booking status enums make invalid transitions easier to reason about.
- **Single responsibility** — Locking, payment, and scheduling rules are isolated in dedicated services.
