# Carteirinha SENAI

Aplicativo Android para exibição de carteirinha de estudante do SENAI com QR code.

## Funcionalidades

- Exibe foto do aluno em formato circular
- Mostra nome do aluno e nome do curso
- Gera QR code a partir de uma imagem existente
- Interface moderna e responsiva

## Tecnologias

- **Kotlin** - Linguagem de programação
- **Jetpack Compose** - Framework de UI
- **ZXing** - Biblioteca para geração e decodificação de QR codes
- **Material Design 3** - Design system

## Estrutura

- `MainActivity.kt` - Activity principal do aplicativo
- `CarteirinhaScreen.kt` - Componente Compose da carteirinha
- Recursos de imagem em `res/drawable/`

## Como usar

1. Configure os dados do aluno no `MainActivity.kt`:

   ```kotlin
   CarteirinhaScreen(
       nomeAluno = "Nome do Aluno",
       nomeCurso = "Nome do Curso",
       fotoAluno = R.drawable.foto_aluno,
       qrCodeImage = R.drawable.qrcode_image
   )
   ```

2. Compile e execute o aplicativo no Android Studio.

## Requisitos

- Android Studio
- Android SDK 24+
- Kotlin 2.0+
