// Builder Design Pattern example
class Computer {
    private final String processor;
    private final int memoryGB;
    private final int storageGB;
    private final boolean hasGraphicsCard;

    private Computer(Builder builder) {
        this.processor = builder.processor;
        this.memoryGB = builder.memoryGB;
        this.storageGB = builder.storageGB;
        this.hasGraphicsCard = builder.hasGraphicsCard;
    }

    public void showDetails() {
        System.out.println("Processor: " + processor);
        System.out.println("Memory: " + memoryGB + " GB");
        System.out.println("Storage: " + storageGB + " GB");
        System.out.println("Graphics card: " + (hasGraphicsCard ? "Yes" : "No"));
    }

    // The Builder is responsible for configuring and creating a Computer.
    public static class Builder {
        private final String processor;
        private int memoryGB = 8;
        private int storageGB = 256;
        private boolean hasGraphicsCard;

        public Builder(String processor) {
            if (processor == null || processor.trim().isEmpty()) {
                throw new IllegalArgumentException("Processor cannot be empty.");
            }
            this.processor = processor;
        }

        public Builder memoryGB(int memoryGB) {
            if (memoryGB <= 0) {
                throw new IllegalArgumentException("Memory must be greater than 0.");
            }
            this.memoryGB = memoryGB;
            return this;
        }

        public Builder storageGB(int storageGB) {
            if (storageGB <= 0) {
                throw new IllegalArgumentException("Storage must be greater than 0.");
            }
            this.storageGB = storageGB;
            return this;
        }

        public Builder hasGraphicsCard(boolean hasGraphicsCard) {
            this.hasGraphicsCard = hasGraphicsCard;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Required information goes in the Builder constructor.
        // Optional settings are added using chained methods.
        Computer gamingComputer = new Computer.Builder("Intel Core i7")
                .memoryGB(32)
                .storageGB(1000)
                .hasGraphicsCard(true)
                .build();

        gamingComputer.showDetails();

        System.out.println();

        // Omitted optional settings use their defaults: 8 GB RAM, 256 GB storage,
        // and no graphics card.
        Computer basicComputer = new Computer.Builder("AMD Ryzen 5").build();
        basicComputer.showDetails();
    }
}
