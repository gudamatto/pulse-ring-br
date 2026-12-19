# Pulse Ring BR 🇧🇷

<p align="center">
  <img src="assets/pulse-ring-br-banner.svg" alt="Pulse Ring BR — monitoramento de saúde e bem-estar" width="100%" />
</p>

**Aplicativo Android comunitário para smart rings**, derivado do projeto aberto [PulseLoop Android](https://github.com/foureight84/PulseLoopAndroid). Esta distribuição identifica a tradução/documentação brasileira e as adaptações específicas desta derivação.

> **Estado do projeto:** derivação em desenvolvimento. O nome, o identificador Android e os metadados foram personalizados. A tradução integral da interface e a compatibilidade com o ZRSE ZR001 ainda precisam ser verificadas e concluídas.

## Identidade desta derivação

- **Nome:** Pulse Ring BR
- **Mantenedor:** Damatto
- **Contato:** canal de Issues do repositório (a habilitar após publicação). Nenhum e-mail pessoal foi incluído.
- **Pacote Android:** `br.com.pulseringbr`
- **Versão desta derivação:** `2.7.0-br.1` (versionCode `41`)
- **Idioma/documentação:** Português do Brasil (tradução e adaptação em andamento)
- **Plataforma:** Android
- **Dispositivo inicial de validação:** ZRSE ZR001, anunciado no Bluetooth como `AIR`

## Alterações desta derivação

1. Identidade do aplicativo alterada para **Pulse Ring BR**.
2. `applicationId` independente: `br.com.pulseringbr`.
3. Numeração inicial da derivação: `2.7.0-br.1` / `41`.
4. Documentação de projeto e status adaptada para português brasileiro.
5. Workflow de compilação Android incluído em `.github/workflows/pulse-ring-br-apk.yml`.
6. Configuração do repositório de atualização automática deixada sem valor até que o endereço público definitivo seja definido.
7. Preservados os créditos e a licença do projeto de origem.

## Compatibilidade BLE em investigação

No ZRSE ZR001, o nRF Connect mostrou o dispositivo `AIR` e os serviços `0x56FF`, `0xFEF5`, `0xFF12`, além de `0x180F`, `0x180A` e `0x1812`. No serviço `0x56FF`, foram observadas as características `0x33F3` (WRITE) e `0x33F4` (NOTIFY). Isso é evidência de estrutura BLE compatível com a família de protocolo investigada, mas **não comprova que todas as métricas ou funções do anel funcionarão**.

A leitura de temperatura não está confirmada. Os serviços proprietários `0xFEF5` e `0xFF12` ainda precisam ser investigados.

## Compilação

Consulte [BUILD-PT-BR.md](BUILD-PT-BR.md). O workflow de CI gera APK de depuração; uma compilação concluída deve ser validada antes de ser distribuída.

## Privacidade e saúde

Este aplicativo não é um dispositivo médico e não substitui avaliação profissional. Métricas de smart rings podem ser estimativas e variam conforme hardware, firmware e condições de uso. Não trate leituras como diagnóstico.

## Créditos, licença e atribuição

Este trabalho deriva do **PulseLoop Android**, de seus respectivos autores e contribuidores. A licença e os avisos de atribuição originais foram preservados no arquivo [`LICENSE`](LICENSE). O README original foi mantido em [`README.upstream.md`](README.upstream.md).

O Pulse Ring BR é uma derivação comunitária independente e **não é afiliado nem endossado** pelos mantenedores do PulseLoop. Consulte [`ATTRIBUTION.md`](ATTRIBUTION.md) para o registro de modificações e atribuição.
