# Relatório de testes de compatibilidade

## Pack base

Arquivo auditado: `§6§lODY Pereira.zip` informado pelo usuário. Manifesto integral em `ODY_PEREIRA_PACK_INVENTORY.json`.

| Etapa | Resultado | Evidência |
|---|---|---|
| Arquivos listados | Passou | 3.391 arquivos (112 diretórios não contam como arquivos) |
| `.properties` lidos e registrados | Passou | 283 arquivos; 197 chaves literais únicas documentadas |
| `.mcmeta` parseado como JSON | Passou | 87 arquivos |
| JSON parseado | Passou | 11 arquivos, incluindo 10 modelos e `pack.mcmeta` |
| PNG contabilizados | Passou | 3.003 entradas |
| Chaves com linha documental própria | Passou | Teste automatizado confere todas as 197 chaves |
| Regras CIT avaliadas no Minecraft | Não executado | Requer inicialização do cliente e resource pack ativo |
| Textura selecionada/renderizada | Não executado | Requer verificação visual no Minecraft 1.21.4 |

## Recursos e estado real

- **CIT de item:** estruturas de tipo, condição, peso, assets e substituição de modelo/textura existem no módulo `defaults`. A leitura estática do ZIP não prova seleção ou desenho em jogo.
- **CIT de armadura:** integração de armadura e resolução de camadas existe. Os nomes de camada específicos deste pack precisam de teste visual no cliente.
- **NBT/nomes:** existe leitor compatível com NBT/components legados e condições de nome por padrão. O teste no jogo com os itens nomeados do pack está pendente.
- **Encantamentos:** há condições de IDs e níveis; regras de livros estão presentes no pack. Avaliação em runtime pendente.
- **Durabilidade e pilha:** condições existem no código; avaliação em runtime pendente.
- **Animações:** metadados JSON foram parseados e são formatos vanilla; reprodução pelo pipeline em jogo não foi medida.
- **CTM:** 51 regras foram encontradas; não foi encontrado engine CTM no projeto. Arquivo reconhecido pela auditoria, mas sem renderização implementada.
- **Emissivos:** regra `_e` encontrada; não foi encontrado passe emissivo no projeto.
- **Céu customizado:** nove regras encontradas; não foi encontrada integração de renderização do céu.
- **Fontes:** métricas MCPatcher foram enumeradas; não foi encontrada ponte com o provedor de fontes moderno.

## Testes automatizados executados

`python -m unittest discover -s tests -v` — 5 testes passaram. Eles verificam integridade e cobertura do manifesto/documentação. Não são testes de renderização nem testes de integração Minecraft.

`./gradlew build --no-daemon` — BUILD SUCCESSFUL em Fabric Loom 1.15.5, compilando os módulos principal e `defaults` para Minecraft 1.21.4. Os testes Java do Gradle não existem neste repositório (`test NO-SOURCE`).


- Dependências explícitas de imagens auditadas: 224/226 presentes; faltam `allay.png` e `starfield02.png`, detalhadas em `OPTIFINE_COMPATIBILITY.md` e no manifesto. Não houve substituição presumida.

## Etapa 2 — CIT 1.21.4

- JUnit 5 no subprojeto `defaults`: 4 testes passaram, 0 falhas. Cobrem padrão de nome NBT com caso positivo/negativo, caminho posicional `Enchantments.1.id`, mapeamento do ID legado 19 para knockback e resolução de chaves exatas de textura de layer de armadura.
- Auditoria de arquivo: 6 testes Python passaram novamente.
- `./gradlew :defaults:test build --no-daemon`: BUILD SUCCESSFUL. O módulo principal ainda reporta `test NO-SOURCE`; os quatro testes Java estão em `defaults`.
- Nenhum teste executa o pipeline de resource reload real nem renderização visual. Instalação no cliente e validação por screenshot continuam pendentes.
- Regras do pack: 219 propriedades CIT, sendo 115 de item e 104 de armadura. O manifesto preserva as configurações uma a uma; a matriz agrupa apenas os padrões repetidos e inclui amostras positivas/negativas.
- Foi corrigida a resolução da chave de layer de armadura OptiFine, adicionada conversão de ID numérico legado de encantamento e detecção em runtime de empates reais de peso.
- NBT de nome moderno se projeta como string simples. NBT posicional de encantamento permanece posicional; um mapa de componentes modernos não garante a mesma ordem da lista antiga. A conversão implementada expõe a ordem de iteração do componente, mas não prova equivalência para regras por índice.
- Erros de parse/assets/componentes e IDs de item têm contexto por arquivo nos logs existentes. Regras que nunca correspondem sem contexto de jogo representativo não são declaradas mortas automaticamente.
