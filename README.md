# SQL-Query_Formatter

SQL Query Formatter

  * A Spring Boot–based web application that formats and de-formats SQL queries safely using AST-based parsing instead of regex or string manipulation.
  * The tool is designed to handle complex, real-world SQL (joins, subqueries, functions) while preserving correctness.

Problem Statement:

  * Raw SQL queries are often hard to read, debug, and review.
  * Naive formatting approaches using string replacements fail for nested and complex queries.

This application solves the problem by:

  * Parsing SQL into an Abstract Syntax Tree (AST)
  * Reconstructing SQL deterministically for formatting and de-formatting

Architecture:

      Client (HTML / JS)
              |
              |  POST /format | POST /deformat
              v
      Spring Boot Controller
              |
              v
      SQL Formatter Service
              |
              v
      JSqlParser (AST Parsing)
              |
              v
      Formatted / De-formatted SQL

Key Design Decisions:

  * AST-based parsing ensures correctness and safety
  * Clear separation of concerns (Controller → Service)
  * Stateless REST endpoints for easy extensibility (CLI / Plugin)

Features:

  * Format SQL into readable, structured layout
  * De-format SQL into compact single-line queries
  * Handles joins, subqueries, and nested expressions
  * Minimal, distraction-free web UI

Tech Stack: 

  * Java 17
  * Spring Boot
  * JSqlParser
  * HTML, CSS, JavaScript

Run Locally: 

  * Clone the repository
  * Start the Spring Boot application
  * Open http://localhost:8080/index.html

Future Enhancements:

  * Configurable formatting rules
  * SQL keyword case normalization
  * Database-specific formatting (Oracle / MySQL)
  * IntelliJ plugin or CLI tool
