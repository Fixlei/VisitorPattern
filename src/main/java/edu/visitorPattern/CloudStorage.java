package edu.visitorPattern;

// --- Concrete Element 3: CloudStorage ---
public class CloudStorage implements InfraResource {
  private final String bucketName;
  private final int storageTb;
  private final String region;

  public CloudStorage(String bucketName, int storageTb, String region) {
    this.bucketName = bucketName;
    this.storageTb = storageTb;
    this.region = region;
  }

  public String getBucketName() { return bucketName; }
  public int getStorageTb() { return storageTb; }
  public String getRegion() { return region; }

  @Override
  public void accept(InfraVisitor visitor) {
    visitor.visit(this);
  }
}