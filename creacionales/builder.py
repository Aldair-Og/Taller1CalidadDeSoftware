class Part:
    def __init__(self, name, price):
        self.name = name
        self.price = price

    def get_price(self):
        return self.price

    def __repr__(self):
        return f"{self.name}: ${self.price:.2f}"


class Computer:
    def __init__(self):
        self.parts = []

    def add_part(self, part):
        self.parts.append(part)

    def get_price(self):
        return sum(part.get_price() for part in self.parts)

    def __str__(self):
        text = "Computadora con:\n"
        text += "\n".join(str(part) for part in self.parts)
        text += f"\nTotal: ${self.get_price():.2f}"
        return text


class ComputerBuilder:

    def __init__(self):
        self.computer = Computer()

    def add_cpu(self):
        self.computer.add_part(Part("CPU Ryzen 5", 220.00))
        return self

    def add_ram(self):
        self.computer.add_part(Part("RAM 16GB", 80.00))
        return self

    def add_storage(self):
        self.computer.add_part(Part("SSD 1TB", 120.00))
        return self

    def add_gpu(self):
        self.computer.add_part(Part("GPU RTX 4060", 400.00))
        return self

    def build(self):
        return self.computer


builder = ComputerBuilder()
pc = builder.add_cpu().add_ram().add_storage().add_gpu().build()

print(pc)