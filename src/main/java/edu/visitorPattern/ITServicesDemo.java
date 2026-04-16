package edu.visitorPattern;
import java.util.Arrays;
import java.util.List;

public class ITServicesDemo {
  public static void main(String[] args) {
    // Company's infrastructure inventory
    List<InfraResource> resources = Arrays.asList(
        new Server("web-prod-01", 8, 32, true),
        new Server("api-staging", 4, 16, false),   // no firewall!
        new Database("users-db", 2, true),
        new Database("logs-db", 5, false),          // not encrypted!
        new CloudStorage("backups", 10, "us-east-1"),
        new CloudStorage("eu-archive", 3, "eu-west-1") // non-US region!
    );

    // Operation 1: Cost estimation
    System.out.println("=== Monthly Cost Estimation ===");
    CostEstimationVisitor cost = new CostEstimationVisitor();
    for (InfraResource r : resources) {
      r.accept(cost);
    }
    System.out.printf("Total monthly cost: $%.2f%n%n", cost.getTotalMonthlyCost());

    // Operation 2: Security audit
    System.out.println("=== Security Audit ===");
    SecurityAuditVisitor audit = new SecurityAuditVisitor();
    for (InfraResource r : resources) {
      r.accept(audit);
    }
    System.out.printf("Security issues found: %d%n", audit.getIssueCount());

    // To add Operation 3 (e.g., CapacityReportVisitor),
    // create a new class — zero changes to Server, Database, CloudStorage.
  }
}