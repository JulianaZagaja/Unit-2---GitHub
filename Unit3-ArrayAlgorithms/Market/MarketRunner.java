public class MarketRunner {
    public static void main(String[] args) {
        PriceFeed feed = new PriceFeed("NVDA");
        MarketMonitor market = new MarketMonitor();

        int count = 0;

        try {
            while (count != 50) {

                String data = feed.fetchPrice();

                int start = data.indexOf(":") + 1;
                int end = data.indexOf(",");

                double price = Double.parseDouble(data.substring(start, end));

                market.processTick(price);

                System.out.println(market);

                Thread.sleep(5000);

                count++;
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}