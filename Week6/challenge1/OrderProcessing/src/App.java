import com.orderprocessing.model.Order;
import com.orderprocessing.model.OrderResult;
import com.orderprocessing.service.OrderProcessor;
import com.orderprocessing.service.OrderReader;
import com.orderprocessing.service.OrderReport;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class App {
    public static void main(String[] args) {
        Path input = Paths.get(args.length > 0 ? args[0] : "orders.csv");
        Path output = Paths.get(args.length > 1 ? args[1] : "report.txt");
        try {
            if (Files.exists(output) && Files.isSameFile(input, output)) {
                throw new IOException("El archivo de reporte debe ser distinto al de pedidos");
            }
            List<String> errors = new ArrayList<>();
            List<Order> orders = new OrderReader().read(input, errors);
            List<OrderResult> results = new OrderProcessor().process(orders);
            new OrderReport().write(output, results, errors);
            System.out.println("Pedidos procesados: " + results.size());
            System.out.println("Pedidos rechazados: " + errors.size());
            System.out.println("Reporte: " + output);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.err.println("Se interrumpió el procesamiento");
            System.exit(1);
        } catch (IOException | ExecutionException exception) {
            System.err.println("Error: " + exception.getMessage());
            System.exit(1);
        }
    }
}
