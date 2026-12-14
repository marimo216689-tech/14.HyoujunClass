package hyoujun14;
    import java.time.LocalDate;
    import java.time.LocalDateTime;
    import java.time.LocalTime;
    import java.time.ZonedDateTime;

public class Main {
    public static void main(String[] args) {
        // 1. 現在の時刻情報を表示
        LocalDate today = LocalDate.now();
        LocalTime nowTime = LocalTime.now();
        LocalDateTime nowDateTime = LocalDateTime.now();
        ZonedDateTime zonedNow = ZonedDateTime.now();

        System.out.println("今日は"  + today);
        System.out.println("時間は" + nowTime);
        System.out.println("現在日時は " + nowDateTime);
        System.out.println("タイムゾーンあり日時は " + zonedNow);

        // 2. 指定した日付でのインスタンスを生成して表示
        LocalDate todaysDate = LocalDate.of(2026, 12, 10);
        System.out.println("指定した日: " + todaysDate);

        // 3. 指定した日付の前後を表示（1ヶ月前・1週間前・1日前・1日後・1週間後・1ヶ月後）
        System.out.println("1ヶ月前: " + todaysDate.minusMonths(1));
        System.out.println("1週間前: " + todaysDate.minusWeeks(1));
        System.out.println("1日前: " + todaysDate.minusDays(1));
        System.out.println("1日後: " + todaysDate.plusDays(1));
        System.out.println("1週間後: " + todaysDate.plusWeeks(1));
        System.out.println("1ヶ月後: " + todaysDate.plusMonths(1));

        // 4. 文字列から日付を生成して表示
        String input = "2026-12-25";
        LocalDate xmas = LocalDate.parse(input);
        System.out.println("クリスマスは" + xmas);
    }
}

