# Descubre Hidalgo

Guía sin conexión de gastronomía, Pueblos Mágicos, atractivos, trivia y presupuesto del estado de Hidalgo, México.

- 10 platillos y bebidas típicas
- Los 9 Pueblos Mágicos
- 8 atractivos naturales y culturales
- Calculadora de presupuesto de ruta
- Trivia cultural
- Favoritos guardados en el teléfono

La app no pide permisos, no usa internet, no tiene anuncios ni rastreadores.

## Compilar

Requisitos: JDK 17 o superior, Android SDK con API 36 y Android Studio (opcional).

```bash
./gradlew assembleDebug
```

Para generar un APK de release firmado, coloca tu keystore en `my-upload-key.jks` (o apunta `KEYSTORE_PATH` a otro archivo) y define las variables de entorno `STORE_PASSWORD` y `KEY_PASSWORD`:

```bash
./gradlew assembleRelease
```

Si el keystore no existe, el APK de release se genera sin firmar. Así lo compila F-Droid, que después lo firma con su propia clave.

El keystore, las contraseñas y `local.properties` no se suben al repositorio.

## Publicar en F-Droid

La receta de metadatos está en `fdroid/com.descubrehidalgo.app.yml` y los textos de la ficha en `fastlane/metadata/android/`. F-Droid compila desde el código fuente de este repositorio, no desde el APK.

## Licencia

GNU General Public License v3.0 o posterior. Ver [LICENSE](LICENSE).

El texto y los datos turísticos se pueden reutilizar citando la fuente. Las fotografías y la música incluidas son material de sus autores originales.

## Créditos

- Tipografías: Playfair Display y Plus Jakarta Sans (SIL Open Font License 1.1).
