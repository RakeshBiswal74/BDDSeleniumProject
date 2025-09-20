package runners;

import fi.iki.elonen.NanoHTTPD;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.awt.Desktop;
import java.net.URI;

public class ReportServer extends NanoHTTPD {
    private static final int PORT = 8080;
    private static final String REPORT_DIR = "target/cucumber-html-reports";
    private static final String INDEX_FILE = "overview-features.html";

    public ReportServer() throws IOException {
        super(PORT);
        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        System.out.println("Report server started at http://localhost:" + PORT + "/" + INDEX_FILE);
        openReportInBrowser();
    }

    @Override
    public Response serve(IHTTPSession session) {
        String uri = session.getUri();
        if (uri.equals("/")) {
            uri = "/" + INDEX_FILE;
        }
        File file = new File(REPORT_DIR + uri);
        if (file.exists() && !file.isDirectory()) {
            try (FileInputStream fis = new FileInputStream(file)) {
                return newFixedLengthResponse(Response.Status.OK, getMimeTypeForFile(uri), fis, file.length());
            } catch (IOException e) {
                return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, NanoHTTPD.MIME_PLAINTEXT, "Error reading file");
            }
        } else {
            return newFixedLengthResponse(Response.Status.NOT_FOUND, NanoHTTPD.MIME_PLAINTEXT, "File not found");
        }
    }

    private void openReportInBrowser() {
        try {
            Desktop.getDesktop().browse(new URI("http://localhost:" + PORT + "/" + INDEX_FILE));
        } catch (Exception e) {
            System.out.println("Could not open browser: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            new ReportServer();
        } catch (IOException e) {
            System.err.println("Could not start server: " + e.getMessage());
        }
    }
}