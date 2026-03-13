import java.util.Map;

abstract class Handler {

    protected Handler nextHandler;

    public Handler setNext(Handler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public String handle(Map<String, Object> order) {
        if (nextHandler != null) {
            return nextHandler.handle(order);
        }
        return "Pedido procesado correctamente";
    }
}

class StockHandler extends Handler {

    @Override
    public String handle(Map<String, Object> order) {

        if (!(Boolean) order.get("stock")) {
            return "Producto sin stock";
        }

        System.out.println("Stock verificado");
        return super.handle(order);
    }
}

class PaymentHandler extends Handler {

    @Override
    public String handle(Map<String, Object> order) {

        if (!(Boolean) order.get("payment")) {
            return "Pago rechazado";
        }

        System.out.println("Pago aprobado");
        return super.handle(order);
    }
}

class ShippingHandler extends Handler {

    @Override
    public String handle(Map<String, Object> order) {

        if (order.get("address") == null) {
            return "Dirección de envío inválida";
        }

        System.out.println("Dirección verificada");
        return super.handle(order);
    }
}

public class ChainOrder {

    public static void main(String[] args) {

        Handler stockHandler = new StockHandler();
        Handler paymentHandler = new PaymentHandler();
        Handler shippingHandler = new ShippingHandler();

        stockHandler.setNext(paymentHandler).setNext(shippingHandler);

        System.out.println("------Pedido válido------");

        Map<String, Object> order = Map.of(
                "stock", true,
                "payment", true,
                "address", "Quito"
        );

        System.out.println(stockHandler.handle(order));


        System.out.println("------Pedido inválido------");

        Map<String, Object> order2 = Map.of(
                "stock", true,
                "payment", false,
                "address", "Quito"
        );

        System.out.println(stockHandler.handle(order2));
    }
}