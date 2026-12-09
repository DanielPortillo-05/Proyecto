<img width="554" height="554" alt="image" src="https://github.com/user-attachments/assets/95fbad46-8e9e-43af-afe1-6702c8e7f7c2" />
<div align="center">

# Universidad Nacional Autónoma de Honduras
## UNAH Campus Cortés
### Departamento de Ingeniería en Sistemas Computacionales

---

# Servicio Técnico
### Gestor de Órdenes de Servicio Técnico

**Asignatura:** Programación Orientada a Objetos<br>
**Proyecto:** A

---

**Integrantes:**<br>
Daniel Portillo — 20252000662<br>
Diego Pineda — 2026200144

**Docente:** Juan Alvarenga<br>
**Sección:** 0901<br>
**Fecha de entrega:** 10 de noviembre de 2026

San Pedro Sula, Honduras

</div>

---

## Descripción

Aplicación de escritorio (Java Swing) para administrar las órdenes de un taller de reparación: recepción de equipos, diagnóstico, cálculo de presupuestos y entrega. Todas las órdenes se guardan en memoria.

## Estructura

| Paquete | Contenido |
|---|---|
| `modelo` | `EquipoReparacion` (abstracta), `Smartphone`, `Laptop`, `ConsolaVideojuegos`, `Estado`, `Urgencia` |
| `servicio` | `GestorTaller`: administra las órdenes, filtra por estado y totaliza la recaudación |
| `vista` | `FrmTechRepair`: formulario principal diseñado con NetBeans |

## Reglas de presupuesto

- Smartphone: L 250.00 por hora + L 1,800.00 si incluye cambio de pantalla.
- Laptop: L 350.00 por hora (L 500.00 si es gamer) + L 1,200.00 si requiere repuesto importado.
- Consola de videojuegos: L 300.00 por hora + L 150.00 por cada control.
- Servicios opcionales: L 200.00 por respaldo de datos y L 150.00 por limpieza interna.
- Urgencia prioritaria: recargo del 25 % sobre el subtotal. Garantía: presupuesto de L 0.00.

## Cómo ejecutarlo

Requiere Java 17 o superior.

1. Abrir la carpeta del proyecto en NetBeans.
2. Ejecutar la clase `vista.FrmTechRepair`.

## Integrantes y responsabilidades

| Integrante | Cuenta de GitHub | Parte del proyecto |
|---|---|---|
| Daniel Portillo | [@usuario] | [por completar] |
| Diego Pineda | [@usuario] | [por completar] |

## Herramientas utilizadas

[Indicar si se usó alguna herramienta de IA y para qué, según lo que pida el curso.]
