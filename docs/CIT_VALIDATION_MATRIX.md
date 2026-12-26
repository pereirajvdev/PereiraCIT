# Matriz de validação CIT — pack Ody Pereira

A matriz cobre as formas de regra presentes no inventário e oferece casos para a validação final no cliente. Unit tests sem registry/world não afirmam que Minecraft desenhou a textura.

| Família/configuração real | Positivo esperado | Negativo esperado | Seleção/renderer esperado | Estado validado |
|---|---|---|---|---|
| Maçãs: `items=enchanted_golden_apple`, `stackSize` em 1, 2, 3, 4–7, 8–15, 16–31, 32–64 | Maçã dourada encantada com count dentro da faixa | Count fora da faixa ou item diferente | Regra de maior peso/caminho aplicada ao modelo do item | Parse/código existentes; matriz runtime pendente |
| Espadas/machados: `matchItems` com diamond/netherite e `nbt.display.Name=ipattern:NN` | Nome termina/combina com padrão Ody apropriado (ex. `01`) | Nome diferente ou item de outra família | textura do arquivo `.properties` | Matcher NBT e seleção existentes; teste matcher unitário adicionado |
| Totens: `matchItems=totem_of_undying`, `ipattern:<nome>` | Nome corresponde (Allay, loli etc.) | Nome diferente | PNG relacionado; `Allay` falha por PNG ausente | Condição existente; dependência Allay ausente |
| Livros: `enchanted_book`, `enchantmentIDs=<id>`, stack 1 | Livro contém ID da regra | Livro sem ID ou item não é enchanted book | `tile=book_enchanted_<id>` | `EnchantmentHelper` consulta componente de encantamento escolhido por tipo de item; runtime pendente |
| Alias numérico legado `enchantmentIDs=19` | Enchantment moderno knockback presente | Outro encantamento/ID legado desconhecido | Mesma seleção por ID que a forma `minecraft:knockback` | Conversão de ID numérico implementada e unit testada |
| Espadas knockback: item + `enchantmentIDs=minecraft:knockback`, `enchantmentLevels=2` | Knockback II na espada alvo | Knockback I/III ou ausência do ID | textura subitem selecionada no modelo | Parse, componente e nível em código; runtime pendente |
| Armaduras nomeadas: item, `nbt.display.Name=00N`, `texture.<material>_layer_<n>` | Peça correta e nome da regra | Mesmo nome em material/slot não listado | textura de layer passada ao `EquipmentRenderer` | Resolver corrigido; testes de chave de layer adicionados |
| Armaduras por desgaste: `damage=0%-49%`, `20%-59%`, `60%-79%`, `80%-100%` | Dano relativo cai na faixa | Dano acima/abaixo da faixa | textura correspondente à faixa | Condição implementada; unidade/renderer em jogo pendentes |
| Oito variantes de armadura (`ody1`…`ody9`, lider, p5 etc.) | Nome, item e regra específica coincidem | Nome com outro sufixo ou peça/material incompatível | maior peso primeiro; empate usa caminho e pack | Seleção determinística por peso; diagnóstico de empate adicionado |
| NBT de encantamento: `nbt.Enchantments.1.id/lvl` | A lista NBT realmente contém o segundo elemento com ID/nível esperado | Primeiro elemento, índice ausente ou ID diferente | regra CIT selecionada só se caminho posicional corresponder | semântica posicional testada em NBT sintético; conversão de componentes não garante posição original |

## Conflitos

As listas item/armadura mantêm ordem de peso decrescente e caminho/pack como desempate. Agora, se duas regras realmente corresponderem ao mesmo stack com o mesmo peso, o mod emite um aviso uma vez por par e reload, mantendo a regra que a ordenação já prioriza. Regras com pesos diferentes não geram aviso de empate.

## Diagnósticos existentes/limites

- `.properties` inválido, tipo desconhecido, condição malformada ou textura não resolvida: log contextual inclui arquivo e linha quando disponível; o parser segue com demais arquivos.
- ID de item fora do registry: `ConditionItems` avisa e a condição não corresponde.
- Condição desconhecida: `CITRegistry` avisa e insere condição sempre falsa, evitando ativação acidental.
- Componente inexistente: erro de parse contextual; só a regra atual é rejeitada.
- Regra que nunca corresponde: não há diagnóstico geral, porque saber isso exige observar contextos de jogo representativos. Não é inferido do carregamento.
- Conflito: agora logado apenas quando duas regras empatadas são efetivamente verdadeiras para o mesmo stack.

## Como validar no cliente Minecraft 1.21.4

1. Instale Fabric Loader 0.16.10 e Fabric API 0.119.4+1.21.4.
2. Copie `build/libs/PereiraCIT-0.6.0.jar` para `mods`; o jar inclui o submódulo `defaults` pelo `include project` configurado.
3. Coloque `§6§lODY Pereira.zip` na pasta `resourcepacks` da instância, ative o pack e recarregue recursos.
4. Leia `logs/latest.log` e filtre por `PereiraCIT`, `CIT`, `Could not resolve texture` e `Unknown condition`. O arquivo Allay com PNG ausente deve ser diagnosticado, sem impedir as outras regras.
5. Teste itens nomeados do pack, livros encantados, apples em cada faixa de quantidade, e cada material/slot de armadura. Compare um nome/encantamento/count dentro da regra com outro fora dela.
6. Para validar armadura, inspecione jogador e armor stand; o teste unitário de resolução de ID de layer não substitui renderização do equipamento.
7. Registre capturas e os trechos de log por caso na matriz [`CIT_VALIDATION_MATRIX.md`](CIT_VALIDATION_MATRIX.md). Não marque recurso como renderizado até confirmar visualmente no cliente.

O ZIP tem `pack_format: 8`, anterior ao formato esperado na 1.21.4. Se o cliente mostrar aviso de formato antigo, isso é independente do parser CIT; não alterei o pack original.
