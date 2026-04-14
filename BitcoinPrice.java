import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class BitcoinPrice {

    // Arrays for number to words
    static String[] ones = {"", "One", "Two", "Three", "Four", "Five", "Six",
            "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};

    static String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety"};

    // Function to convert number into words (Indian format)
    public static String convertToWords(int num) {
        if (num == 0) return "Zero";
        return convert(num).trim();
    }

    private static String convert(int num) {
        if (num < 20)
            return ones[num];
        else if (num < 100)
            return tens[num / 10] + " " + ones[num % 10];
        else if (num < 1000)
            return ones[num / 100] + " Hundred " + convert(num % 100);
        else if (num < 100000)
            return convert(num / 1000) + " Thousand " + convert(num % 1000);
        else if (num < 10000000)
            return convert(num / 100000) + " Lakh " + convert(num % 100000);
        else
            return convert(num / 10000000) + " Crore " + convert(num % 10000000);
    }

    public static void main(String[] args) {

        try {
            // API URL
            URL url = new URL("https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur");

            // Open connection
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Read response
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            String response = br.readLine();

            // 🔥 Correct extraction of INR value
            String inrValue = response.split("\"inr\":")[1].split(",")[0];

            int price = (int) Double.parseDouble(inrValue);

            // Output
            System.out.println("Bitcoin INR Price: " + price);
            System.out.println("In Words: " + convertToWords(price));

        } catch (Exception e) {
            System.out.println("Error occurred:");
            e.printStackTrace();
        }
    }
}