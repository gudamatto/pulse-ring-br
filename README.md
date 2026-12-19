![Pulse Ring BR](assets/pulse-ring-br-banner.svg)

<div align="center">

# ⬇️ DOWNLOAD DO PULSE RING BR

### 📲 APK de validação para Android

[![Baixar APK de validação](https://img.shields.io/badge/APK_DEBUG-Build_sucesso-00B86B?style=for-the-badge&logo=android&logoColor=white)](https://github.com/gudamatto/pulse-ring-br/actions/runs/50534975669)

**Versão de desenvolvimento 2.7.0-br.1** · Android 8.0 ou superior

[ Abrir execução do GitHub Actions e baixar o artefato ZIP ](https://github.com/gudamatto/pulse-ring-br/actions/runs/50534975669)

</div>

> **Instalação:** abra a execução acima, entre em Artifacts e baixe `pulse-ring-br-debug-apk`. Extraia o ZIP e instale o APK. Esta é uma compilação **debug para validação**, não uma versão estável de produção. O artefato expira conforme a retenção do GitHub Actions.

> **Versão estável:** a publicação de uma versão estável assinada será feita após configurar e validar a chave de assinatura de produção. Não instale builds debug como atualização de uma versão release: as assinaturas são diferentes.

---


<div align="center">

**Smart rings no Android, com uma experiência em português brasileiro.**

[![Android](https://img.shields.io/badge/Android-26%2B-00B86B?logo=android&logoColor=white)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-00A85A?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Status](https://img.shields.io/badge/status-em%20desenvolvimento-168A50)](https://github.com/gudamatto/pulse-ring-br)

[Visão geral](#-visão-geral) • [Download APK](#-download-e-instalação-apk) • [Capturas de tela](#-capturas-de-tela) • [Recursos](#-recursos) • [Compilação](#-compilação) • [Compatibilidade](#-compatibilidade) • [Créditos](#-créditos)

</div>

---

## 🇧🇷 Visão geral

O **Pulse Ring BR** é uma derivação comunitária do [PulseLoop Android](https://github.com/foureight84/PulseLoopAndroid), com identidade própria e foco na localização da experiência para o público brasileiro.

O projeto reúne recursos Android para conexão e acompanhamento de dados de smart rings. A tradução, os ajustes desta derivação e a compatibilidade com modelos específicos continuam em desenvolvimento e validação.

> **Transparência:** as imagens abaixo são capturas presentes no projeto. Elas ilustram telas da aplicação, mas não representam garantia de que todos os recursos estejam funcionais em todos os anéis.

## 📱 Capturas de tela

> **Mockups ilustrativos:** as imagens abaixo foram criadas para apresentar a proposta visual do PULSELOOP-BR. Não são capturas de telas reais do aplicativo nem comprovam a disponibilidade das métricas ou a compatibilidade com dispositivos.

<p align="center">
  <img src="screenshots/mockup-hoje.svg" alt="Mockup ilustrativo da tela Hoje do Pulse Ring BR" width="31%" />
  <img src="screenshots/mockup-saude.svg" alt="Mockup ilustrativo de sinais vitais" width="31%" />
  <img src="screenshots/mockup-sono.svg" alt="Mockup ilustrativo de análise do sono" width="31%" />
</p>

<p align="center">
  <img src="screenshots/mockup-atividades.svg" alt="Mockup ilustrativo de atividades físicas" width="31%" />
  <img src="screenshots/mockup-dispositivo.svg" alt="Mockup ilustrativo de conexão com smart ring" width="31%" />
</p>


## ✨ Recursos do projeto

- Estrutura Android nativa baseada em Kotlin.
- Fluxo de descoberta e conexão Bluetooth Low Energy (BLE).
- Telas para acompanhamento de métricas e informações do smart ring.
- Base de código e documentação em processo de adaptação para português brasileiro.
- Pipeline de integração contínua para validar a compilação Android.

A disponibilidade de cada métrica depende do dispositivo, firmware e protocolo BLE utilizado.

## 🧩 Identidade desta derivação

| Campo | Informação |
|---|---|
| Aplicativo | **Pulse Ring BR** |
| Mantenedor | Damatto |
| Pacote Android | `br.com.pulseringbr` |
| Versão da derivação | `2.7.0-br.1` |
| versionCode | `41` |
| Plataforma | Android |
| Idioma | Português do Brasil — adaptação em andamento |
| Repositório | [github.com/gudamatto/pulse-ring-br](https://github.com/gudamatto/pulse-ring-br) |

### O que foi adaptado

1. Identidade visual e nome da distribuição.
2. Identificador Android independente: `br.com.pulseringbr`.
3. Versionamento próprio para esta derivação.
4. README e documentação contextualizados para português brasileiro.
5. Workflow dedicado à compilação de APK de depuração.
6. Preservação dos créditos e avisos de licença do projeto de origem.

## 🔬 Compatibilidade

O primeiro dispositivo em investigação é o **ZRSE ZR001**, anunciado no Bluetooth como `AIR`.

Durante a inspeção BLE foram observados serviços e características proprietários, incluindo `0x56FF`, `0xFEF5` e `0xFF12`. Esses indícios ajudam a orientar a investigação do protocolo, mas **não comprovam compatibilidade funcional completa**.

A leitura de temperatura e o funcionamento de todas as métricas ainda não estão confirmados. A compatibilidade deve ser validada por modelo e firmware.

## 🛠️ Compilação

Consulte o guia [BUILD-PT-BR.md](BUILD-PT-BR.md).

O repositório contém workflows do GitHub Actions para integração contínua e geração de APK de depuração. A existência do workflow não significa que cada build já tenha sido concluído com sucesso.

## 🔐 Privacidade e saúde

O Pulse Ring BR não é um dispositivo médico e não substitui avaliação profissional. Métricas de smart rings são estimativas e podem variar conforme hardware, firmware, ajuste no dedo e condições de uso. Não utilize os dados do aplicativo como diagnóstico.

## 🤝 Créditos e licença

Este projeto deriva do **[PulseLoop Android](https://github.com/foureight84/PulseLoopAndroid)**. Os créditos, avisos e termos de licença do projeto original foram preservados no repositório.

- [Licença](LICENSE)
- [Atribuição e histórico de modificações](ATTRIBUTION.md)
- [README original do projeto-base](README.upstream.md)

O Pulse Ring BR é uma derivação comunitária independente, sem afiliação ou endosso dos mantenedores do PulseLoop.

## 💬 Contribuições

Sugestões, relatos de bugs e informações sobre compatibilidade são bem-vindos pela área de [Issues](https://github.com/gudamatto/pulse-ring-br/issues).

---

<div align="center">

**Pulse Ring BR 🇧🇷**  
*Uma iniciativa comunitária para aproximar smart rings da experiência Android em português.*

</div>
