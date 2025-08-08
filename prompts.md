# msproduct – Cómo ejecutar

## Requisitos

```bash
***base***

'ayudame y dame un contrato para recibir un endpoint get de los datos
Datos del producto (título, descripción, precio, imágenes, atributos…).
Información relacionada (vendedor, envíos, stock, categorías, valoraciones…).'

***resultado***

JSON con tipo de datos relacionados
```

```bash
{
  "item": {
    "id": "MLA12345",
    "title": "Smartphone XYZ",
    "description": "Pantalla 6.5\", 128 GB, cámara 48 MP",
    "price": {
      "currency": "ARS",
      "amount": 49999,
      "decimals": 0
    },
    "pictures": [
      "https://…/img1.jpg",
      "https://…/img2.jpg"
    ],
    "attributes": [
      { "name": "Marca",       "value": "XYZ" },
      { "name": "Memoria RAM", "value": "6 GB"   },
      { "name": "Batería",     "value": "4000 mAh" }
    ]
  },
  "related": {
    "seller": {
      "id": "SELLER789",
      "name": "TecnoShop",
      "reputation": 4.7,
      "registration_date": "2018-05-10"
    },
    "shipping": {
      "mode": "full",
      "free_shipping": true,
      "estimated_delivery": "3-5 días hábiles"
    },
    "stock": {
      "available": 12,
      "sold_quantity": 250
    },
    "categories": [
      "Electrónica",
      "Celulares y Smartphones",
      "Smartphones"
    ],
    "reviews": {
      "average_rating": 4.3,
      "total_reviews": 124,
      "top_comments": [
        "Excelente relación precio/calidad",
        "La batería dura todo el día"
      ]
    }
  }
}

```