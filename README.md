# SIGET APP 🚦

## Descripción
Simulador de concurrencia basado en el problema Productor-Consumidor, aplicado al Sistema Inteligente de Gestión de Tráfico (SIGET). Desarrollado en Java, simula la comunicación entre sensores de tráfico y módulos de análisis mediante hilos concurrentes y mecanismos de sincronización.

## Requisitos
- Java JDK instalado
- Apache NetBeans
- Maven como gestor de dependencias

## Cómo ejecutarlo
1. Clonar el repositorio
```
git clone https://github.com/Jaimehoyos804/SIGET_APP
```
2. Abrir el proyecto en NetBeans
3. Ejecutar la clase principal `SIGET_APP`

## Estructura del proyecto
| Clase | Descripción |
|---|---|
| `Datos` | Modela la información de tráfico: semáforos, vehículos y congestión |
| `Búfer` | Cola compartida sincronizada entre productores y consumidores |
| `Productores` | Sensores que generan datos de tráfico concurrentemente |
| `Consumidores` | Módulos que analizan y procesan los datos del tráfico |
| `SIGET_APP` | Clase principal que inicializa y lanza los 8 hilos del sistema |

## Mecanismos de concurrencia
| Elemento | Uso |
|---|---|
| `synchronized` | Garantiza acceso exclusivo al búfer evitando condiciones de carrera |
| `wait()` | Pausa los hilos cuando el búfer está lleno o vacío |
| `notifyAll()` | Despierta los hilos en espera cuando el búfer cambia de estado |
| `Thread` | Representa cada sensor y módulo como un proceso independiente |

## Autor
Jaime Hoyos - 2026
