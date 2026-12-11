# Ficha para Huawei AppGallery — Descubre Hidalgo

Todo lo que pide el formulario de AppGallery está aquí, listo para copiar y pegar.

| Campo del formulario | Valor | Dónde está |
| --- | --- | --- |
| Nombre de la app (es) | `Descubre Hidalgo` | `ficha-es.md` |
| Nombre de la app (en) | `Descubre Hidalgo` | `ficha-en.md` |
| Descripción breve | 1 línea, menos de 80 caracteres | `ficha-es.md` |
| Descripción completa | Menos de 8000 caracteres | `ficha-es.md` |
| Categoría | Viajes (alternativa: Educación) | abajo |
| Etiquetas | Turismo, Guía, Gastronomía | abajo |
| Icono | `icon-512.png` (512x512) y `icon-216.png` (216x216) | esta carpeta |
| Capturas | `screenshots/01-inicio.png` … `04-trivia.png` (1080x1920) | `screenshots/` |
| Política de privacidad | https://1725110441-yair.github.io/DescubreHidalgo/privacy.html | `docs/privacy.html` |
| Correo de contacto | yolvera176@gmail.com | — |
| Precio | Gratis | — |
| Países | México (se puede ampliar a toda Latinoamérica y España) | — |
| APK | `app-release.apk` v1.0 (12.49 MB) | release de GitHub |

Datos técnicos del APK (para la sección de cumplimiento y verificación):
`datos-apk.txt`

## Pasos en la consola de AppGallery

1. Entra a <https://developer.huawei.com/consumer/es/app/> y crea una cuenta con tu Huawei ID (gratis). Elige **Individual** como tipo de desarrollador.
2. Verifica tu identidad: piden nombre, país, teléfono y una identificación oficial (INE por ambos lados suele bastar). Tarda de 1 a 2 días hábiles.
3. En **AppGallery Connect → Mis apps → Nueva app**: nombre `Descubre Hidalgo`, categoría **Viajes**, idioma predeterminado **Español (Latinoamérica)** y agrega también **Inglés (Estados Unidos)**.
4. En **Información de la app** pega los textos de `ficha-es.md` y `ficha-en.md`, sube `icon-512.png` y las 4 capturas.
5. En **Distribución**: sube el APK `app-release.apk`, elige **Gratis**, países de distribución y acepta las declaraciones. Todas las casillas de datos personales van en **No** (la app no recoge nada).
6. Envía a revisión. La primera revisión tarda entre 1 y 3 días hábiles; si piden cambios, el detalle llega al correo y a la consola.

## Respuestas para el cuestionario de contenido

- **¿La app recopila datos personales?** No.
- **¿Solicita permisos sensibles?** No solicita ningún permiso.
- **¿Tiene compras dentro de la app?** No.
- **¿Tiene anuncios?** No.
- **¿Contenido generado por IA en la app?** No: la app no usa IA en tiempo de ejecución; el contenido es texto fijo revisado por el autor.
- **¿Contenido para adultos?** No, apta para todo público.
- **Clasificación de edad:** 3+.

## Por qué puede tardar un poco más de lo normal

El APK está firmado con llave propia (v2) y no incluye servicios de Huawei (HMS). Eso no es un problema: AppGallery acepta APK estándar sin HMS, solo lo revisan un poco más. Si rechazan por eso, la solución es marcar la app como "no requiere HMS" en la ficha, no recompilar nada.
