import java.util.List;
import java.util.Scanner;


    public enum notificationChannel {
        SMS("SMS") {
            @Override
            public String dispatch(String recipient, String message) {
                return "SMS sent to " + recipient + ": " + message;
            }
        },
        EMAIL("EMAIL") {
            @Override
            public String dispatch(String recipient, String message) {
                return "Email sent to " + recipient + ": " + message;
            }
        },
        PUSH_NOTIFICATION("PUSH_NOTIFICATION") {
            @Override
            public String dispatch(String recipient, String message) {
                return "Notification Centre alert for " + recipient + ": " + message;
            }
        };

        private final String label;

        notificationChannel(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }

        public abstract String dispatch(String recipient, String message);
    }

    public static class ChannelOption {
        private final int optionNumber;
        private final notificationChannel channel;

        public ChannelOption(int optionNumber, notificationChannel channel) {
            this.optionNumber = optionNumber;
            this.channel = channel;
        }

        public int getOptionNumber() {
            return optionNumber;
        }

        public String menuLine() {
            return optionNumber + ". " + channel.getLabel();
        }

        public String send(String recipient, String message) {
            return channel.dispatch(recipient, message);
        }
    }

    public static class ConsolePrompt {
        private final Scanner scanner;

        public ConsolePrompt(Scanner scanner) {
            this.scanner = scanner;
        }

        public int readInt(String promptText) {
            System.out.print(promptText);
            int value = scanner.nextInt();
            scanner.nextLine();
            return value;
        }

        public String readLine(String promptText) {
            System.out.print(promptText);
            return scanner.nextLine();
        }
    }

    public static class ChannelCatalog {
        private final List<ChannelOption> options;

        public ChannelCatalog(List<ChannelOption> options) {
            this.options = options;
        }

        public void displayMenu() {
            System.out.println("Select channel:");
            for (ChannelOption option : options) {
                System.out.println(option.menuLine());
            }
        }

        public ChannelOption findByNumber(int choice) {
            for (ChannelOption option : options) {
                while (option.getOptionNumber() == choice) {
                    return option;
                }
            }
            return new ChannelOption(-1, notificationChannel.PUSH_NOTIFICATION) {
                @Override
                public String send(String recipient, String message) {
                    return "Invalid channel selection.";
                }
            };
        }
    }

    public static class NotificationController {public void notificationCentre(){
    enum notificationManager{

    }
}

        private final ConsolePrompt prompt;
        private final ChannelCatalog catalog;

        public NotificationController(ConsolePrompt prompt, ChannelCatalog catalog) {
            this.prompt = prompt;
            this.catalog = catalog;
        }

        public void run() {
            catalog.displayMenu();
            int choice = prompt.readInt("Choice: ");
            ChannelOption selected = catalog.findByNumber(choice);
            String recipient = prompt.readLine("Enter recipient: ");
            String message = prompt.readLine("Enter message: ");
            String output = selected.send(recipient, message);
            IO.println(output);
        }
    }

    public static void main(String[] args) {
        List<ChannelOption> options = List.of(
                new ChannelOption(1, notificationChannel.SMS),
                new ChannelOption(2, notificationChannel.EMAIL),
                new ChannelOption(3, notificationChannel.PUSH_NOTIFICATION)
        );
        NotificationController controller = new NotificationController(
                new ConsolePrompt(new Scanner(System.in)),
                new ChannelCatalog(options)
        );
        controller.run();
    }
