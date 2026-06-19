# Enterprise Level RBAC Architecture

## Overview

This repository contains the system design, database architecture, and Entity Relationship Diagram (ERD) for an Enterprise Invoice Approval Workflow System.

The goal of this architecture is to provide a scalable, configurable, and enterprise-ready workflow engine capable of handling multi-level invoice approvals based on business rules without requiring code changes.

---

## Business Problem

In real-world organizations, invoice approvals are not always straightforward.

Different invoice amounts may require different approval hierarchies:

| Invoice Amount | Approval Flow                               |
| -------------- | ------------------------------------------- |
| ₹25K           | Reviewer                                    |
| ₹2L            | Reviewer → Finance Manager                  |
| ₹20L           | Reviewer → Finance Manager → Director → CFO |

As organizations grow, approval chains, roles, permissions, and business rules evolve. Hardcoding these workflows makes systems difficult to maintain.

This architecture addresses that challenge by making workflows configurable through the database.

---

## Core Features

### Identity & Access Management

* Users
* Roles
* Permissions
* User-Role Mapping
* Role-Permission Mapping

### Organization Management

* Multi-Tenant Organizations

### Workflow Engine

* Dynamic Workflow Configuration
* Workflow Rules
* Workflow Steps
* Amount-Based Routing

### Invoice Management

* Invoice Creation
* Invoice Documents
* Approval Tracking

### Approval Process

* Multi-Level Approvals
* Approval History
* Escalation Rules
* Delegation Management

### Monitoring & Auditing

* Notifications
* Audit Logs
* Activity Tracking

### Data Lifecycle

* Soft Deletes
* Active / Inactive Status
* Created / Updated Timestamps

---

## Database Design Goals

* Scalability
* Maintainability
* Extensibility
* Security
* Auditability
* Multi-Tenant Support
* Configurable Business Rules

---

## Database Architecture

The system consists of the following core entities:

### Access Control

* users
* roles
* permissions
* user_roles
* role_permissions

### Organization

* organizations

### Workflow Engine

* workflows
* workflow_rules
* workflow_steps

### Invoice Domain

* invoices
* invoice_documents
* invoice_approvals

### Enterprise Features

* approval_histories
* delegations
* escalation_rules
* notifications
* audit_logs

---

## Normalization

The database design follows standard normalization practices:

* First Normal Form (1NF)
* Second Normal Form (2NF)
* Third Normal Form (3NF)

The schema minimizes redundancy while maintaining flexibility and scalability.

---

## Architecture Evaluation

| Factor               | Rating   |
| -------------------- | -------- |
| Naming Consistency   | 9.5 / 10 |
| Normalization        | 9.5 / 10 |
| Scalability          | 8.5 / 10 |
| Security             | 9 / 10   |
| Maintainability      | 9 / 10   |
| Extensibility        | 9.5 / 10 |
| Auditability         | 9 / 10   |
| Enterprise Readiness | 8.5 / 10 |

**Overall Architecture Score: 9.1 / 10**

---

## Technologies Considered

* PostgreSQL
* Spring Boot
* JPA / Hibernate
* RBAC (Role-Based Access Control)

---

## Design Principles

* Database-driven workflow configuration
* Separation of concerns
* Configurable approval chains
* Enterprise-grade authorization model
* Audit-friendly architecture
* Future scalability

---

## Entity Relationship Diagram

The complete ERD is included in this repository.
<img width="1036" height="780" alt="image" src="https://github.com/user-attachments/assets/a69fb7e9-9175-4074-ab95-200adc99985c" />


---

## Author

Apurv Sinha

B.Tech Computer Science Engineering

Focused on Backend Development, Database Design, System Design, and Enterprise Application Architecture.
