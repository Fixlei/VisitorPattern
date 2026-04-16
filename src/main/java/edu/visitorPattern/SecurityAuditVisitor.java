package edu.visitorPattern;
// --- Visitor 2: Security audit ---

public class SecurityAuditVisitor implements InfraVisitor {
  private int issueCount = 0;

  @Override
  public void visit(Server s) {
    if (!s.hasFirewall()) {
      System.out.printf("  [WARN] Server [%s]: No firewall enabled%n", s.getName());
      issueCount++;
    } else {
      System.out.printf("  [OK]   Server [%s]: Firewall active%n", s.getName());
    }
  }

  @Override
  public void visit(Database db) {
    if (!db.isEncrypted()) {
      System.out.printf("  [WARN] Database [%s]: Not encrypted%n", db.getName());
      issueCount++;
    } else {
      System.out.printf("  [OK]   Database [%s]: Encrypted%n", db.getName());
    }
  }

  @Override
  public void visit(CloudStorage cs) {
    // Company policy: no data outside US
    if (!cs.getRegion().startsWith("us")) {
      System.out.printf("  [WARN] CloudStorage [%s]: Region %s violates data policy%n",
          cs.getBucketName(), cs.getRegion());
      issueCount++;
    } else {
      System.out.printf("  [OK]   CloudStorage [%s]: Region compliant%n",
          cs.getBucketName());
    }
  }

  public int getIssueCount() { return issueCount; }
}