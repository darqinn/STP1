public class RecordEnumDemo {

    record Temperature(double value, Unit unit) {
        enum Unit { CELSIUS, FAHRENHEIT, KELVIN }

        Temperature {
            double kelvin = switch (unit) {
                case CELSIUS -> value + 273.15;
                case FAHRENHEIT -> (value - 32) * 5.0 / 9.0 + 273.15;
                case KELVIN -> value;
            };
            if (kelvin < 0) throw new IllegalArgumentException("Температура ниже абсолютного нуля!");
        }

        Temperature convertTo(Unit targetUnit) {
            // сначала в кельвины
            double kelvin = switch (unit) {
                case CELSIUS -> value + 273.15;
                case FAHRENHEIT -> (value - 32) * 5.0 / 9.0 + 273.15;
                case KELVIN -> value;
            };
            // потом из кельвинов в целевую
            double result = switch (targetUnit) {
                case CELSIUS -> kelvin - 273.15;
                case FAHRENHEIT -> kelvin * 9.0 / 5.0 - 459.67;
                case KELVIN -> kelvin;
            };
            return new Temperature(result, targetUnit);
        }

        @Override
        public String toString() {
            String suffix = switch (unit) {
                case CELSIUS -> " °C";
                case FAHRENHEIT -> " °F";
                case KELVIN -> " K";
            };
            return String.format("%.2f%s", value, suffix);
        }
    }

    enum MathOperation {
        ADD {
            @Override
            public double apply(double a, double b) { return a + b; }
        },
        SUBTRACT {
            @Override
            public double apply(double a, double b) { return a - b; }
        },
        MULTIPLY {
            @Override
            public double apply(double a, double b) { return a * b; }
        },
        DIVIDE {
            @Override
            public double apply(double a, double b) {
                if (b == 0) throw new ArithmeticException("Деление на ноль!");
                return a / b;
            }
        };

        public abstract double apply(double a, double b);
    }

    public static void main(String[] args) {
        Temperature body = new Temperature(36.6, Temperature.Unit.CELSIUS);
        System.out.println(body);
        System.out.println(body.convertTo(Temperature.Unit.FAHRENHEIT));
        System.out.println(body.convertTo(Temperature.Unit.KELVIN));

        System.out.println();

        double a = 10, b = 3;
        for (MathOperation op : MathOperation.values()) {
            System.out.printf("%s(%g, %g) = %g%n", op.name(), a, b, op.apply(a, b));
        }
    }
}
