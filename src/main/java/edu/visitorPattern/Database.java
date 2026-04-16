package edu.visitorPattern;

// --- Concrete Element 2: Database ---
public class Database implements InfraResource {
  private final String name;
  private final int storageTb;
  private final boolean encrypted;

  public Database(String name, int storageTb, boolean encrypted) {
    this.name = name;
    this.storageTb = storageTb;
    this.encrypted = encrypted;
  }

  public String getName() { return name; }
  public int getStorageTb() { return storageTb; }
  public boolean isEncrypted() { return encrypted; }

  @Override
  public void accept(InfraVisitor visitor) {
    visitor.visit(this);
  }
}