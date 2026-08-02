# Teléfono Chino

Mod para **Minecraft 1.20.1 (Forge)** que añade un único item: el *Teléfono Chino*, un teléfono móvil con modelo 3D hecho en Blockbench.

De momento el item es puramente decorativo — no tiene funcionalidad al usarlo.

## Requisitos

| | |
|---|---|
| Minecraft | 1.20.1 |
| Forge | 47.4.10 o superior |
| Java | 17 |

## Instalación

1. Instala [Minecraft Forge para 1.20.1](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.20.1.html).
2. Descarga el `.jar` desde la pestaña *Releases* de este repositorio.
3. Cópialo en tu carpeta `mods`.

Dentro del juego lo encuentras en la pestaña **Herramientas y utilidades** del inventario creativo, o con:

```
/give @s telefonochino:telefono_chino
```

## Cómo está hecho esto (transparencia)

Este proyecto está hecho **casi enteramente con asistencia de IA**, y me parece justo dejarlo claro en vez de disimularlo. El reparto real del trabajo fue:

**Modelo 3D** — La idea, el diseño y las decisiones son mías, pero no modelé a mano: usé un agente de IA (**Antigravity con Gemini Flash 3.6**) conectado a **Blockbench** a través de un servidor **MCP**. Yo dirigía y corregía, el agente ejecutaba en Blockbench. Las texturas se generaron en el mismo proceso y quedaron incrustadas en el `.bbmodel`.

**Código del mod** — Escrito con **Claude Code** (Claude Opus 5): estructura del proyecto Forge sobre el MDK oficial, clase `@Mod`, registro del item con `DeferredRegister`, y el empaquetado de recursos.

**Adaptaciones del modelo exportado** — El `.json` que salió de Blockbench no servía tal cual como modelo de item. Hubo que:

- Recentrarlo (`+8` en X y Z): estaba centrado en X=0, pero Minecraft espera el objeto dentro del cubo 0–16 y rota los items alrededor de (8, 8, 8).
- Añadirle el bloque `display`, que el export no incluía. Sin él, el item se ve plano y descolocado en la mano y en el inventario.
- Extraer las 6 texturas PNG, que venían en base64 dentro del `.bbmodel` y no en el `.json`.

**Lo que aporté yo** — La idea, el diseño del teléfono, la dirección de ambos agentes, las decisiones de qué hacer y las pruebas en el juego.

## Estructura del proyecto

```
├── modelos-blockbench/          Fuente .bbmodel original (editable en Blockbench)
└── src/main/
    ├── java/com/martin/telefonochino/
    │   ├── TelefonoChino.java   Punto de entrada @Mod
    │   └── ModItems.java        Registro del item
    └── resources/
        ├── META-INF/mods.toml   Metadatos del mod
        └── assets/telefonochino/
            ├── models/item/     Modelo 3D adaptado
            ├── textures/item/   Las 6 texturas PNG
            └── lang/            es_es, es_mx, en_us
```

Todo se conecta por **convención de nombres**: el id `telefono_chino` que se registra en `ModItems.java` es el mismo que Minecraft busca en `models/item/telefono_chino.json` y en la clave de traducción `item.telefonochino.telefono_chino`.

## Compilar desde el código fuente

```bash
git clone https://github.com/MarTryxz/EMSCAC-mod.git
cd EMSCAC-mod
./gradlew build
```

El `.jar` queda en `build/libs/`. Para probarlo en un cliente de desarrollo:

```bash
./gradlew runClient
```

> **Nota para quien toque `META-INF/mods.toml`:** ese archivo pasa por el motor de plantillas de Groovy durante `processResources`. La sintaxis de plantilla `$` + llaves se evalúa como código **incluso dentro de comentarios**, y rompe la compilación con un error que apunta a `processResources` y despista bastante.

## Licencia

All Rights Reserved.
