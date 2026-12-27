# Cinema Management System

A console-based Java application for managing cinema reservations, seat waitlists, and cancellation records using custom data structures implemented from scratch (without Java's built-in `LinkedList`, `Queue`, or `Stack`).

## Tasks & Implementation Summary

| Task | Topic / Data Structure | Classes | Methods / Functions Used | Test Scenario (`Main.java`) |
| :--- | :--- | :--- | :--- | :--- |
| **Task 1** | **Singly Linked List**<br>Active Ticket Reservations | `Ticket`<br>`TicketList` | `addTicket()`, `removeTicket()`, `findTicket()`, `printList()`, `getCount()`, `size()`, `isEmpty()`, `toArray()`, `getShowTimeInMinutes()` | Empty list check, add 5 tickets, search (existing & missing ID), remove edge cases (head, middle, tail, missing), print final list |
| **Task 2** | **Queue (FIFO)**<br>Seat Waiting Queue | `SeatRequest`<br>`SeatQueue` | `enqueue()`, `dequeue()`, `size()`, `isEmpty()`, `printQueue()` | Empty queue check, enqueue 8 seat requests, dequeue 3 requests in FIFO order, print remaining 5 requests |
| **Task 3** | **Stack (LIFO)**<br>Cancelled Ticket History | `CancellationRecord`<br>`CancellationStack` | `push()`, `pop()`, `peek()`, `size()`, `isEmpty()`, `printStack()` | Empty & underflow check, push 5 records, peek top record, pop 2 records in LIFO order, print remaining 3 records |
| **Task 4** | **System Integration & Bubble Sort**<br>Full Cinema Management | `CinemaSystem`<br>`Main` | `addTicket()`, `addSeatRequest()`, `addCancellationRecord()`, `processWaitingCustomer()`, `printActiveTickets()`, `printWaitingQueue()`, `printCancellationHistory()`, `printSystemState()`, `printSortedTicketsByShowTime()`, `bubbleSortByShowTime()` | Add 10 tickets, 5 seat requests, 2 cancellations; print initial state; process 4 waiting customers; print updated state; sort tickets by showtime |

## Project Structure

```text
src/
├── Ticket.java
├── TicketList.java
├── SeatRequest.java
├── SeatQueue.java
├── CancellationRecord.java
├── CancellationStack.java
├── CinemaSystem.java
└── Main.java
```

**Language:** Java (implemented from scratch)  
**Course:** CENG 201 — Data Structures and Algorithms  
**Author:** Nilsu Yıldız  
**Status:** Completed