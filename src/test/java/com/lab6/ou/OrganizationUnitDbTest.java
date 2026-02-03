package com.lab6.ou;

import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.Assert.assertTrue;

@SpringBootTest
public class OrganizationUnitDbTest {

    @Autowired
    private OrganizationUnitRepository repo;

    @Test
    public void insertAndFind() {
        String id = "OU_TEST";

        // cleanup nếu đã có
        if (repo.existsById(id)) {
            repo.deleteById(id);
        }

        OrganizationUnit ou = new OrganizationUnit();
        ou.setUnitId(id);
        ou.setName("Test");
        ou.setDescription("From test");

        repo.save(ou);

        assertTrue(repo.existsById(id));

        // cleanup
        repo.deleteById(id);
    }
}
