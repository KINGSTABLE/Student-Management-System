# Project Problem Statement

## Problem Statement
In many academic institutions, tracking student credit limits across different semesters is handled manually or through disjointed systems. [cite_start]This often leads to students inadvertently registering for more credits than allowed, causing administrative overhead and delays in semester progression[cite: 8, 10].

## Scope of the Project
The **Student Credit & Semester Management System** is designed to automate the tracking of student academic profiles. The scope includes:
* Managing student personal and academic details.
* Tracking semester registrations.
* Enforcing credit limits dynamically using exception handling.
* Generating reports for student data.

## Target Users
* **Administrators:** Who manage student records and ensure policy compliance.
* **Faculty Advisors:** Who monitor student progress and credit loads.

## High-Level Features
1.  **Student Management:** Inheritance-based design (`Person` -> `Student`) to manage profiles.
2.  **Search Functionality:** Implementation of `Searchable` interface to find students efficiently.
3.  **Credit Control:** Custom exception `MaxCreditLimitExceededException` to prevent invalid course loads.
4.  **Reporting:** `ReportGenerator` utility to export student status.
