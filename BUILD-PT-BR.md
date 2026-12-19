# Compilar o PULSELOOP-BR

## Requisitos locais

- JDK 17.
- Android SDK com Android SDK Platform 36 e Build Tools compatíveis.
- Conexão com a internet na primeira compilação para baixar Gradle e dependências Maven.

## Gerar APK de depuração

```bash
./gradlew --no-daemon :app:assembleDebug
```

O APK será gerado em:

`app/build/outputs/apk/debug/app-debug.apk`

O build debug utiliza a chave de depuração do Android e é destinado a testes.

## Gerar Release Candidate

```bash
./gradlew --no-daemon :app:assembleReleaseCandidate
```

O Release Candidate é uma compilação não depurável, instalada com o identificador `br.com.pulseringbr.rc` e assinada com a chave debug do ambiente de CI. É destinado à validação antes de uma publicação estável; não equivale a uma versão de produção assinada com a chave definitiva.

## Compilação pelo GitHub Actions

O repositório possui workflows para testes, compilação debug e geração do Release Candidate.

- [Verificar integração contínua](https://github.com/gudamatto/pulse-ring-br/actions/workflows/ci.yml)
- [Ver builds e artefatos](https://github.com/gudamatto/pulse-ring-br/actions)

Na execução concluída, abra **Artifacts** e baixe o artefato correspondente. O README aponta para o Release Candidate mais recente validado em 19/12/2026:

- [Baixar APK (ZIP)](https://github.com/gudamatto/pulse-ring-br/actions/runs/50545384660/artifacts/17332124291)
- [Execução do Release Candidate](https://github.com/gudamatto/pulse-ring-br/actions/runs/50545384660)
- [Execução da CI](https://github.com/gudamatto/pulse-ring-br/actions/runs/50545384675)

O artefato atual tem aproximadamente 33,5 MB e expira em 18/01/2027. Artefatos do Actions têm prazo de retenção e não substituem uma publicação permanente em GitHub Releases.

## Assinatura de produção

A variante `release` exige um keystore e credenciais de assinatura fornecidos por variáveis de ambiente ou por `local.properties` (arquivo não versionado). Nunca envie keystores, senhas ou chaves privadas ao repositório.

## Observações

- APK debug e Release Candidate usam assinatura de depuração.
- Uma versão de produção precisa ser assinada com a chave privada definitiva.
- Para atualizar uma instalação de produção, mantenha a mesma chave de assinatura.
- A tela Hoje não coleta nem exibe temperatura local; não solicita localização para esse recurso.\n- A compatibilidade com cada smart ring deve ser validada em hardware e firmware reais.
