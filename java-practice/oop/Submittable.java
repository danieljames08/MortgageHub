public interface Submittable {
    void submit();                 // automatically public and abstract
    String getStatus();

    default boolean isSubmitted() {          // Java 8: a method with a body
        return "SUBMITTED".equals(getStatus());
    }
}

