# NovaMarket
# NovaMarket - Proyecto Final Back-End en Java

## ¿Qué es esto?

Este es mi proyecto final del curso de Back-End en Java. Consiste en una API REST hecha con Spring Boot y MySQL, conectada a un frontend en HTML. La temática que elegí es un e-commerce de repuestos aeronáuticos llamado **NovaMarket**.

Nunca había hecho una API antes así que fue bastante desafiante, pero aprendí un montón en el proceso.

---

## ¿Qué tecnologías usé?

- **Java 17** - el lenguaje base
- **Spring Boot 3** - el framework que facilita hacer APIs en Java
- **MySQL** - la base de datos donde se guardan los productos y pedidos
- **Maven** - para manejar las dependencias del proyecto
- **HTML + CSS + JavaScript** - para el frontend (una sola página)
- **Thunder Client** - para probar los endpoints mientras desarrollaba

---

## ¿Qué puede hacer la aplicación?

### Productos
- Ver todos los repuestos disponibles
- Buscar un repuesto por nombre
- Ver el detalle de un repuesto por su ID
- Agregar un nuevo repuesto al catálogo
- Actualizar la información de un repuesto (precio, stock, etc.)
- Eliminar un repuesto

### Categorías
- Ver todas las categorías (Motores, Hidráulicos, Aviónica, etc.)
- Crear nuevas categorías
- Eliminar categorías

### Pedidos
- Crear un pedido con uno o más productos
- El sistema valida que haya stock suficiente antes de confirmar
- Calcula el costo total automáticamente (precio x cantidad de cada producto)
- Descuenta el stock cuando se confirma el pedido
- Ver el historial de pedidos de un usuario
- Cambiar el estado del pedido (pendiente, confirmado, enviado, entregado, cancelado)

---

## Estructura del proyecto

```
novamarket-api/
└── src/main/java/com/novamarket/novamarket_api/
    ├── model/          → las clases que representan las tablas de la base de datos
    ├── repository/     → interfaces para acceder a la base de datos
    ├── service/        → la lógica de negocio (validaciones, cálculos)
    ├── controller/     → los endpoints de la API
    ├── dto/            → los objetos que definen qué datos recibe la API
    └── exception/      → manejo de errores personalizados
```

Seguí esta estructura porque la aprendí en el curso y me ayuda a separar las responsabilidades de cada parte del código.

---

## Cómo correr el proyecto

### Requisitos previos
- Java 17 instalado
- MySQL corriendo en tu máquina
- VS Code con las extensiones de Java y Spring Boot

### Pasos

1. Clonar o descargar el proyecto y abrirlo en VS Code

2. Crear la base de datos en MySQL:
```sql
CREATE DATABASE novamarket_db;
```

3. Configurar usuario y contraseña en `src/main/resources/application.properties`:
```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

4. Correr la aplicación desde la terminal:
```bash
./mvnw spring-boot:run
```

5. Si todo anduvo bien, vas a ver en la consola:
```
Started NovamarketApiApplication in X seconds
```

6. Para el frontend, abrí el archivo `novamarket-front/index.html` directamente en el navegador (la API tiene que estar corriendo al mismo tiempo).

---

## Endpoints disponibles

| Método | URL | Descripción |
|--------|-----|-------------|
| GET | /api/productos | Lista todos los productos |
| GET | /api/productos/{id} | Detalle de un producto |
| GET | /api/productos/buscar?nombre=x | Busca por nombre |
| POST | /api/productos | Crea un producto |
| PUT | /api/productos/{id} | Actualiza un producto |
| DELETE | /api/productos/{id} | Elimina un producto |
| GET | /api/categorias | Lista todas las categorías |
| POST | /api/categorias | Crea una categoría |
| DELETE | /api/categorias/{id} | Elimina una categoría |
| POST | /api/pedidos | Crea un pedido |
| GET | /api/pedidos/{id} | Detalle de un pedido |
| GET | /api/usuarios/{id}/pedidos | Historial de pedidos de un usuario |
| PUT | /api/pedidos/{id}/estado | Cambia el estado de un pedido |

---

## Ejemplo de uso

### Crear un producto
```json
POST /api/productos
{
  "nombre": "Turbina CFM56-7B",
  "descripcion": "Motor turbofan para Boeing 737",
  "precio": 1500000,
  "stock": 8
}
```

### Crear un pedido
```json
POST /api/pedidos
{
  "usuarioId": 1,
  "itemsPedido": [
    { "productoId": 2, "cantidad": 1 }
  ]
}
```

---

## Lo que más me costó

- Entender cómo funciona JPA y las relaciones entre entidades (sobre todo el `@OneToMany` y `@ManyToOne`)
- El error de `Public Key Retrieval is not allowed` al conectar con MySQL (se resuelve agregando `allowPublicKeyRetrieval=true` en la URL)
- Que el paquete del código coincida exactamente con la carpeta donde está el archivo

---

## Lo que aprendí

- Cómo estructurar una API REST con capas separadas (controller, service, repository)
- Cómo usar Spring Boot para no tener que configurar todo a mano
- Cómo JPA crea las tablas en la base de datos automáticamente a partir de las clases Java
- La importancia de validar los datos antes de guardarlos
- Cómo manejar errores de forma prolija con excepciones personalizadas
- Cómo conectar un frontend HTML con una API usando fetch()

---

## Autor

Germán Di Paola - Curso Back-End en Java
