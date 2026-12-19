# Compilar o Pulse Ring BR

## Requisitos locais
- JDK 17 (recomendado para Android Gradle Plugin 8.9.1)
- Android SDK com Android SDK Platform 36 e Build Tools compatíveis
- Conexão à internet na primeira compilação para baixar Gradle e dependências Maven

## Gerar APK de teste

```bash
./gradlew --no-daemon :app:assembleDebug
```

O APK será gerado em:

`app/build/outputs/apk/debug/app-debug.apk`

O APK debug é assinado automaticamente com a chave de depuração do Android e pode ser instalado para testes.

## Compilação na nuvem (GitHub Actions)

O workflow `.github/workflows/pulse-ring-br-apk.yml` compila o APK quando enviado à branch `main` ou quando iniciado manualmente em **Actions → Pulse Ring BR - Build APK → Run workflow**.

Depois da execução, baixe `pulse-ring-br-debug-apk` na seção **Artifacts**.

## Observações
- O APK debug não é uma versão de distribuição assinada com chave própria.
- Para atualizações instaláveis sobre a mesma versão, será necessário manter uma chave de assinatura privada e segura.
- Não coloque senhas ou keystores no repositório.
