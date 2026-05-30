package factory;

import model.ResourcePatch;

import java.util.Map;
import java.util.UUID;

public final class TestDataFactory {

    private TestDataFactory() {}

    public static String uniqueFolderPath(String prefix) {
        return "/" + prefix + "_" + UUID.randomUUID().toString().substring(0, 8);
    }
    public static ResourcePatch patch(Map<String, String> properties) {
        return new ResourcePatch(properties);
    }
}