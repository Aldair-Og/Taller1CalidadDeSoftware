
class Handler:
    def __init__(self, next_handler=None):
        self.next_handler = next_handler

    def set_next(self, next_handler):
        self.next_handler = next_handler
        return next_handler

    def handle(self, order):
        if self.next_handler:
            return self.next_handler.handle(order)
        return "Pedido procesado correctamente"


class StockHandler(Handler):
    def handle(self, order):
        if not order.get("stock", False):
            return "Producto sin stock"
        print("Stock verificado")
        return super().handle(order)


class PaymentHandler(Handler):
    def handle(self, order):
        if not order.get("payment", False):
            return "Pago rechazado"
        print("Pago aprobado")
        return super().handle(order)


class ShippingHandler(Handler):
    def handle(self, order):
        if not order.get("address"):
            return "Dirección de envío inválida"
        print("Dirección verificada")
        return super().handle(order)


stock_handler = StockHandler()
payment_handler = PaymentHandler()
shipping_handler = ShippingHandler()

stock_handler.set_next(payment_handler).set_next(shipping_handler)


print("------Pedido válido------")

order = {
    "stock": True,
    "payment": True,
    "address": "Quito"
}

print(stock_handler.handle(order))


print("------Pedido inválido------")

order = {
    "stock": True,
    "payment": False,
    "address": "Quito"
}

print(stock_handler.handle(order))