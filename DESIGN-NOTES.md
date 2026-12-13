# Design Notes

## Tutorial 7: repository layer

- **Modularity:** I applied dependency inversion: `ProductService` depends only on the `ProductRepository` interface (`repository/ProductRepository.java`), and the storage details live in `InMemoryProductRepository`.
- **Testability:** because `ProductService` and `ProductController` get their dependencies through the constructor, I can now create them in a test with `new` and pass in a fake repository, which I couldn't do with a private `@Autowired` field.
- **Swap test:** moving to a database would only mean adding a new class that implements `ProductRepository`; `ProductService` and `ProductController` would not change at all.
