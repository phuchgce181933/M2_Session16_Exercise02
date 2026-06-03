import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {

        List<Event> events = new ArrayList<>();

        while (true) {

            System.out.println("Nhập tên sự kiện (hoặc 'exit' để thoát):");
            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Không thể nhập chuỗi trống");
                continue;
            }

            if (name.equalsIgnoreCase("exit")
                    || name.equalsIgnoreCase("ra")) {
                break;
            }

            LocalDateTime startDate;
            LocalDateTime endDate;

            while (true) {
                try {
                    System.out.println(
                            "Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm):");

                    String startInput = sc.nextLine();

                    startDate =
                            LocalDateTime.parse(startInput, formatter);

                    break;

                } catch (DateTimeParseException e) {
                    System.out.println("Nhập ngày không hợp lệ");
                }
            }

            while (true) {
                try {
                    System.out.println(
                            "Nhập thời gian kết thúc (dd-MM-yyyy HH:mm):");

                    String endInput = sc.nextLine();

                    endDate =
                            LocalDateTime.parse(endInput, formatter);

                    if (endDate.isBefore(startDate)) {
                        System.out.println(
                                "Thời gian kết thúc phải sau thời gian bắt đầu");
                        continue;
                    }

                    break;

                } catch (DateTimeParseException e) {
                    System.out.println("Nhập ngày không hợp lệ");
                }
            }

            events.add(new Event(name, startDate, endDate));
        }

        System.out.println("\nDanh sách sự kiện:\n");

        for (Event event : events) {
            System.out.println(event);
            System.out.println();
        }
    }
}