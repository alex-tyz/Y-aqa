package constants;

public class Endpoints {
    private Endpoints() {}
    public static final String RESOURCES = "/resources";
    public static final String COPY = "/resources/copy";
    public static final String MOVE = "/resources/move";
    public static final String FILES = "/resources/files";
    public static final String LAST_UPLOADED = "/resources/last-uploaded";
    public static final String DOWNLOAD = "/resources/download";
    public static final String UPLOAD = "/resources/upload";
    public static final String PUBLISH = "/resources/publish";
    public static final String UNPUBLISH = "/resources/unpublish";

    public static final String TRASH = "/trash/resources";
    public static final String TRASH_RESTORE = "/trash/resources/restore";

    public static final String PUBLIC = "/public/resources";
    public static final String PUBLIC_DOWNLOAD = "/public/resources/download";

    public static final String OPERATIONS = "/operations";
}
