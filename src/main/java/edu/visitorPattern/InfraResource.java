package edu.visitorPattern;

// =====================================================
// VISITOR PATTERN — IT SERVICES COMPANY
// =====================================================
// Scenario: An IT company manages different infrastructure
// resources (Server, Database, CloudStorage). Operations
// like cost estimation, security auditing, and capacity
// reporting need to run across all resources — but each
// resource type has different rules for each operation.
//
// Why Visitor? The resource types are stable (servers,
// databases, storage). But business operations change
// constantly — new compliance checks, new pricing models,
// new monitoring dashboards. Each new operation becomes
// a new Visitor class.
// =====================================================

/**
 * Element interface.
 */
public interface InfraResource {
  public void accept(InfraVisitor visitor);
}
