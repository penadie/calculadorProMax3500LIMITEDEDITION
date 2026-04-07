# CALCULADOR PRO MAX 3500 EDITION LIMITED

## Descripción breve del desafío

### 🛒 **Enunciado**

Simular un mini e-commerce por consola.
El sistema debe incluir **5 acciones principales**:

#### 1) **Ver productos disponibles**
- Los productos deben almacenarse en un **arreglo de Strings**.
- Recorrerlos usando **for-each**.
- Mostrar su número y precio.

---

#### 2) **Agregar productos al carrito**

- Usar un `while` para permitir agregar varios productos hasta que el usuario ingrese “0”.
- Cada producto debe sumar un valor al subtotal.
- El subtotal debe acumularse en una variable.

---

#### 3) **Ver subtotal actual**

- Mostrar el monto acumulado del carrito.

---

#### 4) **Realizar checkout**

- Simular un proceso de compra en **4 pasos fijos**, usando un `for`:
    1. Validación de stock
    2. Confirmación de datos
    3. Procesamiento de pago
    4. Generación de envío

Cada paso debe imprimirse con un mensaje.

---

#### 5) **Salir del sistema**

- Usar un **do-while** para que el menú vuelva a mostrarse hasta que el usuario elija “Salir”.


### 🧩 **Requerimientos Técnicos Obligatorios**

#### 🔸 Uso de loops

Debes incluir **OBLIGATORIAMENTE**:

| Loop | Debe usarse en… |
| --- | --- |
| do-while | Menú principal |
| foreach | Listar productos |
| while | Agregar productos al carrito |
| for | Proceso de checkout |

---

#### 🔸 Uso de Scanner

Se debe utilizar para:

- Leer opciones del menú
- Leer productos seleccionados

---

#### 🔸 Variables y Operadores

Usar:

✔ Variables numéricas

✔ Acumuladores

✔ Operadores aritméticos

✔ Operadores lógicos

✔ Mínimo un `if/else`

---

### 🔸 Sin funciones ni POO

Todo el código debe estar dentro de **main**, porque aún no se enseña modularización.





## Tecnologías usadas

- Java 21
- Scanner
- Loops (for, foreach, while, do-while)

## Cómo ejecutar el proyecto

```
javac LoopCommerce.java
java LoopCommerce

```

## Funcionalidades del programa

El programa funciona según especificaciones, se debe abrir el programa, compilar usando javac LoopCommerce.java, luego inicializar usando java LoopCommerce.

## ✔ 7. Aprendizajes del equipo

Dejo registro de que efectivamente se trabajo, pero de manera no tan grupal... Esta version es meramente personal, con mi chipita coqueta...
---

# 🧼 **.gitignore Obligatorio**

```
*.class
*.log
bin/
out/
.DS_Store
.idea/
```
