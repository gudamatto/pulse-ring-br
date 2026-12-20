![PULSELOOP-BR](assets/pulse-ring-br-banner.svg)

<div align="center">

# 🇧🇷 PULSELOOP-BR

**Smart rings no Android, com uma experiência em português brasileiro.**

[![Android](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![CI](https://img.shields.io/badge/CI-passing-2ea44f?logo=githubactions&logoColor=white)](https://github.com/gudamatto/pulse-ring-br/actions)
[![License](https://img.shields.io/badge/license-see%20LICENSE-blue)](LICENSE)

[⬇️ Download APK](#-download-apk) · [Recursos](#-recursos) · [Compatibilidade](#-compatibilidade) · [Compilação](#-compilação)

</div>

---

## ⬇️ Download APK

<div align="center">

### PULSELOOP-BR — Release Candidate

[![Baixar APK](https://img.shields.io/badge/BAIXAR_APK-Release_Candidate-19A463?style=for-the-badge&logo=android&logoColor=white)](https://github.com/gudamatto/pulse-ring-br/actions/runs/50545384660/artifacts/17332124291)

**Build:** `2.7.0-br.1-RC` · **Android:** 8.0 ou superior · **Pacote:** `br.com.pulseringbr.rc`

[Baixar artefato APK (ZIP)](https://github.com/gudamatto/pulse-ring-br/actions/runs/50545384660/artifacts/17332124291) · [Ver execução e validação](https://github.com/gudamatto/pulse-ring-br/actions/runs/50545384660)

</div>

**Instalação**
1. Baixe o artefato `pulse-ring-br-release-candidate-apk`.
2. Extraia o arquivo ZIP.
3. No Android, permita temporariamente a instalação de aplicativos pela fonte usada para abrir o APK.
4. Abra o APK extraído e conclua a instalação.

> **Importante:** este é um Release Candidate compilado para validação, assinado com a chave de depuração do CI. Não é uma publicação estável assinada com a chave definitiva. O identificador da versão RC termina em `.rc`, portanto ela pode coexistir com outra instalação do aplicativo. Este artefato do GitHub Actions expira em **18/01/2027**. Não compartilhe o link como download permanente.

---

## 🇧🇷 Visão geral

O **PULSELOOP-BR** é uma derivação comunitária do [PulseLoop Android](https://github.com/foureight84/PulseLoopAndroid), adaptada e traduzida para português brasileiro, com identidade e distribuição Android próprias.

O objetivo é oferecer uma experiência localizada para conexão e acompanhamento de dados de smart rings, preservando a base técnica e os créditos do projeto de origem.

## ✨ Recursos

- Aplicativo Android nativo desenvolvido com Kotlin e Jetpack Compose.
- Descoberta e conexão de dispositivos por Bluetooth Low Energy (BLE).
- Painel Hoje com métricas e indicadores de saúde disponíveis no dispositivo.
- Exibição de BPM/frequência cardíaca quando fornecida pelo anel.
- Interface e textos adaptados para português brasileiro.
- Integração contínua e geração automatizada de APK pelo GitHub Actions.

A disponibilidade e a precisão das métricas dependem do modelo do anel, firmware, protocolo e permissões concedidas no Android. Recursos ainda precisam de validação em dispositivos reais.

## 📱 Capturas de tela

> A imagem da tela **Hoje** foi atualizada para refletir a ordem atual dos cinco cards: frequência cardíaca mais recente, pressão arterial, oxigênio no sangue, sono e atividade. É um **mockup ilustrativo**, não uma captura real do aplicativo; os valores exibidos são exemplos visuais e não representam medições reais. As demais imagens também são ilustrativas.

<p align="center">
  <img src="screenshots/mockup-hoje.svg" alt="Mockup atualizado da tela Hoje com frequência cardíaca, pressão arterial, oxigênio no sangue, sono e atividade" width="31%" />
  <img src="screenshots/mockup-saude.svg" alt="Mockup ilustrativo de saúde" width="31%" />
  <img src="screenshots/mockup-sono.svg" alt="Mockup ilustrativo de sono" width="31%" />
</p>
<p align="center">
  <img src="screenshots/mockup-atividades.svg" alt="Mockup ilustrativo de atividades" width="31%" />
  <img src="screenshots/mockup-dispositivo.svg" alt="Mockup ilustrativo de dispositivo" width="31%" />
</p>

## 🧩 Identidade e tecnologia

| Campo | Informação |
|---|---|
| Nome | **PULSELOOP-BR** |
| Desenvolvedor / mantenedor | Gustavo Damatto |
| Perfil técnico | DBA · Data Engineer · Arquiteto de Dados |
| Application ID base | `br.com.pulseringbr` |
| Versão base do código | `2.7.0-br.1` |
| versionCode base | `41` |
| Android mínimo | 8.0 (API 26) |
| compileSdk | 36 |
| targetSdk | 35 |
| Linguagem | Kotlin |
| Interface | Jetpack Compose |
| Java | 17 |
| Repositório | [gudamatto/pulse-ring-br](https://github.com/gudamatto/pulse-ring-br) |

### O que foi adaptado

1. Identidade visual e nome da distribuição PULSELOOP-BR.
2. Identificador Android independente para a distribuição.
3. Tradução e ajustes de interface para português brasileiro.
4. Documentação e instruções de compilação localizadas.
5. Ajustes de experiência e recursos complementares, incluindo a reorganização dos cards do painel Hoje e a exibição isolada do BPM mais recente.
6. Workflows próprios de CI e geração de Release Candidate.
7. Preservação dos créditos e avisos de licença do projeto-base.

## 🔬 Compatibilidade

O primeiro dispositivo em investigação é o **ZRSE ZR001**, anunciado no Bluetooth como `AIR`.

Foram observados serviços e características BLE proprietários, incluindo `0x56FF`, `0xFEF5` e `0xFF12`. Esses indícios orientam a investigação do protocolo, mas **não comprovam compatibilidade funcional completa**.

A compatibilidade deve ser validada por modelo e firmware. Não há garantia de que todas as métricas estejam disponíveis em todos os smart rings.

## 🛠️ Compilação

Consulte o guia [BUILD-PT-BR.md](BUILD-PT-BR.md).

Requisitos principais:
- JDK 17.
- Android SDK Platform 36.
- Gradle Wrapper incluído no repositório.

Para compilar localmente:

```bash
./gradlew --no-daemon :app:assembleDebug
```

Para gerar o Release Candidate:

```bash
./gradlew --no-daemon :app:assembleReleaseCandidate
```

## 🔐 Privacidade e saúde

O aplicativo não é um dispositivo médico e não substitui avaliação profissional. Métricas fornecidas por smart rings são estimativas e podem variar conforme hardware, firmware, ajuste e condições de uso. Não utilize os dados como diagnóstico.

A tela Hoje não consulta localização nem exibe dados de temperatura. As métricas apresentadas dependem dos dados efetivamente fornecidos pelo dispositivo conectado.

## 🤝 Créditos e licença

Este projeto deriva do **[PulseLoop Android](https://github.com/foureight84/PulseLoopAndroid)**. Os créditos, avisos e termos de licença do projeto original foram preservados.

- [Licença](LICENSE)
- [Atribuição e histórico de modificações](ATTRIBUTION.md)
- [README original do projeto-base](README.upstream.md)

O PULSELOOP-BR é uma derivação comunitária independente, sem afiliação ou endosso dos mantenedores do PulseLoop.

## 💬 Contribuições

Sugestões, relatos de bugs e informações sobre compatibilidade são bem-vindos pela área de [Issues](https://github.com/gudamatto/pulse-ring-br/issues).

---

<div align="center">

**PULSELOOP-BR 🇧🇷**  
*Tecnologia wearable com uma experiência Android em português.*

</div>
