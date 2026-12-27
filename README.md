# Cinema Management System

A console-based Java application for managing cinema reservations, seat waitlists, and cancellation records using custom data structures implemented from scratch (without Java's built-in `LinkedList`, `Queue`, or `Stack`).

## Tasks & Implementation Summary

| Task | Topic / Data Structure | Classes | Methods / Functions Used |
| :--- | :--- | :--- | :--- |
| **Task 1** | **Singly Linked List**<br>Active Ticket Reservations | `Ticket`<br>`TicketList` | `addTicket()`, `removeTicket()`, `findTicket()`, `printList()`, `getCount()`, `size()`, `isEmpty()`, `toArray()`, `getShowTimeInMinutes()` |
| **Task 2** | **Queue (FIFO)**<br>Seat Waiting Queue | `SeatRequest`<br>`SeatQueue` | `enqueue()`, `dequeue()`, `size()`, `isEmpty()`, `printQueue()` |
| **Task 3** | **Stack (LIFO)**<br>Cancelled Ticket History | `CancellationRecord`<br>`CancellationStack` | `push()`, `pop()`, `peek()`, `size()`, `isEmpty()`, `printStack()` |
| **Task 4** | **System Integration & Bubble Sort**<br>Full Cinema Management | `CinemaSystem`<br>`Main` | `addTicket()`, `addSeatRequest()`, `addCancellationRecord()`, `processWaitingCustomer()`, `printActiveTickets()`, `printWaitingQueue()`, `printCancellationHistory()`, `printSystemState()`, `printSortedTicketsByShowTime()`, `bubbleSortByShowTime()` |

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

---

**Language:** Java (implemented from scratch)  
**Course:** CENG 201 — Data Structures and Algorithms  
**Author:** Nilsu Yıldız  
**Status:** Completed