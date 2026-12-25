# The Summoner (Minecraft 26.4 — Fabric)

Adaptação da saga literária **The Summoner** (Taran Matharu) para Minecraft 26.4 (v0.4.0).

## Recursos Implementados
- **Ritual com o Couro de Invocação no Chão:**
  - Estenda o **Couro de Invocação** como um tapete físico com pentáculo gravado (1/16 de altura).
  - Clique direito com o **Pergaminho de Invocação Orc** sobre o tapete para vincular demônios diretamente no centro do pentáculo (+35 XP Arcano).
  - Clique direito com a mão livre sobre o tapete para materializar todos os demônios infusos (5 Mana por conjuração) ou recolhê-los de volta à consciência.
  - `Shift` + clique direito no tapete alterna entre *Aguardar* e *Seguir* para todas as conjurações materializadas.
- **Economia e Limite de Plenitude (Fulfilment):**
  - Suporte a até **6 demônios vinculados simultaneamente**, limitados pelo orçamento de Plenitude (`Ocupado / Máximo`).
  - **Ácaro Menor** (Classe 1) e **Salamandra** (Classe 2).
- **Pergaminho Garantido em Vilas:**
  - O primeiro baú aberto ou quebrado em cada vila gerada no mundo garante 1 **Pergaminho de Invocação Orc** (1 por vila, registrado em `world/the_summoner/claimed_villages.json`).
- **Novo Demônio — Ácaro Menor (Lesser Mite — Classe 1):**
  - Pacifista, foge de jogadores e predadores quando selvagem em Florestas e Selvas; concede **+1 Mana/s extra** enquanto infuso (*Sifão Etéreo*).
  - Invocável via `Shift` + clique direito com o Pergaminho ou capturável diretamente ao clicar sobre um Ácaro Menor selvagem.
