package edu.visitorPattern;
// --- Visitor 1: Monthly cost estimation ---

public class CostEstimationVisitor implements InfraVisitor {
  private double totalMonthlyCost = 0.0;

  @Override
  public void visit(Server s) {
    // $50 per CPU core + $10 per GB RAM per month
    double cost = s.getCpuCores() * 50.0 + s.getRamGb() * 10.0;
    System.out.printf("  Server [%s]: $%.2f/month%n", s.getName(), cost);
    totalMonthlyCost += cost;
  }

  @Override
  public void visit(Database db) {
    // $200 per TB, encrypted adds 20% overhead
    double cost = db.getStorageTb() * 200.0;
    if (db.isEncrypted()) {
      cost *= 1.20;
    }
    System.out.printf("  Database [%s]: $%.2f/month%n", db.getName(), cost);
    totalMonthlyCost += cost;
  }

  @Override
  public void visit(CloudStorage cs) {
    // $100 per TB, US regions cheaper than EU
    double rate = cs.getRegion().startsWith("us") ? 100.0 : 130.0;
    double cost = cs.getStorageTb() * rate;
    System.out.printf("  CloudStorage [%s] (%s): $%.2f/month%n",
        cs.getBucketName(), cs.getRegion(), cost);
    totalMonthlyCost += cost;
  }

  public double getTotalMonthlyCost() { return totalMonthlyCost; }
}