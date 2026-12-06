# Tutor ESUCAR API (Spring Boot)

API REST para la app movil **Tutor Virtual ESUCAR** (DSY1105 · Duoc UC).
Expone los hitos de la guia metodologica, el banco de preguntas frecuentes y los
entregables enviados por los estudiantes al profesor guia.

## Stack

- Java 17 · Spring Boot 3.4 · Gradle 8 (wrapper incluido)
- Spring Web (REST) · Spring Data JPA · Bean Validation
- Base de datos H2 en memoria con datos semilla (`data.sql`)

## Ejecutar

```bash
# Windows (git-bash o PowerShell con JDK 17)
./gradlew bootRun
```

Queda disponible en `http://localhost:8080`.

## Colección de Postman

En esta carpeta está **`Tutor-ESUCAR-API.postman_collection.json`**: se importa en Postman
(Import → File) y trae 10 requests con pruebas automáticas de todos los endpoints
(200, 201, 400, 404, lista vacía y conteos de datos semilla).

Variable incluida: `baseUrl = http://localhost:8080` (cambiar si el servidor usa otro puerto).

## Endpoints

| Metodo | Ruta | Descripcion |
|---|---|---|
| GET | `/api/health` | Estado del servicio |
| GET | `/api/hitos` | Los 6 hitos de la guia metodologica |
| GET | `/api/hitos/{id}` | Detalle de un hito (404 si no existe) |
| GET | `/api/faq?categoria=Metodologia` | FAQ completa o filtrada (Metodologia, Citacion, Formato) |
| GET | `/api/entregables` | Entregables registrados (mas recientes primero) |
| POST | `/api/entregables` | Registrar un entregable enviado por la app |

### Ejemplo POST /api/entregables

```json
{
  "titulo": "Avance 3 - Metodologia",
  "etapa": "3. Metodologia",
  "descripcion": "Debe incluir: Contenido del capitulo, Referencias APA 7",
  "fechaLimite": 1796000000000,
  "estado": "ENVIADO"
}
```

Respuesta: `201 Created` con el entregable y su `id`.

## Conexion desde la app movil

- **Emulador Android:** `http://10.0.2.2:8080/`
- **Telefono fisico en la misma red:** `http://IP-DEL-PC:8080/`
- La app usa Retrofit + Gson y mantiene Room como cache local (funciona sin red).

## Pruebas

```bash
./gradlew test
```

## Autor

Rodrigo Godoy · Axel Brogi - DSY1105 Desarrollo de Aplicaciones Moviles_002V
Docente: Juan Guillermo Azocar Malverde
