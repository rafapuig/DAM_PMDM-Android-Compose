# produceState

![https://developer.android.com/develop/ui/compose/side-effects#producestate]

Convierte un estado que no es de Compose en un estado de Compose.

Lanza una corrutina con scope ligado a la composición
que puede poner valores en un estado que es devuelto.

El State devuelto fusiona (conflates), si se reasigna el mismo
valor no dispara una recomposición.