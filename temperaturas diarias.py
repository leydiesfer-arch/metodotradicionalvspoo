class Temperatura:
    def __init__(self, ciudad, temperaturas):
        self.ciudad = ciudad
        self.temperaturas = temperaturas

    def promedio(self):
        return [sum(semana) / len(semana) for semana in self.temperaturas]

    def mostrar(self):
        print(f"Ciudad: {self.ciudad}")
        for i, semana in enumerate(self.temperaturas):
            print(f"Semana {i+1}: {semana}")
        for i, prom in enumerate(self.promedio()):
            print(f"Promedio Semana {i+1}: {prom:.2f}")


class Clima:
    def __init__(self, ciudades, temperaturas):
        self.temperaturas = [Temperatura(ciudad, temp) for ciudad, temp in zip(ciudades, temperaturas)]

    def mostrar(self):
        for temp in self.temperaturas:
            temp.mostrar()
            print()


ciudades = ["Jujan", "La Libertad"]
temperaturas = [
    [[31, 32, 33, 30, 29, 28, 25], [28, 33, 31, 30, 25, 31, 30]],
    [[24, 24, 23, 21, 25, 26, 30], [24, 29, 26, 22, 24, 16, 22]]
]

clima = Clima(ciudades, temperaturas)
clima.mostrar()