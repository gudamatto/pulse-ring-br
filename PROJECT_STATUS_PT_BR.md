# Pulse Ring BR — status do projeto

## Identidade
- Nome: Pulse Ring BR
- Mantenedor: Damatto
- Contato: Issues do repositório público (a habilitar após publicação)
- Application ID: `br.com.pulseringbr`
- Versão da derivação: `2.7.0-br.1` (versionCode `41`)
- Plataforma: Android

## Base e atribuição
Derivado do PulseLoop Android. A licença original e os créditos foram preservados. Consulte `LICENSE`, `ATTRIBUTION.md` e `README.upstream.md`.

## Personalizações nesta etapa
- Identidade/nome do app e applicationId independentes.
- Versão própria da derivação.
- README, changelog e status em português brasileiro.
- Workflow de compilação Android.
- Configuração do endereço de releases ainda pendente da criação do repositório público definitivo.

## ZRSE ZR001 — evidências observadas
- Nome BLE observado: `AIR`.
- Serviços observados: `0x56FF`, `0xFEF5`, `0xFF12`, `0x180F`, `0x180A`, `0x1812`.
- No serviço `0x56FF`: `0x33F3` (WRITE) e `0x33F4` (NOTIFY).
- Isso não garante compatibilidade funcional total. É necessário conectar ao anel, executar comandos suportados e validar os dados recebidos.
- Temperatura ainda não confirmada; investigar `0xFEF5` e `0xFF12`.

## Próximas etapas
1. Definir o repositório GitHub público e atualizar a configuração de releases.
2. Compilar e instalar APK de teste.
3. Validar conexão, pareamento e notificações BLE no `AIR`.
4. Validar cada métrica com dados reais do anel.
5. Completar a tradução da interface PT-BR.
6. Investigar os serviços proprietários e eventual dado de temperatura.
7. Preparar assinatura e distribuição de releases.

## Limitações
Esta versão é uma preparação de código/documentação. Não afirmar APK validado, compatibilidade total, precisão médica ou leitura de temperatura sem testes reproduzíveis.
