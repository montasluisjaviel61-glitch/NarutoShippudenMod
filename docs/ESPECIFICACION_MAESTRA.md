# Especificación maestra — Naruto Shippuden Mod

**Objetivo de plataforma:** Minecraft Java 1.20.1, Forge 47.x, Java 17.  
**Autor del proyecto:** Luis Javiel Montas Peralta.  
**Idioma principal del juego:** español.  
**Regla de desarrollo:** entregar incrementos pequeños, compilables y verificables; no marcar una característica como terminada hasta que exista en código y haya pasado una compilación.

## Visión

Crear una aventura shinobi de mundo abierto inspirada en Naruto Shippuden. El jugador podrá elegir su aldea de origen y clan, entrenar con maestros, aprender técnicas, explorar territorios y participar en arcos narrativos. El contenido se implementará por etapas. «Todo el anime» es la meta de amplitud, no una promesa de que cada personaje, prenda, técnica y escena esté disponible en la primera versión.

## Requisitos funcionales del usuario

### Mundo y aldeas
- Las Cinco Grandes Aldeas: Konoha, Sunagakure, Kirigakure, Kumogakure e Iwagakure.
- Aldeas adicionales: Amegakure, Otogakure, Kusagakure, Takigakure y otras localidades importantes.
- Lugares emblemáticos: Valle del Fin, Bosque de la Muerte, Monte Myōboku, guaridas y campos de batalla.
- Aldeas construidas como estructuras explorables, conectadas por caminos, regiones y puntos de interés.
- Selección de aldea de nacimiento al crear personaje / iniciar partida.

### Personaje, clanes y progresión
- Selección de clan al crear personaje: Uchiha, Uzumaki, Hyūga, Nara y otros.
- Progresión por entrenamiento, misiones, práctica y maestros.
- NPCs maestros en aldeas, con diálogos, requisitos y desbloqueo de técnicas.
- Sistema de chakra con reservas, regeneración, control y gasto por habilidad.
- Caminar por paredes y correr sobre el agua mediante control de chakra, con consumo y habilidad mínima.
- Ropa y equipo shinobi basados en las distintas etapas y facciones del anime. Implementar recursos originales del proyecto; no incorporar texturas, modelos, audio ni video extraídos de material protegido sin autorización.

### Combate y técnicas
- Menú de jutsus en la tecla **Ñ**, mostrando solo técnicas aprendidas y disponibles.
- Sellos manuales como secuencias de entrada configurables para técnicas que los requieran.
- Afinidades elementales y técnicas de fuego, viento, rayo, tierra, agua, yin/yang y combinaciones conforme avance el proyecto.
- Clones de sombra y multiclones.
- Técnicas de sellado y contramedidas.
- Comandos de prueba para administradores/jugadores con permisos: invocar objetos, aprender técnicas, ajustar chakra y generar encuentros. Los comandos de prueba deben estar documentados y no sustituir la progresión normal.

### Dojutsu y poderes Uchiha
- Sharingan y sus etapas; Mangekyō con habilidades individuales por ojo/personaje.
- Obito: Kamui, intangibilidad con límites y enfriamiento, absorción/traslado, dimensión Kamui y efecto visual de distorsión/remolino.
- Tecla **M** para abrir el selector de entidades/objetos guardados en la dimensión Kamui y devolver el elemento seleccionado.
- Susanoo parcial, normal y perfecto, con progresión, coste de chakra, duración, vulnerabilidad y habilidades propias.
- Posibilidad avanzada de combinación entre Susanoo de Sasuke y chakra de Bijū, desbloqueada mediante requisitos de historia/progresión.
- Byakugan y técnicas Hyūga; otros poderes oculares se priorizan después del núcleo de combate.

### Bijū y Jinchūriki
- Las nueve bestias con cola, cada una con identidad, habilidades, encuentros y escala de jefe.
- Sellos de contención y sistema de jinchūriki.
- Medidor de influencia/ira del Bijū; perder el control debe ser un riesgo jugable con señales, efectos y oportunidad de recuperar el control.
- Técnicas de sellado, vínculo/entrenamiento y formas de chakra de la bestia.
- El jugador debe poder usar clones junto con una forma de chakra de Kurama si desbloquea los requisitos y el equilibrio del sistema lo permite.

### Técnicas especiales, invocaciones y reanimación
- Modos sabios y entrenamiento asociado.
- Modo sabio de Kabuto como conjunto avanzado de habilidades.
- Edo Tensei como técnica de alto nivel con preparación, costes y límites; no permitir invocaciones permanentes sin control.
- Invocaciones y técnicas de sellado relacionadas.

### Historia, NPCs y misiones
- Modo historia por arcos: Examen Chūnin, ataque de Pain y Cuarta Guerra Ninja, implementados gradualmente.
- Misiones de aldea, rangos ninja, exámenes, eventos, jefes y diálogos.
- NPCs y personajes de referencia con comportamientos y recompensas; priorizar personajes clave por arco antes de ampliar el elenco.

### Rendimiento y compatibilidad
- Perfiles de efectos/partículas, distancia de renderizado de efectos, densidad de NPCs, animaciones y detalle visual: Bajo / Medio / Alto.
- Evitar tareas pesadas en cada tick; usar sincronización de red solo para datos necesarios y limitar entidades/partículas simultáneas.
- Probar cliente y servidor dedicado, mundo nuevo y mundo existente, y sesiones multijugador.
- No prometer que todas las PCs rendirán igual: el objetivo es reducir carga y permitir que equipos modestos bajen efectos y densidad.
- OptiFine no se incluirá como dependencia obligatoria del mod. La compatibilidad de OptiFine con Forge y otros mods puede variar; se evaluarán alternativas de rendimiento compatibles con la versión exacta y se publicará una lista probada antes de recomendar un conjunto.

## Teclas solicitadas
- **Ñ:** abrir/cerrar menú de jutsus aprendidos.
- **M:** abrir selector de recuperación de objetos/entidades guardados en Kamui.
- Las teclas deben poder reasignarse desde Controles de Minecraft para evitar conflictos de teclado.

## Roadmap y criterios de aceptación

### Fase 0 — Base técnica (en curso)
- Forge 1.20.1 / Java 17.
- Registro de objetos, pestaña creativa, traducciones y comandos básicos.
- CI de GitHub Actions que compile el JAR.
- Criterio: workflow verde y archivo JAR no vacío producido como artefacto.

### Fase 1 — Núcleo de jugador
- Perfil ninja, selección de aldea/clan, chakra, HUD y guardado persistente.
- Criterio: la selección sobrevive al salir/entrar y los valores de chakra se sincronizan cliente-servidor.

### Fase 2 — Aprendizaje y jutsus
- Maestros, requisitos, libro/menú Ñ y primer conjunto de técnicas.
- Sellos manuales configurables.
- Criterio: una técnica no aparece como aprendida hasta que se desbloquea; se activa con coste, validación del servidor y enfriamiento.

### Fase 3 — Konoha vertical slice
- Una zona de Konoha reconocible, edificios principales, caminos, NPCs de entrenamiento y misiones iniciales.
- Criterio: estructura generada o colocable reproduciblemente en mundo nuevo, sin bloquear la generación.

### Fase 4 — Movimiento y combate
- Caminar por paredes, correr sobre agua, armas ninja, clones y elementos básicos.
- Criterio: validación servidor, costes y límites; evitar exploits de vuelo/infinito.

### Fase 5 — Clanes y dojutsu
- Uchiha/Sharingan inicial y Hyūga/Byakugan inicial; progresión de Mangekyō y habilidades diferenciadas.
- Kamui y dimensión con inventario seguro, límites de capacidad y recuperación protegida de entidades/objetos.
- Criterio: los contenidos dentro de Kamui no se duplican ni se pierden al desconectar o morir; M solo permite recuperar contenido autorizado.

### Fase 6 — Bijū y modos
- Nueve Bijū, sellos, medidor de ira, control y formas de chakra.
- Criterio: estados sincronizados, balanceados y persistentes.

### Fase 7 — Susanoo, sabios y Edo Tensei
- Formas parciales/normal/perfecta; modos sabios; reanimación controlada.
- Criterio: costes, enfriamientos, límites de entidad y pruebas multijugador.

### Fase 8 — Aldeas y arcos de historia
- Expansión de mapa, aldeas menores, Examen Chūnin, Pain y Guerra Ninja.
- Criterio: misiones completables, progreso guardado y compatibilidad con mundos.

### Fase 9 — Ropa, animaciones y optimización final
- Ampliación de atuendos, modelos, animaciones y efectos originales.
- Perfiles Bajo/Medio/Alto; pruebas en hardware de distintas capacidades.
- Criterio: no dejar errores críticos de carga; publicar matriz de compatibilidad real.

## Estado real actual del repositorio

La versión inicial contiene la estructura Forge, kunai, shuriken, pergaminos, pestaña creativa, textos en español, comandos `/naruto ayuda` y `/naruto aldeas`, y workflow de compilación. Los puntos de aldea son referencias de texto, no aldeas construidas. Todavía no están implementados chakra, menú Ñ, maestros, jutsus funcionales, Kamui, Bijū, Susanoo, Edo Tensei, NPCs ni modo historia.

## Política de calidad

- Cada fase debe producir una compilación independiente.
- Revisar errores de consola y registros de Minecraft antes de declarar éxito.
- No sustituir características funcionales por nombres, coordenadas, imágenes o descripciones.
- Mantener comandos de depuración separados de la experiencia normal.
