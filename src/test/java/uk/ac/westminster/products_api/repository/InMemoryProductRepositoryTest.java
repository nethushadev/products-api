package uk.ac.westminster.products_api.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.product.DigitalProduct;
import uk.ac.westminster.products_api.product.Product;

import static org.junit.jupiter.api.Assertions.*;

// No Mockito: the repository has no collaborators, so we just use new.
class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();   // fresh for every test
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        Product saved = repository.save(notes);

        assertNotNull(saved.getId());   // seed data exists, so don't assume id 1
        assertSame(notes, repository.findById(saved.getId()).get());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        assertTrue(repository.findById(999L).isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        Product saved = repository.save(
                new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1));

        repository.delete(saved.getId());

        assertTrue(repository.findById(saved.getId()).isEmpty());
    }

    @Test
    void shouldReturnCopyFromFindAll() {
        int before = repository.findAll().size();

        repository.findAll().clear();

        assertEquals(before, repository.findAll().size());
    }
}
