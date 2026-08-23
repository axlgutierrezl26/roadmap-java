# Static
Significa que un atributo, metodo o bloque pertenece a la clase, no a las instanacias (Objetos)
creadas de esa clase.

## Cuando usar atributos static
1. Constantes Globaless: Math.PI, Integer.MAX_VALUE
2. Contadores de objetos: Numero de empleados creados.
3. Configuracion compartida: Nombre de Empresa , URL base.


## Cuando usar metodos static
Cuando el metodo no depende del estado de un objeto.
1. Math.sqrt(): Solo realiza un calculo.
2. Colleactions.sort(): Opera sobre una coleccion recibida.
3. LocalDate.now(): Crea un objeto nuevo.

## Cuando usar final static (Constantes)
1. Cuando una variable nunca cambia.
2. Todas son public static final

## Cuando usar block static
1. Se ejecuta solo una vez , cuando la clase carga.
2. Sirve para iniciar configuraciones
3. Leer propiedades
4. Registrar drivers(Antes era muy comun con JDBC)

## Cuando usar internal class static
1. Una clase dentro de la otra.
2. Utilzada para agrupar logica relacionada.