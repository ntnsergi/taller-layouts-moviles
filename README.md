# Informe: Taller Práctico — Layouts en Android Studio

**Entorno:** Android Studio (plantilla *Empty Views Activity*)

## 1. Preguntas por ejercicio

### Ejercicio 1: `LinearLayout` — Tarjeta de perfil

1. **Cambia el `layout_weight` del segundo botón a `2`. ¿Qué ocurre y por qué?**
   * **Respuesta:** El botón **"Mensaje"** se vuelve el doble de ancho que **"Seguir"** ocupa $\frac{2}{3}$ del espacio disponible frente a $\frac{1}{3}$ de **"Seguir"**. Esto ocurre porque `LinearLayout` reparte el espacio libre horizontal de forma proporcional a la suma total de los pesos ($1 + 2 = 3$).

### Ejercicio 2: `RelativeLayout` — Tarjeta de noticia

1. **Reflexiona: ¿qué pasaría si eliminas el `id` de la imagen? ¿Por qué las demás vistas dejarían de posicionarse bien?**
   * **Respuesta:** El proyecto marcaría error de compilación porque las demás vistas (`tvTitulo`, `tvFecha`, `tvAutor` y `btnLeer`) hacen referencia a `@id/imgNoticia` para ubicarse; si se quitaran esas referencias, todas se amontonarían en la esquina superior izquierda. En `RelativeLayout`, cada vista depende del `id` de sus hermanos para calcular posiciones relativas como `layout_toEndOf` o `layout_alignBottom`.

### Ejercicio 3: `ConstraintLayout` — Pantalla de login

1. **Rota el emulador a horizontal. ¿La pantalla sigue siendo usable? Si no, ajusta los márgenes.**
   * **Respuesta:** Con los márgenes originales la pantalla queda muy apretada en modo horizontal y los botones o el enlace de registro pueden quedar ocultos, especialmente al abrir el teclado. Al reducir los márgenes verticales (`layout_marginTop`), todos los elementos vuelven a verse y usarse con comodidad.

2. **Elimina una restricción horizontal de cualquier vista y observa qué ocurre en el emulador. Explica el resultado.**
   * **Respuesta:** La vista pierde su centrado y se pega al único extremo donde conservó restricción (o colapsa su ancho si tiene `0dp`). Esto pasa porque `ConstraintLayout` necesita restricciones opuestas (`Start` y `End`) para centrar una vista o calcular el ancho adaptable (`match constraint`).

### Ejercicio 4: `FrameLayout` — Ícono con insignia de notificación

1. **Cambia el orden de las vistas en el XML. ¿Qué vista queda al frente y por qué?**
   * **Respuesta:** El **`ImageView`** queda al frente y tapa la insignia. Esto ocurre porque `FrameLayout` apila las vistas según el orden en que están escritas en el XML: la primera se dibuja al fondo y las siguientes se dibujan encima.

## 2. Preguntas de verificación

1. **¿Qué ventaja ofrece `ConstraintLayout` frente a anidar varios `LinearLayout`?**
   * **Respuesta:** Permite crear interfaces complejas y adaptables en una **jerarquía plana** (un solo nivel), evitando múltiples contenedores anidados y mejorando el rendimiento al dibujar la pantalla.

2. **¿Para qué sirve usar `0dp` junto con `layout_weight`?**
   * **Respuesta:** Sirve para que Android no calcule un tamaño inicial según el contenido de cada vista, sino que reparta todo el espacio disponible de forma exacta y proporcional según el peso (`layout_weight`) asignado a cada elemento.

3. **¿Cuál es la diferencia entre `gravity` y `layout_gravity`?**
   * **Respuesta:** `gravity` alinea el **contenido interno** dentro de la propia vista (por ejemplo, el texto dentro de un `TextView`), mientras que `layout_gravity` alinea la **vista completa respecto a su contenedor padre**.

4. **¿Por qué se recomienda usar `dp` para medidas y `sp` para texto?**
   * **Respuesta:** `dp` escala según la densidad de píxeles de cada pantalla para mantener tamaños físicos consistentes en botones y márgenes, mientras que `sp` además respeta el tamaño de letra configurado por el usuario en los ajustes de accesibilidad del teléfono.

5. **¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
   * **Respuesta:** Genera una jerarquía muy profunda que hace más lenta la medición y el dibujado de la interfaz, consumiendo más memoria. Se evita usando `ConstraintLayout` para organizar los elementos en un solo nivel sin contenedores anidados.

## 3. Conclusiones y recomendaciones

### Conclusiones

* Elegir el *layout* adecuado simplifica el código XML y mejora el rendimiento y la adaptabilidad de la interfaz en distintos tamaños y orientaciones de pantalla.
* `ConstraintLayout` es el contenedor más flexible para pantallas completas con jerarquía plana, mientras que `LinearLayout`, `FrameLayout` y `GridLayout` resuelven de forma directa distribuciones proporcionales, superposiciones y cuadrículas.

### Recomendaciones

* Usar `0dp` cuando se trabaje con pesos en `LinearLayout` o restricciones opuestas en `ConstraintLayout` para que los elementos se adapten al ancho disponible.
* Probar siempre las pantallas en orientación vertical y horizontal para verificar que ningún elemento quede oculto o superpuesto.

## 4. Anexos (Capturas de pantalla en ejecución)

### Anexo 1: Pantalla principal (`MainActivity`)

<img width="1917" height="1198" alt="image" src="https://github.com/user-attachments/assets/098e6b50-e719-4426-9db0-c84d73c39b17" />


### Anexo 2: Ejercicio 1 — Tarjeta de perfil (`LinearLayout`)

<img width="1917" height="1198" alt="image" src="https://github.com/user-attachments/assets/adea56c0-7656-4a00-81e7-a03edfd3d700" />


### Anexo 3: Ejercicio 2 — Tarjeta de noticia (`RelativeLayout`)

<img width="1917" height="1198" alt="image" src="https://github.com/user-attachments/assets/b17dbcb9-9671-443f-9ef9-68f0624cfd1f" />


### Anexo 4: Ejercicio 3 — Pantalla de login (`ConstraintLayout`)

<img width="1917" height="1198" alt="image" src="https://github.com/user-attachments/assets/902e5ca1-ecf9-49cf-be0d-e7fd755bf4ba" />


### Anexo 5: Ejercicio 4 — Ícono con insignia y banner (`FrameLayout`)

<img width="1917" height="1198" alt="image" src="https://github.com/user-attachments/assets/388ef788-5145-447a-a1e3-570c38652332" />


### Anexo 6: Ejercicio 5 — Calculadora básica (`GridLayout`)

<img width="1917" height="1198" alt="image" src="https://github.com/user-attachments/assets/f97b4b39-00a1-48a8-a3f2-557ebda87e52" />
