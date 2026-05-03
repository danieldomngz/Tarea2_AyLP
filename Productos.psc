Proceso Productos
	
    Definir producto, prodMayor Como Cadena
    Definir precio, subtotal, total, pMayor, precioP Como Real
    Definir cantidad Como Entero
	
    subtotal <- 0
    total <- 0
    pMayor <- 0
    prodMayor <- ""
	
	Leer producto, precio, cantidad
	
	precioP <- precio * cantidad
	subtotal <- subtotal + precioP
	
	Si precioP > pMayor Entonces
		pMayor <- precioP
		prodMayor <- producto
	FinSi
	
	Escribir "Producto: ", producto
	Escribir "Precio: ", precio
	Escribir "Cantidad: ", cantidad
	Escribir "-----------------------"

total <- subtotal + subtotal * 0.15

Escribir "Subtotal: ", subtotal
Escribir "Total: ", total
Escribir "Producto mayor: ", prodMayor, " ", pMayor


FinProceso