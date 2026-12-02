import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * A small command-line test case management application.
 * Uses only the Java standard library.
 */
public class test_Case_Manager {
    private static final Path DATA_FILE = Paths.get("data", "test-cases.csv");
    private static final Scanner INPUT = new Scanner(System.in);
    private static final List<TestCase> TEST_CASES = new ArrayList<TestCase>();
    private static int nextId = 1;

    public static void main(String[] args) {
        loadTestCases();
        System.out.println("==================================");
        System.out.println("       TESTCASE MANAGER");
        System.out.println("==================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = readLine("Choose an option: ").trim();

            switch (choice) {
                case "1": addTestCase(); break;
                case "2": viewAllTestCases(); break;
                case "3": updateStatus(); break;
                case "4": searchTestCases(); break;
                case "5": showSummary(); break;
                case "6":
                    saveTestCases();
                    running = false;
                    System.out.println("Changes saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Add test case");
        System.out.println("2. View all test cases");
        System.out.println("3. Update test case status");
        System.out.println("4. Search test cases");
        System.out.println("5. View execution summary");
        System.out.println("6. Save and exit");
    }

    private static void addTestCase() {
        System.out.println("\n--- Add Test Case ---");
        String title = readNonEmpty("Test case title: ");
        String description = readNonEmpty("Description: ");
        String expected = readNonEmpty("Expected result: ");

        TestCase testCase = new TestCase(nextId++, title, description, expected, "NOT_EXECUTED");
        TEST_CASES.add(testCase);
        saveTestCases();
        System.out.println("Test case added successfully. ID: " + testCase.getId());
    }

    private static void viewAllTestCases() {
        System.out.println("\n--- All Test Cases ---");
        if (TEST_CASES.isEmpty()) {
            System.out.println("No test cases found. Add a test case first.");
            return;
        }
        printHeader();
        for (TestCase testCase : TEST_CASES) {
            printTestCase(testCase);
        }
    }

    private static void updateStatus() {
        System.out.println("\n--- Update Test Case Status ---");
        int id = readPositiveInteger("Enter test case ID: ");
        TestCase testCase = findById(id);

        if (testCase == null) {
            System.out.println("No test case found with ID " + id + ".");
            return;
        }

        System.out.println("1. PASS");
        System.out.println("2. FAIL");
        System.out.println("3. NOT_EXECUTED");
        String choice = readLine("Choose new status: ").trim();

        String status;
        switch (choice) {
            case "1": status = "PASS"; break;
            case "2": status = "FAIL"; break;
            case "3": status = "NOT_EXECUTED"; break;
            default:
                System.out.println("Invalid status selection. No changes made.");
                return;
        }

        testCase.setStatus(status);
        saveTestCases();
        System.out.println("Status updated successfully.");
    }

    private static void searchTestCases() {
        System.out.println("\n--- Search Test Cases ---");
        String keyword = readNonEmpty("Enter a title keyword: ").toLowerCase(Locale.ROOT);
        boolean found = false;

        for (TestCase testCase : TEST_CASES) {
            if (testCase.getTitle().toLowerCase(Locale.ROOT).contains(keyword)
                    || testCase.getDescription().toLowerCase(Locale.ROOT).contains(keyword)) {
                if (!found) {
                    printHeader();
                }
                printTestCase(testCase);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching test cases found.");
        }
    }

    private static void showSummary() {
        int passed = 0;
        int failed = 0;
        int notExecuted = 0;

        for (TestCase testCase : TEST_CASES) {
            if ("PASS".equals(testCase.getStatus())) {
                passed++;
            } else if ("FAIL".equals(testCase.getStatus())) {
                failed++;
            } else {
                notExecuted++;
            }
        }

        int total = TEST_CASES.size();
        System.out.println("\n--- Test Execution Summary ---");
        System.out.println("Total test cases : " + total);
        System.out.println("Passed           : " + passed);
        System.out.println("Failed           : " + failed);
        System.out.println("Not executed     : " + notExecuted);
        if (total > 0) {
            double passRate = (passed * 100.0) / total;
            System.out.printf(Locale.ROOT, "Pass percentage  : %.2f%%%n", passRate);
        } else {
            System.out.println("Pass percentage  : N/A");
        }
    }

    private static TestCase findById(int id) {
        for (TestCase testCase : TEST_CASES) {
            if (testCase.getId() == id) {
                return testCase;
            }
        }
        return null;
    }

    private static void printHeader() {
        System.out.printf("%-5s | %-24s | %-14s | %s%n", "ID", "TITLE", "STATUS", "EXPECTED RESULT");
        System.out.println("----------------------------------------------------------------------------");
    }

    private static void printTestCase(TestCase testCase) {
        System.out.printf("%-5d | %-24s | %-14s | %s%n",
                testCase.getId(),
                shorten(testCase.getTitle(), 24),
                testCase.getStatus(),
                testCase.getExpectedResult());
    }

    private static String shorten(String value, int maxLength) {
        if (value.length() <= maxLength) {
            return value;
        }
        return value.substring(0, maxLength - 3) + "...";
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return INPUT.nextLine();
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            String value = readLine(prompt).trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readPositiveInteger(String prompt) {
        while (true) {
            String value = readLine(prompt).trim();
            try {
                int number = Integer.parseInt(value);
                if (number > 0) {
                    return number;
                }
            } catch (NumberFormatException ignored) {
                // Show the validation message below.
            }
            System.out.println("Please enter a valid positive number.");
        }
    }

    private static void loadTestCases() {
        if (!Files.exists(DATA_FILE)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(DATA_FILE, StandardCharsets.UTF_8)) {
            String line = reader.readLine(); // Header row
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                List<String> columns = parseCsvLine(line);
                if (columns.size() != 5) {
                    System.out.println("Skipping an invalid data row in " + DATA_FILE);
                    continue;
                }
                try {
                    int id = Integer.parseInt(columns.get(0));
                    String status = normalizeStatus(columns.get(4));
                    TEST_CASES.add(new TestCase(id, columns.get(1), columns.get(2),
                            columns.get(3), status));
                    if (id >= nextId) {
                        nextId = id + 1;
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Skipping an invalid data row: " + ex.getMessage());
                }
            }
        } catch (IOException ex) {
            System.out.println("Could not load saved test cases: " + ex.getMessage());
        }
    }

    private static void saveTestCases() {
        try {
            Files.createDirectories(DATA_FILE.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(DATA_FILE, StandardCharsets.UTF_8)) {
                writer.write("id,title,description,expected_result,status");
                writer.newLine();
                for (TestCase testCase : TEST_CASES) {
                    writer.write(csv(testCase.getId()) + ","
                            + csv(testCase.getTitle()) + ","
                            + csv(testCase.getDescription()) + ","
                            + csv(testCase.getExpectedResult()) + ","
                            + csv(testCase.getStatus()));
                    writer.newLine();
                }
            }
        } catch (IOException ex) {
            System.out.println("Could not save test cases: " + ex.getMessage());
        }
    }

    private static String csv(Object value) {
        String text = String.valueOf(value);
        return "\"" + text.replace("\"", "\"\"") + "\"";
    }

    // Handles quoted CSV fields, including commas and escaped quote characters.
    private static List<String> parseCsvLine(String line) {
        List<String> values = new ArrayList<String>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (ch == ',' && !inQuotes) {
                values.add(current.toString());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }
        values.add(current.toString());
        return values;
    }

    private static String normalizeStatus(String status) {
        String normalized = status.trim().toUpperCase(Locale.ROOT);
        if (!"PASS".equals(normalized) && !"FAIL".equals(normalized)
                && !"NOT_EXECUTED".equals(normalized)) {
            throw new IllegalArgumentException("Unknown status: " + status);
        }
        return normalized;
    }

    private static class TestCase {
        private final int id;
        private final String title;
        private final String description;
        private final String expectedResult;
        private String status;

        TestCase(int id, String title, String description, String expectedResult, String status) {
            this.id = id;
            this.title = title;
            this.description = description;
            this.expectedResult = expectedResult;
            this.status = normalizeStatus(status);
        }

        int getId() { return id; }
        String getTitle() { return title; }
        String getDescription() { return description; }
        String getExpectedResult() { return expectedResult; }
        String getStatus() { return status; }
        void setStatus(String status) { this.status = normalizeStatus(status); }
    }
}
