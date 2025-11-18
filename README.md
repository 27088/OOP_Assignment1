# 🎓 OOP Assignment 1 - Java Inheritance Systems

## 📋 Project Overview
**Student ID:** `27088`  
**Student Name:** `Mushimire Victor`  
**Course:** Object-Oriented Programming  
**Submission Date: 18/11/2025

This repository contains six comprehensive Java systems demonstrating Object-Oriented Programming principles, particularly focusing on **inheritance hierarchies**, **encapsulation**, and **data validation**.

---

## 🏗️ System Architectures

### 1. 📊 Stock Management System (`q1`)
**Inheritance Chain:** Entity → Warehouse → Category → Supplier → Product → StockItem → Purchase → Sale → Inventory → StockReport

**Key Features:**
- Complete inventory tracking with validation
- Stock level monitoring and reorder alerts
- Sales and purchase transaction records
- Comprehensive reporting with `generateReport()`

### 2. ✈️ Flight Booking System (`q2`)
**Inheritance Chain:** Entity → Airport → Airline → Flight → Pilot → CabinCrew → Passenger → Booking → Payment → Ticket

**Key Features:**
- Multi-level travel booking system
- Fare calculation with taxes and discounts
- Crew and passenger management
- Ticket generation with `calculateFare()`

### 3. 🏛️ Tax Administration System (`q3`)
**Inheritance Chain:** Entity → TaxAuthority → TaxCategory → Taxpayer → Employer → Employee → TaxDeclaration → TaxAssessment → Payment → TaxRecord

**Key Features:**
- Rwanda revenue authority simulation
- Custom `TaxDataException` handling
- Tax computation with credits
- Compliance tracking with `computeTax()`

### 4. 🏢 Procurement Management System (`q4`)
**Inheritance Chain:** Entity → Organization → Department → Supplier → Product → PurchaseOrder → Delivery → Inspection → Invoice → ProcurementReport

**Key Features:**
- End-to-end procurement workflow
- Quality inspection with pass/fail status
- Invoice management and total calculation
- `calculateTotal()` for procurement analytics

### 5. 🎓 Attendance Management System (`q5`)
**Inheritance Chain:** Entity → Institution → Department → Course → Instructor → Student → ClassSession → AttendanceRecord → LeaveRequest → AttendanceSummary

**Key Features:**
- Educational institution attendance tracking
- Leave request approval system
- Percentage-based attendance calculation
- `generateSummary()` with performance analytics

### 6. 💰 RSSB Payroll System (`q6`)
**Inheritance Chain:** Entity → Organization → Department → Employee → PayrollPeriod → SalaryStructure → Deduction → Allowance → Payroll → Payslip

**Key Features:**
- Rwanda Social Security Board compliance
- Automated RSSB contribution calculation (5%)
- PAYE tax and deduction management
- Professional `generatePayslip()` formatting

---

## 🛠️ Technical Implementation

### 🔧 Core OOP Principles Demonstrated
- **Inheritance:** 10-class deep hierarchies per system
- **Encapsulation:** Private fields with public accessors
- **Abstraction:** Method implementation in final classes
- **Validation:** Comprehensive input validation throughout

### 📝 Validation Standards
- All numeric fields validated for positive values
- Email formats verified with regex patterns
- Phone numbers require exact digit counts
- Date fields prevent null values
- Custom exceptions for business logic errors

### 🎯 Key Methods Implemented
- `generateReport()` - Stock management summaries
- `calculateFare()` - Flight pricing computations
- `computeTax()` - Revenue calculations
- `calculateTotal()` - Procurement analytics
- `generateSummary()` - Attendance percentages
- `generatePayslip()` - Professional payroll documents

---

