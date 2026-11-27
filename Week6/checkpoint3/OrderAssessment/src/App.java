import com.orderassessment.model.ProcessedOrder;
import com.orderassessment.service.DiscountCalculator;
import com.orderassessment.service.OrderLoader;
import com.orderassessment.service.ReportWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {
        Path input = Paths.get(args.length > 0 ? args[0] : "orders.csv");
        Path output = Paths.get(args.length > 1 ? args[1] : "report.txt");
        try {
            if (Files.exists(output) && Files.isSameFile(input, output)) {
                throw new IOException("El archivo de reporte debe ser distinto al de pedidos");
            }
            List<String> rejected = new ArrayList<>();
            DiscountCalculator calculator = new DiscountCalculator();
            List<ProcessedOrder> orders = new OrderLoader().load(input, rejected).stream()
                    .map(calculator::apply)
                    .collect(Collectors.toList());

            new ReportWriter().write(output, orders, rejected);
            System.out.println("Pedidos aceptados: " + orders.size());
            System.out.println("Pedidos rechazados: " + rejected.size());
            System.out.println("Reporte: " + output);
        } catch (IOException exception) {
            System.err.println("Error: " + exception.getMessage());
            System.exit(1);
        }
    }
}
