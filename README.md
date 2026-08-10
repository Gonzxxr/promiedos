> Proyecto personal desarrollado con fines educativos/portfolio, 
> inspirado en la idea de sitios de estadísticas de fútbol como Promiedos. 
> Sin afiliación con el sitio o la marca original.


# Promiedos

API-Rest en la cual se puede simular un torneo de futbol, agregando equipos, jugadores, partidos, cada uno con sus respectivos datos y pudiendo ver en la sección de Tabla de Posiciones como le esta yendo a cada uno de los equipos hasta el momento (Pts, PJ,PG,PE,PP,GF,GC,DG).

## Stack
Para el desarrollo del mismo utilice Java/Spring boot para el Back-End, y Angular para el Front-End.

## Funcionalidades

- CRUD de equipos, jugadores y partidos
- Registro de goles y asistencias por Partido
- Calculo de tabla posiciones automatico (Pts,PJ,PG,PE,PP,GF,GC,DG)
- Actualización automática del estado de partidos vencidos (Scheduler)

## Como levantarlo

### BackEnd
- Clonar el repositorio
- Configurar el application.properties para la conexión con su base de datos
- Correr PromiedosApplication

### FrontEnd
- cd "promiedos-front"
- npm install
- ng serve -o en la terminal

##Capturas




