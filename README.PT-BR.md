# Pulse Ring BR 🇧🇷

Aplicativo Android independente para smart rings, com foco inicial no ZRSE ZR001 (Bluetooth `AIR`).

Este projeto deriva do PulseLoop Android e mantém os créditos e a licença CC BY 4.0 do projeto original. Consulte `LICENSE` e `PROJECT_STATUS_PT_BR.md`.

## Objetivos
- Conexão Bluetooth BLE e leitura do protocolo 56FF/JRing.
- Dashboard em português do Brasil.
- Histórico local de métricas, sono e atividade, conforme suporte real do anel.
- Diagnóstico de pacotes BLE para investigar serviços proprietários.
- Investigação dos serviços `0xFEF5` e `0xFF12` para possível suporte adicional.

## Dispositivo inicial
O nRF Connect identificou no dispositivo `AIR` o serviço `0x56FF`, com `0x33F3` para escrita e `0x33F4` para notificações. Também foram observados `0xFEF5` e `0xFF12`. A presença desses UUIDs não garante, por si só, que todas as métricas estejam disponíveis.

## Compilação
Requer Android SDK 36 e JDK 17 ou superior. Para compilar uma versão de depuração em um ambiente Android configurado:

```bash
./gradlew assembleDebug
```

O APK de depuração será gerado em `app/build/outputs/apk/debug/`.
