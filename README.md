# Máquina de Café con TDD

[![CI Pipeline](https://github.com/Starling2001-STCODE/maquina-cafe-tdd/actions/workflows/ci-pipeline.yml/badge.svg)](https://github.com/Starling2001-STCODE/maquina-cafe-tdd/actions/workflows/ci-pipeline.yml)

Práctica de **Desarrollo Basado en Pruebas (TDD)**: una máquina dispensadora de café en Java, construida a partir de los casos de prueba en JUnit de la guía.

- **Estudiante:** Starling Daniel Rosario Franco · Matrícula 2018-6931
- **Materia:** Introducción a la Ingeniería de Software · ITLA
- **Maestra:** Eduandy Isabel Cruz Abreu
- **Unidad:** III · Desarrollo Ágil

## Qué hace

1. Seleccionar el tamaño del vaso: pequeño (3 oz), mediano (5 oz) o grande (7 oz).
2. Seleccionar las cucharadas de azúcar.
3. Recoger el vaso.

Si no hay vasos, café o azúcar, muestra «No hay Vasos», «No hay Cafe» o «No hay Azucar» y cancela el pedido sin gastar nada.

## Cómo ejecutarlo

Requiere Java 11 o superior.

| Qué | Cómo |
|---|---|
| Pruebas | `ejecutar-pruebas.bat`, `mvn test` o, en Eclipse, *Run As → JUnit Test* |
| Aplicación | `ejecutar-app.bat` o la clase `maquinacafe.App` |

## Integración continua (CI/CD)

El workflow [`.github/workflows/ci-pipeline.yml`](.github/workflows/ci-pipeline.yml) se ejecuta con GitHub Actions en cada `push` y cada `pull_request`: clona el repositorio, prepara el entorno, instala Java 11 y corre `mvn test` con las 23 pruebas JUnit. Si alguna prueba falla, el pipeline se marca en rojo.

Ramas: `main` (versión estable), `develop` (integración) y `feature/*` (nuevas funcionalidades, que entran a `develop` por pull request).

## Estructura

```
src/main/java/maquinacafe/   Vaso, Cafetera, Azucarero, MaquinaDeCafe, App
src/test/java/maquinacafe/   TestVaso, TestCafetera, TestAzuquero, TestMaquinaDeCafe (guía)
                             TestMejorasRefactor (pruebas agregadas en la refactorización)
lib/                         junit-4.13.2.jar, hamcrest-core-1.3.jar
```

## Resultado

23 pruebas en verde: 19 de la guía y 4 agregadas.

![Pruebas JUnit](capturas/01-pruebas-junit.png)

![Pedidos en la máquina](capturas/02-app-pedidos.png)

![No hay vasos](capturas/03-app-no-hay-vasos.png)
