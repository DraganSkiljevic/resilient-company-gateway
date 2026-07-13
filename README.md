# Resilient Company Gateway

A Spring Boot backend service that aggregates company data from multiple third-party providers while providing automatic failover, response normalization, and verification tracking.

The service attempts to retrieve company information from a primary (free) provider and automatically falls back to a secondary (premium) provider when the primary service is unavailable or returns no results. It exposes a unified API for clients, filters inactive companies, and stores verification requests for later retrieval.

## Features

* REST API built with Spring Boot
* Automatic fallback between third-party providers
* Unified response model regardless of provider format
* Active company filtering
* Verification request tracking using unique identifiers (GUID)
* Verification history retrieval
* Simulated third-party service failures for resilience testing
* JSON-based mock company data
