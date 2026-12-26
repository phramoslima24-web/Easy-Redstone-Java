# Easy Redstone Java

Mod original para Minecraft Java + Forge 26.3.

## Estado atual

Este repositório contém a base inicial de desenvolvimento:
- Configuração ForgeGradle 7 e Java 25.
- Bloco inicial **Mesa de Projetos**.
- Traduções em português brasileiro e inglês.
- GitHub Actions para compilar e publicar o JAR como artefato de CI.

A biblioteca planejada de 67 projetos, a interface de catálogo, a pré-visualização e o sistema de construção ainda estão em desenvolvimento. A meta de 67 projetos não representa funcionalidades já implementadas.

## Compilar

O workflow **Build Easy Redstone Java** compila o projeto em cada push, pull request ou execução manual.

Localmente, com Java 25 instalado:
```bash
gradle --no-daemon clean build
```

O JAR será gerado em `build/libs/`.

## Instalar

Quando houver uma compilação funcional, copie o JAR para a pasta `mods` de uma instalação Minecraft 26.3 com Forge 66.1.13.

## Desenvolvimento

Veja [docs/ROADMAP.md](docs/ROADMAP.md).

## Créditos e licença

Projeto independente. Não inclui código, texturas ou esquemas proprietários do add-on Bedrock Easy Redstone.
