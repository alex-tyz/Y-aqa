package constants;

public final class ApiErrors {
    private ApiErrors() {}
    public static final String DISK_NOT_FOUND = "DiskNotFoundError";
    public static final String UNAUTHORIZED = "UnauthorizedError";
    public static final String PATH_POINTS_TO_EXISTENT_DIR = "DiskPathPointsToExistentDirectoryError";
    public static final String OPERATION_NOT_FOUND = "DiskOperationNotFoundError";
}
