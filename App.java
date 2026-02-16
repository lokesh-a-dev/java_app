// import com.sun.net.httpserver.HttpServer;
// import com.sun.net.httpserver.HttpExchange;
// import java.io.IOException;
// import java.io.OutputStream;
// import java.net.InetSocketAddress;
// import java.lang.management.ManagementFactory;
// import java.lang.management.OperatingSystemMXBean;
// import java.time.LocalDateTime;
// import java.util.concurrent.Executors;

// public class App {

//     private static long requestCount = 0;
//     private static long startTime = System.currentTimeMillis();

//     public static void main(String[] args) throws Exception {

//         System.out.println("Starting Super Java Application...");

//         // Start background worker
//         startBackgroundWorker();

//         // Start HTTP server
//         startHttpServer();

//     }

//     private static void startHttpServer() throws IOException {

//         HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

//         server.createContext("/", App::handleRoot);
//         server.createContext("/health", App::handleHealth);
//         server.createContext("/metrics", App::handleMetrics);
//         server.createContext("/info", App::handleInfo);

//         server.setExecutor(Executors.newFixedThreadPool(5));

//         server.start();

//         System.out.println("HTTP Server started on port 8080");

//     }

//     private static void handleRoot(HttpExchange exchange) throws IOException {

//         requestCount++;

//         String response =
//                 "Super Java App Running\n" +
//                 "Time: " + LocalDateTime.now() + "\n" +
//                 "Request Count: " + requestCount + "\n";

//         sendResponse(exchange, response);

//     }

//     private static void handleHealth(HttpExchange exchange) throws IOException {

//         String response = "STATUS: HEALTHY\n";

//         sendResponse(exchange, response);

//     }

//     private static void handleMetrics(HttpExchange exchange) throws IOException {

//         long uptime = (System.currentTimeMillis() - startTime) / 1000;

//         Runtime runtime = Runtime.getRuntime();

//         String response =
//                 "Uptime: " + uptime + " seconds\n" +
//                 "Memory Used: " + (runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024 + " MB\n" +
//                 "Memory Max: " + runtime.maxMemory() / 1024 / 1024 + " MB\n" +
//                 "Request Count: " + requestCount + "\n";

//         sendResponse(exchange, response);

//     }

//     private static void handleInfo(HttpExchange exchange) throws IOException {

//         OperatingSystemMXBean os = ManagementFactory.getOperatingSystemMXBean();

//         String response =
//                 "OS: " + os.getName() + "\n" +
//                 "Architecture: " + os.getArch() + "\n" +
//                 "Processors: " + os.getAvailableProcessors() + "\n" +
//                 "Java Version: " + System.getProperty("java.version") + "\n";

//         sendResponse(exchange, response);

//     }

//     private static void sendResponse(HttpExchange exchange, String response) throws IOException {

//         exchange.sendResponseHeaders(200, response.length());

//         OutputStream os = exchange.getResponseBody();

//         os.write(response.getBytes());

//         os.close();

//     }

//     private static void startBackgroundWorker() {

//         Thread worker = new Thread(() -> {

//             while(true) {

//                 try {

//                     System.out.println("[WORKER] Running background task at " + LocalDateTime.now());

//                     Thread.sleep(5000);

//                 } catch(Exception e) {

//                     System.out.println("Worker error: " + e);

//                 }

//             }

//         });

//         worker.setDaemon(true);

//         worker.start();

//     }

// }


import java.time.LocalDateTime;
import java.net.InetAddress;

public class App {

    public static void main(String[] args) {

        System.out.println("Application Started");

        try {
            String hostname = InetAddress.getLocalHost().getHostName();
            String ip = InetAddress.getLocalHost().getHostAddress();

            System.out.println("Host: " + hostname);
            System.out.println("IP: " + ip);
            System.out.println("Time: " + LocalDateTime.now());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Application Finished");
    }
}

