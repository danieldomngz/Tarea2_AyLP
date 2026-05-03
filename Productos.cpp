#include <iostream>
#include <fstream>
using namespace std;

int main() {
    ifstream archivo("productos.txt");

    if (!archivo) {
        cout << "Error: el archivo no existe." << endl;
        return 1;
    }

    float subtotal = 0, total = 0, pMayor = 0, precioP = 0;
    string producto, prodMayor = "";

    float precio;
    int cantidad;

    while (archivo >> producto >> precio >> cantidad) {

        precioP = precio * cantidad;
        subtotal += precioP;

        if (precioP > pMayor) {
            pMayor = precioP;
            prodMayor = producto;
        }

        cout << "Producto: " << producto << endl;
        cout << "Precio: " << precio << endl;
        cout << "Cantidad: " << cantidad << endl;
        cout << "--------------------------" << endl;
    }

    total = subtotal + subtotal * 0.15f;

    archivo.close();

    cout << "Subtotal: " << subtotal << endl;
    cout << "Total: " << total << endl;
    cout << "Producto mayor: " << prodMayor << " " << pMayor << endl;

    return 0;
}