package edu.visitorPattern;
// --- Concrete Element 1: Server ---

/**
 * Server.
 */
public class Server implements InfraResource {
  private final String name;
  private final int cpuCores;
  private final int ramGb;
  private final boolean hasFirewall;

  public Server(String name, int cpuCores, int ramGb, boolean hasFirewall) {
    this.name = name;
    this.cpuCores = cpuCores;
    this.ramGb = ramGb;
    this.hasFirewall = hasFirewall;
  }

  public String getName() { return name; }
  public int getCpuCores() { return cpuCores; }
  public int getRamGb() { return ramGb; }
  public boolean hasFirewall() { return hasFirewall; }

  @Override
  public void accept(InfraVisitor visitor) {
    visitor.visit(this);
  }
}
