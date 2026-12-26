# Compatibilidade OptiFine — auditoria do pack Ody Pereira

Pack auditado: `§6§lODY Pereira.zip` (3391 entradas; 283 propriedades; 87 mcmeta; 11 JSON). Inventário integral: [`ODY_PEREIRA_PACK_INVENTORY.json`](ODY_PEREIRA_PACK_INVENTORY.json).

A base é Fabric Loader 0.16.10, Fabric API 0.119.4+1.21.4, Minecraft 1.21.4, Yarn build 8 e Java 21. O módulo `defaults` já fornece CIT item/armor/elytra/enchantment e condições de NBT/components, damage, stack size e encantamentos. A tabela diferencia presença de interpretação/execução: nenhum teste visual dentro do cliente foi realizado nesta auditoria.

## Propriedades encontradas

| Propriedade | Categoria | Finalidade | Encontrada no pack | Implementada | Testada |
|---|---|---|---|---|---|
| `axis` | Custom Sky | Eixo de rotação da camada de céu. Valores observados: `0.0 -0.1 0.0` (6x). | Sim | Parcial / ver notas | Não |
| `blend` | Custom Sky | Modo de composição da camada/cor. Valores observados: `add` (7x); `screen` (1x); `burn` (1x). | Sim | Parcial / ver notas | Não |
| `damage` | CIT | Intervalo de dano atual ou percentual da durabilidade máxima. Valores observados: `0%-49%` (16x); `80%-100%` (12x); `60%-100%` (8x); `20%-100%` (8x); `60%-79%` (4x); `20%-59%` (4x). | Sim | Parcial / ver notas | Não |
| `enchantmentIDs` | CIT | IDs de encantamentos que devem existir no item. Valores observados: `minecraft:knockback` (2x); `aqua_affinity` (1x); `bane_of_arthropods` (1x); `blast_protection` (1x); `curse_of_binding` (1x); `curse_of_vanishing` (1x); `depth_strider` (1x); `efficiency` (1x); `feather_falling` (1x); `fire_aspect` (1x); `fire_protection` (1x); `flame` (1x); `fortune` (1x); `frost_walker` (1x); `infinity` (1x); `knockback` (1x); `looting` (1x); `luck_of_the_sea` (1x); `lure` (1x); `mending` (1x); `power` (1x); `projectile_protection` (1x); `protection` (1x); `punch` (1x); `respiration` (1x); `sharpness` (1x); `silk_touch` (1x); `smite` (1x); `sweeping_edge` (1x); `thorns` (1x); `unbreaking` (1x). | Sim | Parcial / ver notas | Unit: alias numérico; runtime pendente |
| `enchantmentLevels` | CIT | Níveis elegíveis para encantamentos correspondentes. Valores observados: `2` (2x). | Sim | Parcial / ver notas | Não |
| `endFadeIn` | Custom Sky | Horário em que termina o fade de entrada. Valores observados: `19:00` (2x); `18:00` (1x); `5:10` (1x); `6:00` (1x); `20:00` (1x); `18:30` (1x); `5:00` (1x); `5:27` (1x). | Sim | Parcial / ver notas | Não |
| `endFadeOut` | Custom Sky | Horário em que termina o fade de saída. Valores observados: `19:20` (2x); `6:05` (1x); `18:00` (1x); `5:40` (1x); `4:30` (1x); `5:25` (1x); `5:50` (1x); `19:11` (1x). | Sim | Parcial / ver notas | Não |
| `faces` | CTM | Faces do bloco nas quais aplicar CTM. Valores observados: `sides` (18x). | Sim | Parcial / ver notas | Não |
| `items` | CIT | Lista de itens que podem corresponder; aceita IDs separados por |. Valores observados: `enchanted_golden_apple` (7x); `netherite_boots` (2x); `netherite_leggings` (2x); `netherite_helmet` (2x); `netherite_chestplate` (2x); `minecraft:diamond_sword` (1x); `minecraft:netherite_sword` (1x). | Sim | Parcial / ver notas | Não |
| `matchBlocks` | CTM | Blocos elegíveis para a regra CTM. Valores observados: `glass` (1x); `glass_pane` (1x); `black_stained_glass` (1x); `black_stained_glass_pane` (1x); `blue_stained_glass` (1x); `blue_stained_glass_pane` (1x); `brown_stained_glass` (1x); `brown_stained_glass_pane` (1x); `cyan_stained_glass` (1x); `cyan_stained_glass_pane` (1x); `gray_stained_glass` (1x); `gray_stained_glass_pane` (1x); `green_stained_glass` (1x); `green_stained_glass_pane` (1x); `light_blue_stained_glass` (1x); `light_blue_stained_glass_pane` (1x); `lime_stained_glass` (1x); `lime_stained_glass_pane` (1x); `magenta_stained_glass` (1x); `magenta_stained_glass_pane` (1x); `orange_stained_glass` (1x); `orange_stained_glass_pane` (1x); `pink_stained_glass` (1x); `pink_stained_glass_pane` (1x); `purple_stained_glass` (1x); `purple_stained_glass_pane` (1x); `red_stained_glass` (1x); `red_stained_glass_pane` (1x); `light_gray_stained_glass` (1x); `light_gray_stained_glass_pane` (1x); `white_stained_glass` (1x); `white_stained_glass_pane` (1x); `yellow_stained_glass` (1x); `yellow_stained_glass_pane` (1x); `tinted_glass` (1x). | Sim | Parcial / ver notas | Não |
| `matchItems` | CIT | Lista de itens que podem corresponder; aceita IDs separados por |. Valores observados: `enchanted_book` (30x); `netherite_boots` (14x); `netherite_leggings` (14x); `netherite_helmet` (14x); `netherite_chestplate` (14x); `diamond_boots` (12x); `diamond_chestplate` (12x); `diamond_helmet` (12x); `diamond_leggings` (12x); `diamond_boots | netherite_boots` (12x); `diamond_chestplate | netherite_chestplate` (12x); `diamond_helmet | netherite_helmet` (12x); `diamond_leggings | netherite_leggings` (12x); `diamond_sword | netherite_sword` (8x); `totem_of_undying` (8x); `diamond_axe | netherite_axe` (4x). | Sim | Parcial / ver notas | Não |
| `method` | CTM | Algoritmo CTM a usar para escolher tiles. Valores observados: `ctm` (51x). | Sim | Parcial / ver notas | Não |
| `nbt.Enchantments.1.id` | CIT / NBT | Condição sobre o caminho NBT legado indicado na chave; o valor pode usar igualdade ou padrões regex/ipattern. Valores observados: `minecraft:protection` (4x). | Sim | Parcial / ver notas | Unit: caminho posicional |
| `nbt.Enchantments.1.lvl` | CIT / NBT | Condição sobre o caminho NBT legado indicado na chave; o valor pode usar igualdade ou padrões regex/ipattern. Valores observados: `5` (4x). | Sim | Parcial / ver notas | Não |
| `nbt.Enchantments.2.id` | CIT / NBT | Condição sobre o caminho NBT legado indicado na chave; o valor pode usar igualdade ou padrões regex/ipattern. Valores observados: `minecraft:protection` (2x). | Sim | Parcial / ver notas | Não |
| `nbt.Enchantments.2.lvl` | CIT / NBT | Condição sobre o caminho NBT legado indicado na chave; o valor pode usar igualdade ou padrões regex/ipattern. Valores observados: `5` (2x). | Sim | Parcial / ver notas | Não |
| `nbt.Enchantments.3.id` | CIT / NBT | Condição sobre o caminho NBT legado indicado na chave; o valor pode usar igualdade ou padrões regex/ipattern. Valores observados: `minecraft:protection` (2x). | Sim | Parcial / ver notas | Não |
| `nbt.Enchantments.3.lvl` | CIT / NBT | Condição sobre o caminho NBT legado indicado na chave; o valor pode usar igualdade ou padrões regex/ipattern. Valores observados: `5` (2x). | Sim | Parcial / ver notas | Não |
| `nbt.display.Name` | CIT / NBT | Condição sobre o caminho NBT legado indicado na chave; o valor pode usar igualdade ou padrões regex/ipattern. Valores observados: `002` (12x); `003` (12x); `004` (12x); `005` (12x); `006` (12x); `007` (12x); `008` (12x); `009` (12x); `call` (12x); `001` (8x); `ipattern:02` (2x); `ipattern:03` (2x); `ipattern:04` (2x); `ipattern:05` (2x); `ipattern:allay` (2x); `ipattern:01` (1x); `ipattern:06` (1x); `ipattern:07` (1x); `ipattern:08` (1x); `ipattern:anime` (1x); `ipattern:loli` (1x); `ipattern:lolita` (1x); `ipattern:oni` (1x); `ipattern:careca` (1x); `ipattern:uno` (1x). | Sim | Parcial / ver notas | Unit: matcher de nome |
| `rotate` | Custom Sky | Ativa rotação da camada de céu. Valores observados: `true` (9x). | Sim | Parcial / ver notas | Não |
| `screen.loading` | Cores OptiFine | Cor de fundo da tela de carregamento em hexadecimal RGB. Valores observados: `000000` (1x). | Sim | Parcial / ver notas | Não |
| `screen.loading.bar` | Cores OptiFine | Cor da barra de carregamento. Valores observados: `000000` (1x). | Sim | Parcial / ver notas | Não |
| `screen.loading.progress` | Cores OptiFine | Cor do progresso de carregamento. Valores observados: `ffffff` (1x). | Sim | Parcial / ver notas | Não |
| `source` | Custom Sky | Imagem de céu customizado usada pela camada. Valores observados: `./orange_clouds.png` (2x); `./sunflare.png` (2x); `./day_clouds.png` (1x); `./starfield.png` (1x); `./starfield02.png` (1x); `./night_clouds.png` (1x); `./rain_clouds.png` (1x). | Sim | Parcial / ver notas | Não |
| `stackSize` | CIT | Intervalo inclusivo de tamanho da pilha. Valores observados: `1` (30x); `1-1` (1x); `16-31` (1x); `2-2` (1x); `3-3` (1x); `32-64` (1x); `4-7` (1x); `8-15` (1x). | Sim | Parcial / ver notas | Não |
| `startFadeIn` | Custom Sky | Horário em que começa o fade de entrada do céu. Valores observados: `17:30` (1x); `4:45` (1x); `5:30` (1x); `18:30` (1x); `19:50` (1x); `18:45` (1x); `17:50` (1x); `4:40` (1x); `5:07` (1x). | Sim | Parcial / ver notas | Não |
| `startFadeOut` | Custom Sky | Horário em que começa o fade de saída. Valores observados: `19:00` (1x); `5:20` (1x); `17:40` (1x). | Sim | Parcial / ver notas | Não |
| `suffix.emissive` | Emissivo | Sufixo usado para encontrar textura emissiva pareada. Valores observados: `_e` (1x). | Sim | Parcial / ver notas | Não |
| `texture` | OptiFine / outra | Caminho da textura substituta relativo ao arquivo de propriedades. Valores observados: `02.png` (2x); `03.png` (2x); `04.png` (2x); `05.png` (2x); `gapple1.png` (1x); `gapple16.png` (1x); `gapple2.png` (1x); `gapple3.png` (1x); `gapple32.png` (1x); `gapple4.png` (1x); `gapple8.png` (1x); `aliado_boots.png` (1x); `aliado_leggings.png` (1x); `aliado_helmet.png` (1x); `aliado_chestplate.png` (1x); `ody_boots.png` (1x); `ody_chestplate.png` (1x); `ody_helmet.png` (1x); `ody_leggings.png` (1x); `3_boots.png` (1x); `3_chestplate.png` (1x); `3_helmet.png` (1x); `3_leggings.png` (1x); `azul_boots.png` (1x); `azul_chestplate.png` (1x); `azul_helmet.png` (1x); `azul_leggings.png` (1x); `vermelho_boots.png` (1x); `vermelho_chestplate.png` (1x); `vermelho_helmet.png` (1x); `vermelho_leggings.png` (1x); `verde_neon_boots.png` (1x); `verde_neon_chestplate.png` (1x); `verde_neon_helmet.png` (1x); `verde_neon_leggings.png` (1x); `vermelho_preto_boots.png` (1x); `vermelho_preto_chestplate.png` (1x); `vermelho_preto_helmet.png` (1x); `vermelho_preto_leggings.png` (1x); `rosa_claro_boots.png` (1x); `rosa_claro_chestplate.png` (1x); `rosa_claro_helmet.png` (1x); `rosa_claro_leggings.png` (1x); `rosa_escuro_boots.png` (1x); `rosa_escuro_chestplate.png` (1x); `rosa_escuro_helmet.png` (1x); `rosa_escuro_leggings.png` (1x); `call_boots.png` (1x); `call_chestplate.png` (1x); `call_helmet.png` (1x); `call_leggings.png` (1x); `super_boots` (1x); `super_leggings.png` (1x); `super_helmet.png` (1x); `super_chestplate.png` (1x); `a1.png` (1x); `06.png` (1x); `07.png` (1x); `08.png` (1x); `allay.png` (1x); `anima.png` (1x); `loli.png` (1x); `lolita.png` (1x); `ody.png` (1x); `rafitalia.png` (1x); `tonycareca.exe.png` (1x); `uno.png` (1x). | Sim | Parcial / ver notas | Não |
| `texture.diamond_layer_1` | CIT | Textura associada ao nome de camada/variante do sufixo (armadura ou modelo CIT). Valores observados: `ody_layer_1.png` (4x); `3_layer_1.png` (4x); `azul_layer_1.png` (4x); `vermelho_layer_1.png` (4x); `verde_neon_layer_1.png` (4x); `vermelho_preto_layer_1.png` (4x); `rosa_claro_layer_1.png` (4x); `rosa_escuro_layer_1.png` (4x); `call_layer_1.png` (4x). | Sim | Parcial / ver notas | Unit: chave de layer |
| `texture.diamond_layer_2` | CIT | Textura associada ao nome de camada/variante do sufixo (armadura ou modelo CIT). Valores observados: `ody_layer_2.png` (4x); `3_layer_2.png` (4x); `azul_layer_2.png` (4x); `vermelho_layer_2.png` (4x); `verde_neon_layer_2.png` (4x); `vermelho_preto_layer_2.png` (4x); `rosa_claro_layer_2.png` (4x); `rosa_escuro_layer_2.png` (4x); `call_layer_2.png` (4x). | Sim | Parcial / ver notas | Não |
| `texture.diamond_sword.png` | CIT | Textura associada ao nome de camada/variante do sufixo (armadura ou modelo CIT). Valores observados: `kb_sword_2.png` (1x); `kb_sword_neth_2.png` (1x). | Sim | Parcial / ver notas | Não |
| `texture.netherite_layer_1` | CIT | Textura associada ao nome de camada/variante do sufixo (armadura ou modelo CIT). Valores observados: `ody_layer_1.png` (4x); `3_layer_1.png` (4x); `azul_layer_1.png` (4x); `vermelho_layer_1.png` (4x); `verde_neon_layer_1.png` (4x); `vermelho_preto_layer_1.png` (4x); `rosa_claro_layer_1.png` (4x); `rosa_escuro_layer_1.png` (4x); `call_layer_1.png` (4x). | Sim | Parcial / ver notas | Não |
| `texture.netherite_layer_2` | CIT | Textura associada ao nome de camada/variante do sufixo (armadura ou modelo CIT). Valores observados: `ody_layer_2.png` (4x); `3_layer_2.png` (4x); `azul_layer_2.png` (4x); `vermelho_layer_2.png` (4x); `verde_neon_layer_2.png` (4x); `vermelho_preto_layer_2.png` (4x); `rosa_claro_layer_2.png` (4x); `rosa_escuro_layer_2.png` (4x); `call_layer_2.png` (4x). | Sim | Parcial / ver notas | Unit: chave de layer |
| `tile` | CIT | Tile/índice nomeado da textura usada pelo tipo CIT ou CTM. Valores observados: `armor_layer1` (9x); `netherite_layer_1` (9x); `amarelo.png` (4x); `verde.png` (4x); `vermelho.png` (4x); `armor_layer2` (3x); `netherite_layer_2` (3x); `supernetherite_layer_1` (3x); `aliadonetherite_layer_1` (2x); `aliadonetherite_layer_2` (1x); `aliadonetherite_layer_1.png` (1x); `supernetherite_layer_2` (1x); `book_enchanted_aqua_affinity` (1x); `book_enchanted_bane_of_arthropods` (1x); `book_enchanted_blast_protection` (1x); `book_enchanted_curse_of_binding` (1x); `book_enchanted_curse_of_vanishing` (1x); `book_enchanted_depth_strider` (1x); `book_enchanted_efficiency` (1x); `book_enchanted_feather_falling` (1x); `book_enchanted_fire_aspect` (1x); `book_enchanted_fire_protection` (1x); `book_enchanted_flame` (1x); `book_enchanted_fortune` (1x); `book_enchanted_frost_walker` (1x); `book_enchanted_infinity` (1x); `book_enchanted_knockback` (1x); `book_enchanted_looting` (1x); `book_enchanted_luck_of_the_sea` (1x); `book_enchanted_lure` (1x); `book_enchanted_mending` (1x); `book_enchanted_power` (1x); `book_enchanted_projectile_protection` (1x); `book_enchanted_protection` (1x); `book_enchanted_punch` (1x); `book_enchanted_respiration` (1x); `book_enchanted_sharpness` (1x); `book_enchanted_silk_touch` (1x); `book_enchanted_smite` (1x); `book_enchanted_sweeping_edge` (1x); `book_enchanted_thorns` (1x); `book_enchanted_unbreaking` (1x). | Sim | Parcial / ver notas | Não |
| `tiles` | CIT | Lista ou intervalo de tiles oferecidos à regra. Valores observados: `0-46` (51x). | Sim | Parcial / ver notas | Não |
| `type` | CIT | Escolhe o tipo de regra CIT, como item ou armor. Valores observados: `armor` (104x); `item` (73x). | Sim | Parcial / ver notas | Não |
| `weather` | Custom Sky | Estados climáticos em que a camada aparece. Valores observados: `rain thunder` (1x). | Sim | Parcial / ver notas | Não |
| `weight` | CIT | Peso relativo para seleção entre regras concorrentes. Valores observados: `10` (14x); `1` (2x). | Sim | Parcial / ver notas | Não |
| `width.100` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.101` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.102` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x); `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.103` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.104` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.105` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `2` (2x). | Sim | Parcial / ver notas | Não |
| `width.106` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.107` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x); `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.108` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `3` (1x); `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.109` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.110` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.111` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.112` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.113` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.114` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.115` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `3` (1x). | Sim | Parcial / ver notas | Não |
| `width.116` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `4` (1x); `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.117` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.118` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.119` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.120` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.121` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.122` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.123` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.124` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.125` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.126` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `8` (1x). | Sim | Parcial / ver notas | Não |
| `width.127` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.128` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.129` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.130` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.131` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.132` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.133` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.134` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.135` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.136` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.137` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.138` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.139` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.140` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.141` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `3` (1x). | Sim | Parcial / ver notas | Não |
| `width.142` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.143` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.144` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.145` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.146` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.147` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.148` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.149` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.150` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.151` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.152` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.153` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.154` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.155` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.156` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.157` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.158` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.159` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.160` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.161` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `3` (1x). | Sim | Parcial / ver notas | Não |
| `width.162` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.163` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.164` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.165` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.166` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.167` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.168` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.169` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.170` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.171` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.172` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.173` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.174` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.175` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.225` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.226` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.228` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.232` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.235` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.238` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.239` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.240` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.241` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.242` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.243` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.246` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.248` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.252` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.253` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.33` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.34` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.35` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.36` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.37` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.38` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.39` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `3` (1x). | Sim | Parcial / ver notas | Não |
| `width.40` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.41` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.42` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.43` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.44` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.45` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.46` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.47` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.48` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.49` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.50` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.51` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.52` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.53` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.54` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.55` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.56` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.57` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.58` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.59` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.60` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.61` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.62` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.63` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.64` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `7` (1x). | Sim | Parcial / ver notas | Não |
| `width.65` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.66` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.67` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `3` (1x). | Sim | Parcial / ver notas | Não |
| `width.68` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.69` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.70` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.71` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.72` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.73` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `4` (1x); `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.74` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `2` (1x). | Sim | Parcial / ver notas | Não |
| `width.75` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.76` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.77` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.78` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.79` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.80` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.81` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.82` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `5` (1x). | Sim | Parcial / ver notas | Não |
| `width.83` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `3` (1x). | Sim | Parcial / ver notas | Não |
| `width.84` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.85` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.86` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.87` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.88` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.89` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.90` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.91` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.92` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.93` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `4` (1x). | Sim | Parcial / ver notas | Não |
| `width.94` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.95` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x). | Sim | Parcial / ver notas | Não |
| `width.96` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `3` (1x). | Sim | Parcial / ver notas | Não |
| `width.97` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.98` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (2x). | Sim | Parcial / ver notas | Não |
| `width.99` | Fonte (MCPatcher) | Métrica de avanão do glifo Unicode cujo código decimal é o sufixo; formato legacy MCPatcher. Valores observados: `6` (1x); `3` (1x). | Sim | Parcial / ver notas | Não |

Cada linha representa uma chave literal diferente; `nbt.*` representa cada caminho literal encontrado separadamente. Os valores são agregados no inventário por arquivo e nesta tabela em resumo.

## Arquivos e dependências por configuração

Os caminhos e conteúdos completos dos 283 `.properties`, 87 `.mcmeta`, 11 JSON, e o inventário de 3.003 PNG estão no JSON de inventário. Paths relativos das texturas CIT resolvem em relação ao diretório da propriedade e depois ao namespace do pack. A tabela resume as semânticas presentes; propriedades legacy conhecidas abaixo ainda exigem integração de renderização específica.

### Estados observados e pendências

- CIT item: o código do módulo `defaults` implementa substituição de modelos/tiles e condições `items`/`matchItems`, `nbt.*`, `damage`, `stackSize`, encantamentos e peso. É o caminho com maior cobertura já existente; as regras concretas ainda precisam passar em validação contra os recursos reais e renderização no jogo.
- CIT armadura: existe integração de textura por camada, mas os nomes de textura do pack usam chaves como `texture.diamond_layer_1`, `texture.netherite_layer_2` e variantes. Validar mapeamento de todas as camadas/material vanilla em 1.21.4; arquivos com `type=item` trocam ícone/modelo, enquanto `type=armor` troca malha de armadura.
- Parte dos valores NBT são legados (`nbt.display.Name`, `nbt.Enchantments.*`). O módulo possui adaptador de NBT legado para componentes 1.21.4; testar nomes estilizados/serializados e listas de encantamentos.
- CTM: 51 propriedades indicam método `ctm`, `tiles=0-46`, `matchBlocks` e `faces=sides`. Não há renderizador CTM no projeto auditado: reconhecido no ZIP, não executado. Dependências são seleção de vizinhos/bloco, tesselação por face e atlas.
- Custom Sky: nove camadas em `world0`, com `source`, horários, fades, blend, rotação/eixo e clima. Não há integração de renderizador de céu equivalente confirmada na base: pendente.
- Emissivo: `optifine/emissive.properties` define `_e`; requer pareamento de sprites e passe de emissão/iluminação. Pendente.
- Fontes: dois arquivos MCPatcher `ascii.properties` / `ascii_sga.properties`, contendo várias `width.<código>`; são formato legado e não são automaticamente consumidos pelo provedor de fontes JSON da 1.21.4. Pendente conversão/ponte.
- `.mcmeta`: os 87 metadados são distintos de `.properties`; inventário registra campos por arquivo. Encontram-se animação com `frametime`, `frames` (índices e durações) e `interpolate`. O pipeline vanilla do Minecraft trata metadados padrão, sujeito a validação das dimensões/atlas.
- Outros: `optifine/color.properties` traz cores `screen.*`; pack.mcmeta declara formato 8 (muito anterior ao formato esperado por 1.21.4). Os JSON encontrados são modelos de assets e foram inventariados integralmente.

## Referências semânticas do OptiFine

- [OptiFine Custom Item Textures](https://github.com/sp614x/optifine/blob/master/OptiFineDoc/doc/cit.properties) — CIT e condições.
- [OptiFine Connected Textures](https://github.com/sp614x/optifine/blob/master/OptiFineDoc/doc/ctm.properties) — CTM.
- [OptiFine Custom Sky](https://github.com/sp614x/optifine/blob/master/OptiFineDoc/doc/sky.properties) — céu.
- [OptiFine emissive textures](https://github.com/sp614x/optifine/blob/master/OptiFineDoc/doc/emissive.properties) — emissivos.
- [Minecraft resource pack formats](https://minecraft.wiki/w/Pack_format) — formato e compatibilidade vanilla.
## Dependências quebradas encontradas

A auditoria resolveu 226 referências explícitas a imagens em propriedades CIT/sky. Duas não existem no arquivo ZIP:

- `assets/minecraft/optifine/cit/totems/Allay.properties`: `texture=allay.png`, mas não existe `assets/minecraft/optifine/cit/totems/allay.png` (nem outro PNG contendo “allay”, sem considerar maiúsculas).
- `assets/minecraft/optifine/sky/world0/sky5.properties`: `source=starfield02.png`, mas esse PNG não existe. Há `starfield.png`, porém não assumi que seja a substituição pretendida.

O PereiraCIT deve registrar essas referências como erro por arquivo e continuar carregando as outras regras. A resolução depende do conteúdo do ZIP e não pode ser corrigida no código sem inventar/substituir um asset do pack.
## Propriedades OptiFine relevantes ausentes neste pack

Estas propriedades fazem parte da superfície documentada que o projeto deve auditar ao expandir compatibilidade. “Ausente” significa apenas que nenhuma das 283 configurações do ZIP a utiliza; não significa suporte atual.

| Propriedade ausente | Uso | Estado nesta base |
|---|---|---|
| `matchTiles` | Match CTM por sprite/tile, inclusive tile de outro mod | Pendente: CTM não implementado |
| `connect` | Critério CTM por bloco, tile ou estado | Pendente |
| `connectTiles` | Limitar vizinhos CTM a tiles | Pendente |
| `connectBlocks` | Limitar vizinhos CTM a blocos | Pendente |
| `weights` | Pesos por tile em regra CTM aleatória | Pendente |
| `randomLoops` | Repetições para escolha CTM aleatória | Pendente |
| `symmetry` | Simetria de faces CTM | Pendente |
| `linked` | Sincronizar variante entre partes de multiblocos | Pendente |
| `ctm.<índice>` | Mapear casos em CTM compact | Pendente |
| `tintIndex` | Índice de tintura de overlay CTM | Pendente |
| `tintBlock` | Bloco de referência para tintura CTM | Pendente |
| `biomes` | Restringir CTM/sky por bioma | Pendente |
| `heights` | Restringir CTM/sky por altura | Pendente |
| `speed` | Velocidade de rotação de céu ou scroll de glint | Pendente conforme tipo |
| `days` | Dias de ciclo de camada de céu | Pendente: céu não implementado |
| `daysLoop` | Tamanho do ciclo de dias | Pendente |
| `transition` | Suavização de transição do céu | Pendente |
| `damageMask` | Máscara de bits antes de comparar dano/item legado | O código base tem condição mask, mas o alias OptiFine precisa de teste de parser |
| `enchantments` | Alias moderno de lista de encantamentos (junto do legado `enchantmentIDs`) | Confirmar alias no parser; o pack usa `enchantmentIDs` |
| `hand` | Filtrar mão principal/secundária | Não encontrado entre as condições registradas |
| `renderPass` | Passe CTM legado | Pendente; OptiFine também o lista como não implementado em sua documentação atual |
| `cap`, `fade`, `method` globais de CIT | Opções de composição global de efeitos CIT | Não usadas; algumas são marcadas não implementadas pela própria documentação OptiFine |

A superfície CTM acima segue a referência de propriedades OptiFine; céu e CIT seguem suas respectivas referências oficiais. A implementação deve manter propriedades desconhecidas como diagnósticos associados ao arquivo em vez de declará-las suportadas silenciosamente.

## Validação CIT da etapa 2

Os testes e a matriz específica do pack estão em [`CIT_VALIDATION_MATRIX.md`](CIT_VALIDATION_MATRIX.md). A resolução de armadura agora compara primeiro a chave exata da textura de layer (por exemplo, `diamond_layer_1`), além dos aliases herdados. IDs numéricos de encantamento OptiFine conhecidos são traduzidos pela tabela explícita de IDs legados; IDs numéricos desconhecidos produzem erro de parse com contexto. Empates de peso só são diagnosticados quando ambas as regras realmente correspondem.

`damage` usa o dano atual e durabilidade máxima fornecidos pelo `ItemStack` 1.21.4; ranges percentuais calculam dano/maxDamage (percentual de desgaste), inclusivamente. `stackSize` compara `ItemStack.getCount()`. O `EnchantmentHelper` de 1.21.4 seleciona o componente aplicável ao item, incluindo stored enchantments de livros. `nbt.display.Name` projeta `CUSTOM_NAME` para a string simples `Text.getString()`, portanto estilos JSON são removidos para comparação de texto. `nbt.Enchantments.<índice>` preserva semântica posicional: a lista sintetizada a partir de um componente de encantamentos não tem garantia de ordem idêntica à lista antiga. Regras que dependem de posição NBT devem usar dados legados presentes em `custom_data`; nenhuma equivalência por ID foi aplicada a esses caminhos posicionais.
