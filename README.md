# PereiraCIT

PereiraCIT e um mod client-side para Minecraft Fabric 1.21.4. Ele le regras de texturas de itens personalizadas (CIT) dentro dos resource packs e aplica modelos e texturas quando um item atende as condicoes definidas no arquivo `.properties`.

O projeto e um fork modificado de CIT Reborn e aproveita trabalho anterior do CIT Resewn. O modulo principal em `src` implementa o carregador, o registro de tipos e condicoes e a integracao com o recarregamento de recursos. O modulo `defaults` fornece os tipos e condicoes usados normalmente, como itens, armaduras, elytras e brilhos de encantamento.

## Como funciona

1. O Fabric inicia `PereiraCIT`, que registra tipos e condicoes fornecidos por entrypoints do Fabric. Se a Fabric Command API estiver instalada, tambem registra os comandos do mod.
2. Quando o Minecraft recarrega modelos e resource packs, um mixin em `BakedModelManager.reload` chama `ActiveCITs.load`.
3. O carregador descarta os dados CIT anteriores, le propriedades globais `cit.properties` e procura regras `.properties` sob `mcpatcher/cit`, `optifine/cit` e `citresewn/cit` em cada namespace dos packs carregados.
4. `PackParser` transforma cada arquivo em um grupo de propriedades. `CITRegistry` escolhe o tipo (por padrao, `citresewn:item`) e converte as outras propriedades em condicoes registradas.
5. As regras validas sao agrupadas por tipo, recebem a logica de fallback e prioridade por `weight`, e sao entregues aos respectivos tipos. Durante a renderizacao, os mixins e caches consultam as regras para escolher o resultado apropriado.

Regras invalidas sao registradas no log. Regras concorrentes com o mesmo peso geram um aviso e recebem um desempate deterministico por caminho. O cache e atualizado no intervalo configurado.

## Resource packs

Coloque os arquivos CIT em um dos diretorios reconhecidos pelo mod, dentro do namespace do pack. Exemplo:

```text
assets/minecraft/optifine/cit/minha_espada.properties
assets/minecraft/optifine/cit/minha_espada.png
```

Um arquivo `.properties` descreve o tipo, os itens e as condicoes da regra. A sintaxe e as propriedades aceitas dependem do tipo e das condicoes fornecidos pelo PereiraCIT e por outros mods compativeis. Os caminhos `mcpatcher`, `optifine` e `citresewn` sao procurados pelo carregador.

O modulo `defaults` oferece os tipos `item`, `armor`, `elytra` e `enchantment`. Entre as condicoes padrao estao itens, dano, tamanho da pilha, encantamentos e niveis, mao, NBT, componentes e estado inquebravel. O tipo item tambem aceita propriedades de modelo e textura; o tipo enchantment aceita textura, blend, velocidade, rotacao, layer e duracao.

## Configuracao e comandos

O arquivo de configuracao e criado em `config/citreborn.json` dentro da pasta do jogo. Os campos sao:

| Campo | Padrao | Funcao |
| --- | --- | --- |
| `enabled` | `true` | Ativa ou desativa o carregamento CIT. A alteracao requer reiniciar o jogo. |
| `mute_errors` | `false` | Oculta erros de carregamento no log. |
| `mute_warns` | `false` | Oculta avisos de carregamento no log. |
| `cache_ms` | `50` | Intervalo de atualizacao dos caches em milissegundos; `0` desativa o cache. |
| `broken_paths` | `false` | Permite caminhos de recursos fora do padrao; requer reiniciar o jogo. |

Com a Fabric Command API, `/citreborn` mostra o estado do mod. `/citreborn config` abre as configuracoes se as dependencias da tela estiverem instaladas. O Mod Menu tambem pode abrir a tela de configuracao quando disponivel.

## Estrutura do codigo

- `PereiraCIT.java`: inicializacao client-side e logging.
- `cit/`: modelo das regras, condicoes, registro, cache e conjunto atualmente ativo.
- `pack/`: busca de arquivos nos packs, leitura de propriedades e propriedades globais.
- `api/`: entrypoints para registrar tipos, condicoes e descarte de estado.
- `config/`: persistencia e tela de configuracao, alem da compatibilidade com caminhos nao convencionais.
- `mixin/`: integracao com recarregamento de modelos, atlas, chat e carregamento de recursos do Minecraft.
- `src/main/resources`: metadados Fabric, configuracao dos mixins, access widener e traducoes.

## Desenvolvimento

O projeto usa Gradle, Fabric Loom e Java 21. A versao do Minecraft e as dependencias Fabric ficam em `gradle.properties`.

```powershell
.\gradlew.bat build
.\gradlew.bat runClient
```

O JAR principal e criado em `build/libs`. O projeto `defaults` e um subprojeto e seu JAR e incluido na distribuicao principal.

## Creditos e licenca

PereiraCIT deriva do CIT Reborn; os creditos e termos herdados permanecem na licenca do projeto. A manutencao atual e de `pereirajvdev`. A implementacao tambem se baseia em trabalho do CIT Resewn.
