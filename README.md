# java-product-microservice-backend

![Java Version](https://img.shields.io/badge/Java-17-blue)
![Spring Boot Version](https://img.shields.io/badge/Spring%20Boot-3.4.8-green)
![Maven Version](https://img.shields.io/badge/Maven-3.8.8-blue)

### Diagram-of-flows

![Architecture1](img/RLFBRXen5DtxAwvOpLG9YI9rWohAWsb86WAQOPcDcRbfB1dRjIyHz0_wFVs4_5YlJNWGiZ78vvnxZe_kz099Jwkb5gH88zmMSxXotZQhcW2o1yLuOy79Nyhmdrm8MPFrCDGA3O4CC1IE9wXQESaNhTbMExI6lDKQVIkIPXzOTuJB2lshgZ7XrJbSehD1iTScCSfFRKeCpfg04-dSkzL4D9BaGWQ4rlW6HeDuop-d-hvJnRf6HygQiJJDBcW.png)

![Architecture2](img/TPB1Rjim38RlUWeY9mTOKw_eoLYBBgutTrkQm0wmisfng01P4YowQp3igVO8Ux5HIh8cQtP90FuVoV-dTHD83ZJsHf0cW_2nMiEv7vmQEph_eTLFWEmMIHg3Ko5aHsw0qcYq1390AJntwqvxoON9QjjNEak3uuvX4g7LFzGTOT_YyAGxJ7hxMcxGkw1vroOHpSar3GRlRC25z7wtQd4CllUwUkxGatQsbbRj7LMrK9BaWmm8a_e2RkUnp7z.png)

### Architecture based on microservices and DDD

```bash
.
├── main
│   ├── java
│   │   └── com
│   │       └── mercadolibre
│   │           └── msproduct
│   │               ├── application
│   │               │   ├── mapper
│   │               │   │   └── ProductResponseMapper.java
│   │               │   └── service
│   │               │       ├── impl
│   │               │       │   └── ItemServiceImpl.java
│   │               │       └── ItemService.java
│   │               ├── domain
│   │               │   ├── dto
│   │               │   │   ├── AttributeDTO.java
│   │               │   │   ├── ItemDTO.java
│   │               │   │   ├── ItemDTOPage.java
│   │               │   │   ├── SellerDTO.java
│   │               │   │   └── ShippingDto.java
│   │               │   ├── entity
│   │               │   │   ├── Attribute.java
│   │               │   │   ├── Item.java
│   │               │   │   ├── Price.java
│   │               │   │   ├── ReviewSummary.java
│   │               │   │   ├── Seller.java
│   │               │   │   ├── Shipping.java
│   │               │   │   └── Stock.java
│   │               │   └── repository
│   │               │       ├── ItemRepository.java
│   │               │       └── SellerRepository.java
│   │               ├── infrastructure
│   │               │   ├── common
│   │               │   │   ├── CORSConfig.java
│   │               │   │   ├── exception
│   │               │   │   │   ├── ApiExceptionHandler.java
│   │               │   │   │   ├── ApiExceptionResponse.java
│   │               │   │   │   └── BussinesRuleException.java
│   │               │   │   └── SwaggerConfig.java
│   │               │   └── controller
│   │               │       └── ItemController.java
│   │               └── MsproductApplication.java
│   └── resources
│       ├── application.properties
│       ├── import.sql
│       ├── static
│       └── templates
└── test
    └── java
        └── com
            └── mercadolibre
                └── msproduct
                    ├── infrastructure
                    │   └── controller
                    │       └── ItemControllerTest.java
                    └── MsproductApplicationTests.java
```

## Route to imagen Docker pull

```bash
docker pull santbetv/microservicio-product:v1
```

## Route to swagger in localhost

```bash
http://localhost:8089/api/swagger-ui/index.html#/
```

## Route to h2 in localhost

```bash
http://localhost:8089/h2
```

The architecture of the generated project consists of :

1. `configuration` contains all the external library implementations to be configured inside spring-boot.
2. `controller` contains the communication interfaces with the client.
3. `entity` contains the persistence domains.
4. `exception` contains the custom-exception classes handled by in the code.
5. `extension` contains the classes that modify system functionality.
6. `helper` contains functionality necessary for general operation.
7. `dto` contains classes that separate in-memory objects from the database.
8. `repository` contains the classes or components that encapsulate the logic necessary to access the data sources.
9. `service` contains the interfaces and implementations that define the functionality provided by the service.

## Requirements

To run the application artifact you need:

- [JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [Gradle 3.8.8](https://maven.apache.org/download.cgi)

# Download

### GitHub access to  [microservice-product](https://github.com/santbetv/product-microservice)

### consumer yml file

### Contract

```yaml
{
  "openapi": "3.1.0",
  "info": {
    "title": "Mercadolibre Product API",
    "description": "Spring application",
    "license": {
      "name": "Apache 2.0",
      "url": "http://springdoc.org"
    },
    "version": "v0.0.1"
  },
  "externalDocs": {
    "description": "SpringCLientes Wiki Documentation",
    "url": "https://springshop.wiki.github.org/docs"
  },
  "servers": [
    {
      "url": "http://localhost:8089",
      "description": "Generated server url"
    }
  ],
  "tags": [
    {
      "name": "Product RestController API",
      "description": "This API service all functionality for management Product RestController"
    }
  ],
  "paths": {
    "/api/product": {
      "get": {
        "tags": [
          "Product RestController API"
        ],
        "summary": "Listar productos",
        "description": "Retorna una página de productos con soporte de paginación y ordenamiento.",
        "operationId": "list",
        "parameters": [
          {
            "name": "page",
            "in": "query",
            "description": "Número de página (0-based).",
            "required": false,
            "schema": {
              "type": "integer",
              "format": "int32",
              "default": 0
            },
            "example": 0
          },
          {
            "name": "size",
            "in": "query",
            "description": "Tamaño de página.",
            "required": false,
            "schema": {
              "type": "integer",
              "format": "int32",
              "default": 10
            },
            "example": 10
          },
          {
            "name": "sort",
            "in": "query",
            "description": "Propiedad por la que ordenar.",
            "required": false,
            "schema": {
              "type": "string",
              "default": "id"
            },
            "example": "id"
          },
          {
            "name": "dir",
            "in": "query",
            "description": "Dirección de orden.",
            "required": false,
            "schema": {
              "type": "string",
              "enum": [
                "ASC",
                "DESC"
              ]
            },
            "example": "ASC"
          }
        ],
        "responses": {
          "200": {
            "description": "Página de productos.",
            "content": {
              "application/json": {
                "schema": {
                  "$ref": "#/components/schemas/ItemDTOPage"
                }
              }
            }
          }
        }
      }
    },
    "/api/product/{id}": {
      "get": {
        "tags": [
          "Product RestController API"
        ],
        "summary": "Obtener detalle de un producto",
        "description": "Devuelve el producto correspondiente al ID indicado.",
        "operationId": "getItem",
        "parameters": [
          {
            "name": "id",
            "in": "path",
            "description": "ID del producto",
            "required": true,
            "schema": {
              "type": "integer",
              "format": "int64"
            },
            "example": 1
          }
        ],
        "responses": {
          "200": {
            "description": "Producto encontrado.",
            "content": {
              "application/json": {
                "schema": {
                  "$ref": "#/components/schemas/ItemDTO"
                }
              }
            }
          },
          "404": {
            "description": "Producto no encontrado.",
            "content": {
              "*/*": {
                "schema": {
                  "$ref": "#/components/schemas/ItemDTO"
                }
              }
            }
          }
        }
      }
    }
  },
  "components": {
    "schemas": {
      "AttributeDTO": {
        "type": "object",
        "properties": {
          "name": {
            "type": "string"
          },
          "value": {
            "type": "string"
          }
        }
      },
      "ItemDTO": {
        "type": "object",
        "properties": {
          "id": {
            "type": "integer",
            "format": "int64"
          },
          "title": {
            "type": "string"
          },
          "description": {
            "type": "string"
          },
          "currency": {
            "type": "string"
          },
          "amount": {
            "type": "number"
          },
          "decimals": {
            "type": "integer",
            "format": "int32"
          },
          "pictures": {
            "type": "array",
            "items": {
              "type": "string"
            }
          },
          "attributes": {
            "type": "array",
            "items": {
              "$ref": "#/components/schemas/AttributeDTO"
            }
          },
          "seller": {
            "$ref": "#/components/schemas/SellerDTO"
          },
          "shipping": {
            "$ref": "#/components/schemas/ShippingDto"
          },
          "available": {
            "type": "integer",
            "format": "int32"
          },
          "soldQuantity": {
            "type": "integer",
            "format": "int32"
          },
          "categories": {
            "type": "array",
            "items": {
              "type": "string"
            }
          },
          "averageRating": {
            "type": "number",
            "format": "double"
          },
          "totalReviews": {
            "type": "integer",
            "format": "int32"
          },
          "topComments": {
            "type": "array",
            "items": {
              "type": "string"
            }
          },
          "formattedPrice": {
            "type": "string"
          }
        }
      },
      "ItemDTOPage": {
        "type": "object",
        "properties": {
          "content": {
            "type": "array",
            "items": {
              "$ref": "#/components/schemas/ItemDTO"
            }
          },
          "pageable": {
            "$ref": "#/components/schemas/PageableObject"
          },
          "totalElements": {
            "type": "integer",
            "format": "int64"
          },
          "totalPages": {
            "type": "integer",
            "format": "int32"
          },
          "last": {
            "type": "boolean"
          },
          "first": {
            "type": "boolean"
          },
          "size": {
            "type": "integer",
            "format": "int32"
          },
          "number": {
            "type": "integer",
            "format": "int32"
          },
          "sort": {
            "$ref": "#/components/schemas/SortObject"
          },
          "numberOfElements": {
            "type": "integer",
            "format": "int32"
          },
          "empty": {
            "type": "boolean"
          }
        }
      },
      "PageableObject": {
        "type": "object",
        "properties": {
          "unpaged": {
            "type": "boolean"
          },
          "paged": {
            "type": "boolean"
          },
          "pageNumber": {
            "type": "integer",
            "format": "int32"
          },
          "pageSize": {
            "type": "integer",
            "format": "int32"
          },
          "offset": {
            "type": "integer",
            "format": "int64"
          },
          "sort": {
            "$ref": "#/components/schemas/SortObject"
          }
        }
      },
      "SellerDTO": {
        "type": "object",
        "properties": {
          "id": {
            "type": "integer",
            "format": "int64"
          },
          "name": {
            "type": "string"
          },
          "reputation": {
            "type": "number",
            "format": "double"
          },
          "registrationDate": {
            "type": "string"
          },
          "formattedReputation": {
            "type": "string"
          },
          "highReputation": {
            "type": "boolean"
          }
        }
      },
      "ShippingDto": {
        "type": "object",
        "properties": {
          "mode": {
            "type": "string"
          },
          "freeShipping": {
            "type": "boolean"
          },
          "estimatedDelivery": {
            "type": "string"
          }
        }
      },
      "SortObject": {
        "type": "object",
        "properties": {
          "unsorted": {
            "type": "boolean"
          },
          "sorted": {
            "type": "boolean"
          },
          "empty": {
            "type": "boolean"
          }
        }
      }
    }
  }
}
```