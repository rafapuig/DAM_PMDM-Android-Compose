# El ciclo de vida de una actividad

![Ciclo de vida de la Activity](https://developer.android.com/guide/components/images/activity_lifecycle.png)

https://developer.android.com/guide/components/activities/activity-lifecycle

Los callbacks se debe usar para acciones que sean propias de la actividad.

El código que implementa las acciones de un componente dependiente 
del ciclo de vida de la actividad debe ir en el propio componente. 
Y para eso haremos el componente lifecyicle-aware del ciclo de la actividad.

## onCreate
Cuando se crea la actividad se llama al método onCreate()
Solamente se llama una vez durante la vida de la actividad

Un componente lifecycle-aware del ciclo de vida de esta actividad
recibe el evento ON_CREATE

Normalmente, lo usamos para declarar la UI de la actividad mediante
el método setContentView() o setContent() en el caso de una UI con 
Jetpack Compose

## onStart
La actividad es visible para el usuario y se prepara para interactuar con 
el usuario

Un componente lifecycle-aware del ciclo de vida de esta actividad
recibe el evento ON_START

## onResume
La actividad se ha vuelto visible y está lista para interactuar con el usuario
Está en primer plano (foreground) hasta que pierde el foco:
- el usuario navega a otra actividad

Un componente lifecycle-aware del ciclo de vida de esta actividad
recibe el evento ON_RESUME.
Aquí es donde el componente debe habilitar la funcionalidad que desea
llevar a cabo mientras la actividad está en primer plano:
- la preview de la cámara

## onPause
La actividad está en segundo plano (background) pero visible para el usuario
Está lista para perder el foco:
- el usuario navega a otra actividad

Un componente lifecycle-aware del ciclo de vida de esta actividad
recibe el evento ON_PAUSE.
Aquí el componente detiene la funcionalidad.

## onStop
La actividad no está visible para el usuario y está lista para ser destruida

Un componente lifecycle-aware del ciclo de vida de esta actividad
recibe el evento ON_STOP.

Es el momento para realizar operaciones de cierre que seran intensivas en CPU.

## onDestroy
La actividad está a punto de ser destruida

Un componente lifecycle-aware del ciclo de vida de esta actividad
recibe el evento ON_DESTROY

Se invoca por 2 motivos:
1. La actividad se está finalizando por acción del usuario o
 por llamada al método finish()
2. La actividad está a punto de ser destruida por el sistema
debido a un cambio de configuración (rotación, cambio a dark-mode, etc)

Si la actividad es destruida debido a un cambio de configuración en sistema
inmediatamente crea una nueva instancia y llama al onCreate()



