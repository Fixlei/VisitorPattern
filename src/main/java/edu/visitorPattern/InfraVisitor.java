package edu.visitorPattern;

/**
 * Visitor interface.
 */
public interface InfraVisitor {
  void visit(Server server);
  void visit(Database database);
  void visit(CloudStorage storage);
}
