package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import client.*;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseTest {

    protected DiskClient            diskClient;
    protected ResourcesClient       resources;
    protected TrashClient           trash;
    protected PublicResourcesClient publicResources;
    protected OperationsClient      operations;

    private final List<String> foldersToCleanup = new ArrayList<>();

    @BeforeEach
    void setUp() {
        diskClient = new DiskClient();
        resources = new ResourcesClient();
        trash = new TrashClient();
        publicResources = new PublicResourcesClient();
        operations = new OperationsClient();
    }

    @AfterEach
    void tearDown() {
        foldersToCleanup.forEach(path -> {
            try {resources.delete(path, true);
            } catch (Exception ignored) {}
        });
        foldersToCleanup.clear();
    }


    protected void registerForCleanup(String path) {
        foldersToCleanup.add(path);
    }
}
