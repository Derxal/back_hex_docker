# Ejemplos de API - Gestión de Contenedores

## 1. Crear Nginx con JSON (con puerto)

### Request
```http
POST http://localhost:8080/api/containers/nginx
Content-Type: application/json

{
    "name": "spring",
    "port": 8089
}
```

### Response
```json
{
    "id": "a1b2c3d4e5f6",
    "name": "spring",
    "image": "nginx:alpine",
    "ports": [
        "80:80",
        "8089:80"
    ],
    "volumes": [
        "/usr/share/nginx/html",
        "/etc/nginx/nginx.conf"
    ],
    "environmentVariables": {
        "NGINX_HOST": "localhost",
        "NGINX_PORT": "80"
    },
    "status": "CREATED",
    "capacityMB": 256,
    "createdAt": "2025-11-27T10:00:00",
    "updatedAt": "2025-11-27T10:00:00"
}
```

## 2. Crear Nginx solo con nombre (puerto por defecto)

### Request
```http
POST http://localhost:8080/api/containers/nginx
Content-Type: application/json

{
    "name": "mi-web"
}
```

### Response
```json
{
    "id": "b2c3d4e5f7g8",
    "name": "mi-web",
    "image": "nginx:alpine",
    "ports": [
        "80:80"
    ],
    "volumes": [
        "/usr/share/nginx/html",
        "/etc/nginx/nginx.conf"
    ],
    "environmentVariables": {
        "NGINX_HOST": "localhost",
        "NGINX_PORT": "80"
    },
    "status": "CREATED",
    "capacityMB": 256,
    "createdAt": "2025-11-27T10:00:00",
    "updatedAt": "2025-11-27T10:00:00"
}
```

## 3. Crear Nginx vía URL con puerto

### Request
```http
POST http://localhost:8080/api/containers/nginx/mi-nginx?port=3000
```

### Response
```json
{
    "id": "c3d4e5f7g8h9",
    "name": "mi-nginx",
    "image": "nginx:alpine",
    "ports": [
        "80:80",
        "3000:80"
    ],
    "volumes": [
        "/usr/share/nginx/html",
        "/etc/nginx/nginx.conf"
    ],
    "environmentVariables": {
        "NGINX_HOST": "localhost",
        "NGINX_PORT": "80"
    },
    "status": "CREATED",
    "capacityMB": 256,
    "createdAt": "2025-11-27T10:00:00",
    "updatedAt": "2025-11-27T10:00:00"
}
```

## 4. Crear Nginx vía URL sin puerto

### Request
```http
POST http://localhost:8080/api/containers/nginx/nginxqwerty
```

### Response
```json
{
    "id": "320c7338cf1f",
    "name": "nginxqwerty",
    "image": "nginx:alpine",
    "ports": [
        "80:80"
    ],
    "volumes": [
        "/usr/share/nginx/html",
        "/etc/nginx/nginx.conf"
    ],
    "environmentVariables": {
        "NGINX_HOST": "localhost",
        "NGINX_PORT": "80"
    },
    "status": "CREATED",
    "capacityMB": 256,
    "createdAt": "2025-11-27T09:56:55.3504142",
    "updatedAt": "2025-11-27T09:56:55.3514144"
}
```

## 5. Crear N8n con JSON (con puerto)

### Request
```http
POST http://localhost:8080/api/containers/n8n
Content-Type: application/json

{
    "name": "automation",
    "port": 9000
}
```

### Response
```json
{
    "id": "d4e5f7g8h9i0",
    "name": "automation",
    "image": "n8nio/n8n:latest",
    "ports": [
        "5678:5678",
        "9000:5678"
    ],
    "volumes": [
        "/home/node/.n8n",
        "/files"
    ],
    "environmentVariables": {
        "N8N_BASIC_AUTH_ACTIVE": "true",
        "N8N_BASIC_AUTH_USER": "admin",
        "N8N_BASIC_AUTH_PASSWORD": "admin123",
        "N8N_PORT": "5678",
        "WEBHOOK_URL": "http://localhost:5678/",
        "GENERIC_TIMEZONE": "America/New_York"
    },
    "status": "CREATED",
    "capacityMB": 512,
    "createdAt": "2025-11-27T10:00:00",
    "updatedAt": "2025-11-27T10:00:00"
}
```

## 6. Crear N8n con configuración avanzada

### Request
```http
POST http://localhost:8080/api/containers/n8n
Content-Type: application/json

{
    "name": "workflow-custom",
    "customConfig": {
        "additionalPorts": ["8080:5678", "9090:5678"],
        "additionalVolumes": ["/custom/data"],
        "additionalEnvironmentVariables": {
            "N8N_BASIC_AUTH_PASSWORD": "super-secret",
            "GENERIC_TIMEZONE": "America/Bogota"
        },
        "capacityMB": 1024
    }
}
```

### Response
```json
{
    "id": "e5f7g8h9i0j1",
    "name": "workflow-custom",
    "image": "n8nio/n8n:latest",
    "ports": [
        "5678:5678",
        "8080:5678",
        "9090:5678"
    ],
    "volumes": [
        "/home/node/.n8n",
        "/files",
        "/custom/data"
    ],
    "environmentVariables": {
        "N8N_BASIC_AUTH_ACTIVE": "true",
        "N8N_BASIC_AUTH_USER": "admin",
        "N8N_BASIC_AUTH_PASSWORD": "super-secret",
        "N8N_PORT": "5678",
        "WEBHOOK_URL": "http://localhost:5678/",
        "GENERIC_TIMEZONE": "America/Bogota"
    },
    "status": "CREATED",
    "capacityMB": 1024,
    "createdAt": "2025-11-27T10:00:00",
    "updatedAt": "2025-11-27T10:00:00"
}
```

## 7. Listar todos los contenedores

### Request
```http
GET http://localhost:8080/api/containers
```

### Response
```json
[
    {
        "id": "320c7338cf1f",
        "name": "nginxqwerty",
        "image": "nginx:alpine",
        "ports": ["80:80"],
        "volumes": ["/usr/share/nginx/html", "/etc/nginx/nginx.conf"],
        "environmentVariables": {
            "NGINX_HOST": "localhost",
            "NGINX_PORT": "80"
        },
        "status": "CREATED",
        "capacityMB": 256,
        "createdAt": "2025-11-27T09:56:55.3504142",
        "updatedAt": "2025-11-27T09:56:55.3514144"
    },
    {
        "id": "a1b2c3d4e5f6",
        "name": "spring",
        "image": "nginx:alpine",
        "ports": ["80:80", "8089:80"],
        "volumes": ["/usr/share/nginx/html", "/etc/nginx/nginx.conf"],
        "environmentVariables": {
            "NGINX_HOST": "localhost",
            "NGINX_PORT": "80"
        },
        "status": "CREATED",
        "capacityMB": 256,
        "createdAt": "2025-11-27T10:00:00",
        "updatedAt": "2025-11-27T10:00:00"
    }
]
```

## 8. Obtener contenedor por ID

### Request
```http
GET http://localhost:8080/api/containers/320c7338cf1f
```

### Response
```json
{
    "id": "320c7338cf1f",
    "name": "nginxqwerty",
    "image": "nginx:alpine",
    "ports": ["80:80"],
    "volumes": ["/usr/share/nginx/html", "/etc/nginx/nginx.conf"],
    "environmentVariables": {
        "NGINX_HOST": "localhost",
        "NGINX_PORT": "80"
    },
    "status": "CREATED",
    "capacityMB": 256,
    "createdAt": "2025-11-27T09:56:55.3504142",
    "updatedAt": "2025-11-27T09:56:55.3514144"
}
```

## 9. Eliminar contenedor

### Request
```http
DELETE http://localhost:8080/api/containers/320c7338cf1f
```

### Response
```
Status: 204 No Content
```

## 10. Ver tipos de contenedores disponibles

### Request
```http
GET http://localhost:8080/api/containers/types
```

### Response
```json
["n8n", "nginx"]
```

## Ejemplos con cURL

### Crear Nginx con puerto en JSON
```bash
curl -X POST http://localhost:8080/api/containers/nginx \
  -H "Content-Type: application/json" \
  -d '{"name":"spring","port":8089}'
```

### Crear Nginx sin puerto (por defecto)
```bash
curl -X POST http://localhost:8080/api/containers/nginx \
  -H "Content-Type: application/json" \
  -d '{"name":"mi-web"}'
```

### Crear Nginx vía URL
```bash
curl -X POST "http://localhost:8080/api/containers/nginx/nginxqwerty?port=3000"
```

### Crear N8n con puerto
```bash
curl -X POST http://localhost:8080/api/containers/n8n \
  -H "Content-Type: application/json" \
  -d '{"name":"automation","port":9000}'
```

### Listar contenedores
```bash
curl http://localhost:8080/api/containers
```

### Obtener contenedor por ID
```bash
curl http://localhost:8080/api/containers/320c7338cf1f
```

### Eliminar contenedor
```bash
curl -X DELETE http://localhost:8080/api/containers/320c7338cf1f
```

## Resumen de Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/containers/nginx` | Crear Nginx con JSON (name + port opcional) |
| `POST` | `/api/containers/nginx/{name}?port={port}` | Crear Nginx vía URL |
| `POST` | `/api/containers/n8n` | Crear N8n con JSON (name + port opcional) |
| `POST` | `/api/containers/n8n/{name}?port={port}` | Crear N8n vía URL |
| `GET` | `/api/containers` | Listar todos los contenedores |
| `GET` | `/api/containers/{id}` | Obtener contenedor por ID |
| `DELETE` | `/api/containers/{id}` | Eliminar contenedor |
| `GET` | `/api/containers/types` | Ver tipos disponibles |

## Notas

1. **Puerto opcional**: Si no especificas puerto, se usa el puerto por defecto (80 para Nginx, 5678 para N8n)
2. **Puerto personalizado**: El puerto se mapea al puerto interno del contenedor
3. **Configuración avanzada**: Usa `customConfig` para configuraciones complejas
4. **Nombres únicos**: No puedes crear dos contenedores con el mismo nombre
