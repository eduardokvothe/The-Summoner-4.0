package com.thesummoner.data;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DemonSpeciesRegistry {

    public record DemonAttack(
            String name,
            int unlockLevel,
            String typeLabel,
            String description
    ) {}

    public record DemonEntry(
            String id,
            int number,
            String name,
            int demonClass,
            String element,
            String habitat,
            String description,
            List<DemonAttack> attacks,
            Map<Character, Integer> palette,
            String[] spriteRows
    ) {}

    private static final Map<String, DemonEntry> ENTRIES = new LinkedHashMap<>();

    static {
        register(new DemonEntry(
                "the_summoner:lesser_mite",
                1,
                "Ácaro Menor",
                1,
                "Éter Puro",
                "Florestas e Selvas",
                "Pequeno insetoide pacifista sem ferrão ou mandíbulas desenvolvidas. Ideal para iniciantes como batedor e canalizador.",
                List.of(
                        new DemonAttack("Sifão Etéreo", 1, "Passivo • +1 Mana/s", "Concede +1 Mana/s extra enquanto infuso na consciência."),
                        new DemonAttack("Batedor Silencioso", 1, "Passivo • Furtivo", "Acompanha o Invocador discretamente sem provocar inimigos."),
                        new DemonAttack("Pulso Etéreo", 3, "Suporte • Éter", "Libera uma pequena centelha etérea que ilumina e repele ameaças.")
                ),
                Map.of(
                        'B', 0xFF0284C7,
                        'C', 0xFF38BDF8,
                        'L', 0xFFBAE6FD,
                        'Y', 0xFFFBBF24,
                        'D', 0xFF1E293B
                ),
                new String[]{
                        "................",
                        "....D......D....",
                        ".....D....D.....",
                        ".....BBBBBB.....",
                        "....BYCBBYCB....",
                        "....BCCCCCCB....",
                        "...DBCCCCCCBD...",
                        "..D.BCCCCCCB.D..",
                        "....BLLLLLLB....",
                        "..D.BLLLLLLB.D..",
                        "....BLLLLLLB....",
                        "..D..BBBBBB..D..",
                        "......BBBB......",
                        "................",
                        "................",
                        "................"
                }
        ));

        register(new DemonEntry("the_summoner:scarab_mite", 2, "Ácaro Escaravelho", 1, "Veneno", "Florestas", "Besouro demoníaco de carapaça brilhante.",
                List.of(new DemonAttack("Ferrão Paralisante", 1, "Habilidade", "Envenena e causa lentidão.")),
                Map.of('K', 0xFF1E1B4B, 'B', 0xFF1D4ED8, 'G', 0xFFEAB308, 'C', 0xFF38BDF8),
                new String[]{"................", "...G........G...", "....K.BBBB.K....", "....KBCBBCBK....", "...KKBBBBBBKK...", "..K.BBBBBBBB.K..", "....BGBBBBGB....", "..K.BBBBBBBB.K..", "....BBBBBBBB....", "..K..BBBBBB..K..", ".....KBBBBK.....", "......KKKK......", ".......GG.......", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:damsel", 3, "Donzela", 2, "Vento e Veneno", "Florestas", "Libélula iridescente de mandíbulas afiadas.",
                List.of(new DemonAttack("Mandíbulas Cortantes", 1, "Habilidade", "Envenena o alvo.")),
                Map.of('T', 0xFF14B8A6, 'P', 0xFFA855F7, 'W', 0xFFE0F2FE, 'Y', 0xFFFACC15),
                new String[]{"................", "......TTTT......", ".....TYTTYT.....", ".WWWW.TTTT.WWWW.", "WWWWWWPPPPWWWWWW", ".WWWW.TTTT.WWWW.", ".WWWW.PPPP.WWWW.", "......TTTT......", "......PPPP......", "......TTTT......", "......PPPP......", "......TTTT......", ".......PP.......", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:pyrausta", 4, "Pyrausta", 2, "Ilusão e Fogo", "Selvas", "Lagarto alado com antenas sensoriais.",
                List.of(new DemonAttack("Visão Térmica", 1, "Habilidade", "Revela inimigos próximos e lança fogo.")),
                Map.of('C', 0xFF06B6D4, 'E', 0xFF10B981, 'B', 0xFF1E3A8A, 'O', 0xFFF97316),
                new String[]{"................", "....B......B....", "..CCCBEEEEBCCC..", ".CCCCCEOOECCCCC.", ".CCCCCEEEECCCCC.", "..CCC.EEEE.CCC..", "...CC.EEEE.CC...", "......EEEE......", ".....CEEEEC.....", "......EEEE......", ".......EE.......", ".......EO.......", "........O.......", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:will_o_the_wisp", 5, "Fogo-Fátuo", 1, "Wyrdlight", "Pântanos", "Verme flutuante cheio de luz azul.",
                List.of(new DemonAttack("Lanterna Etérea", 1, "Habilidade", "Dá Visão Noturna e cega inimigos.")),
                Map.of('B', 0xFF0284C7, 'C', 0xFF38BDF8, 'W', 0xFFE0F2FE, 'D', 0xFF0F172A),
                new String[]{"................", ".......CC.......", "......CWWC......", ".....CWWWWC.....", ".....CWDDWC.....", ".....CWWWWC.....", "......BWWB......", "......BCCB......", ".......BB.......", ".......CC.......", "........B.......", "................", "................", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:lavellan", 6, "Lavellan", 1, "Veneno", "Florestas", "Roedor ágil de presas peçonhentas.",
                List.of(new DemonAttack("Mordida Peçonhenta", 1, "Habilidade", "Envenena o alvo.")),
                Map.of('G', 0xFF64748B, 'L', 0xFF94A3B8, 'P', 0xFF84CC16, 'R', 0xFFEF4444),
                new String[]{"................", "....GG....GG....", "....GLGGGGGLG...", "....GRGGGGGRG...", ".....GLLLLLG....", ".....GPGGPG.....", "....GGGGGGGGG...", "...GGGGGGGGGGG..", "....GG.....GG...", "................", "................", "................", "................", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:jackalope", 7, "Lebre-Galhada", 1, "Terra", "Planícies", "Lebre veloz de galhada afiada.",
                List.of(new DemonAttack("Investida de Galhada", 1, "Habilidade", "Empurra o alvo e dá Salto ao Invocador.")),
                Map.of('Y', 0xFFFDE68A, 'B', 0xFFB45309, 'L', 0xFFD97706, 'W', 0xFFFEF3C7),
                new String[]{"................", "...Y..Y..Y..Y...", "....YY....YY....", ".....BBBBBB.....", "....BBLBBLBB....", "....BBBBBBBB....", ".....BWWWWB.....", "....BBBBBBBB....", "...WBBBBBBBBW...", "....BB....BB....", "...WW......WW...", "................", "................", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:kappa", 8, "Kappa", 3, "Água", "Pântanos e rios", "Humanoide anfíbio de pele verde.",
                List.of(new DemonAttack("Bênção das Águas", 1, "Habilidade", "Dá Respiração Aquática.")),
                Map.of('G', 0xFF15803D, 'L', 0xFF22C55E, 'C', 0xFF38BDF8, 'Y', 0xFFFACC15),
                new String[]{"................", ".....CCCCCC.....", "....GGGGGGGG....", "....GYGLLGYG....", "....GGYYYYGG....", ".....GGGGGG.....", "...GGGGGGGGGG...", "..GG.GGGGGG.GG..", "..G..GGGGGG..G..", ".....GG..GG.....", "....GG....GG....", "................", "................", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:baku", 9, "Baku", 2, "Terra e Sonhos", "Florestas", "Demônio robusto de tromba e presas.",
                List.of(new DemonAttack("Devorador de Pesadelos", 1, "Habilidade", "Remove veneno, fraqueza e cegueira.")),
                Map.of('O', 0xFFEA580C, 'K', 0xFF1C1917, 'W', 0xFFFAFAF9, 'Y', 0xFFF59E0B),
                new String[]{"................", "....OOOOOOOO....", "...OOKOOOOOOK...", "..WOOOOOOOOOOW..", "..W.OOOOOOOO.W..", "....OOOKKOOO....", "...OOOOOOOOOO...", "..OOKOOOOOOKOO..", "..OO..OOOO..OO..", "..KK..OOOO..KK..", "................", "................", "................", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:coatl", 10, "Coatl", 3, "Selva e Vento", "Selvas", "Serpente coberta de plumas.",
                List.of(new DemonAttack("Emboscada Emplumada", 1, "Habilidade", "Envenena o alvo.")),
                Map.of('E', 0xFF10B981, 'Y', 0xFFFACC15, 'C', 0xFF06B6D4, 'R', 0xFFEF4444),
                new String[]{"................", ".....YYYYYY.....", "....CEEEEEEC....", "....CEREEERC....", ".....CEEEEC.....", "......YYYY......", ".....CEEEEC.....", "....CEEEEEEC....", "...CEEE..EEEC...", "..CEEE....EEEC..", "...YYY....YYY...", "................", "................", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:enfield", 11, "Enfield", 4, "Vento e Fera", "Planícies", "Quimera de raposa, águia e lobo.",
                List.of(new DemonAttack("Garras Dilacerantes", 1, "Habilidade", "Dá Velocidade ao Invocador.")),
                Map.of('O', 0xFFDC2626, 'Y', 0xFFFBBF24, 'G', 0xFF475569, 'W', 0xFFF8FAFC),
                new String[]{"................", "...OO......OO...", "...OWO....OWO...", "....OOOOOOOO....", "....OYOOOOYO....", ".....OOWWOO.....", "....GGGGGGGG....", "...GGGGGGGGGG...", "..YY.GGGGGG.YY..", "..YY..GG..GG..YY", "................", "................", "................", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:canid", 12, "Canídeo", 4, "Sombra", "Planícies", "Sabujo negro rastreador.",
                List.of(new DemonAttack("Faro de Caçador", 1, "Habilidade", "Revela inimigos e enfraquece o alvo.")),
                Map.of('K', 0xFF0F172A, 'G', 0xFF334155, 'R', 0xFFEF4444, 'W', 0xFFE2E8F0),
                new String[]{"................", "..KK........KK..", "..KGK......KGK..", "...KGGGGGGGGK...", "...KGRGGGGGRK...", "....KGGGGGGK....", "....KWKWWKWK....", "...KGGGGGGGGK...", "..KKGGGGGGGGKK..", "..K..KGGGGK..K..", ".....KK..KK.....", "................", "................", "................", "................", "................"}));

        register(new DemonEntry("the_summoner:vulpid", 13, "Vulpídeo", 4, "Éter e Ilusão", "Florestas", "Raposa de três caudas.",
                List.of(new DemonAttack("Chama Etérea", 1, "Habilidade", "Lança fogo e dá Velocidade.")),
                Map.of('O', 0xFFEA580C, 'W', 0xFFFFFBEB, 'P', 0xFFA855F7, 'Y', 0xFFFACC15),
                new String[]{"................", "...OO......OO...", "...OWO....OWO...", "....OOOOOOOO....", "....OPOOOOPO....", ".....OOWWOO.....", "....OOOOOOOO....", "...OOOOOOOOOOW..", "..PP.OOOOOO.WW..", "..PP..OO..OO.W..", "................", "................", "................", "................", "................", "................"}));

        register(new DemonEntry(
                "the_summoner:salamander",
                14,
                "Salamandra",
                2,
                "Fogo",
                "Savanas, Terras Áridas e Basalto",
                "Demônio ágil de pele cor de vinho bordô e olhos âmbar brilhantes. Fiel companheiro de batalha capaz de cuspir rajadas de fogo.",
                List.of(
                        new DemonAttack("Garras Ígneas", 1, "Corpo-a-Corpo • 5 Dano", "Investida rápida com garras aquecidas contra alvos próximos."),
                        new DemonAttack("Sopro de Salamandra", 1, "Distância • Fogo", "Cospe plumas de fogo ardente em inimigos a média distância."),
                        new DemonAttack("Chuva de Brasas", 3, "Evolução • Área", "Dispara múltiplas fagulhas incendiárias em leque."),
                        new DemonAttack("Escama de Magma", 5, "Evolução • Defesa", "Endurece a pele bordô, reduzindo dano físico recebido.")
                ),
                Map.of(
                        'R', 0xFF7F1D2E,
                        'L', 0xFFA62639,
                        'Y', 0xFFFFBF00,
                        'O', 0xFFF97316,
                        'B', 0xFF451A1A
                ),
                new String[]{
                        "................",
                        ".....RRRRRR.....",
                        "....RLLLLLLR....",
                        "....RLYYLYYR....",
                        "....RLLLLLLR....",
                        ".....RRBBBR.....",
                        "....RLLLLLLR....",
                        "...RRLLLLLLRR...",
                        "..R..RLLLLR..R..",
                        ".....RLLLLR.....",
                        "....RRLLLLRR....",
                        ".....RLLLLR.....",
                        "......RLLR......",
                        ".......RRO......",
                        "........OO......",
                        "................"
                }
        ));

        register(new DemonEntry(
                "the_summoner:vulpid",
                3,
                "Vulpid",
                2,
                "Éter & Ilusão",
                "Florestas Crepusculares",
                "Criatura vulpina de pelagem prateada e múltiplas caudas etéreas, famosa por sua velocidade e sentidos aguçados.",
                List.of(
                        new DemonAttack("Avanço Fantasma", 1, "Corpo-a-Corpo • Veloz", "Salta rapidamente sobre o alvo com reflexos etéreos."),
                        new DemonAttack("Véu Ilusório", 2, "Suporte • Furtividade", "Dificulta que inimigos mirem no Invocador."),
                        new DemonAttack("Chama Fátua", 4, "Distância • Éter", "Lança esferas azuladas que perseguem o oponente.")
                ),
                Map.of(
                        'S', 0xFFCBD5E1,
                        'W', 0xFFF8FAFC,
                        'P', 0xFFA855F7,
                        'D', 0xFF64748B
                ),
                new String[]{
                        "................",
                        "...SS......SS...",
                        "...SWS....SWS...",
                        "....SWWWWWWS....",
                        "....SWPWWPWS....",
                        ".....SWWWWS.....",
                        "......SWWS......",
                        ".....SSSSSS.....",
                        "....SSSSSSSS....",
                        "...DSSSSSSSSWW..",
                        "....SS....SSWW..",
                        "................",
                        "................",
                        "................",
                        "................",
                        "................"
                }
        ));

        register(new DemonEntry(
                "the_summoner:canid",
                4,
                "Canid",
                3,
                "Sombra",
                "Planícies Sombrias do Éter",
                "Sabujo demoníaco musculoso de pelagem negra e presas luminosas. Um predador implacável usado por Invocadores de elite.",
                List.of(
                        new DemonAttack("Mordida Sombria", 1, "Corpo-a-Corpo • Alto Dano", "Abocanha o alvo com mandíbulas reforçadas pelo Éter."),
                        new DemonAttack("Uivo do Abismo", 3, "Controle • Medo", "Atordoa e enfraquece inimigos ao redor."),
                        new DemonAttack("Passo das Trevas", 5, "Mobilidade • Sombra", "Teleporta-se através das sombras para flanquear o inimigo.")
                ),
                Map.of(
                        'K', 0xFF1E293B,
                        'G', 0xFF334155,
                        'R', 0xFFEF4444,
                        'W', 0xFFE2E8F0
                ),
                new String[]{
                        "................",
                        "..KK........KK..",
                        "..KGK......KGK..",
                        "...KGGGGGGGGK...",
                        "...KGRGGGGGRK...",
                        "....KGGGGGGK....",
                        "....KWKWWKWK....",
                        "...KGGGGGGGGK...",
                        "..KKGGGGGGGGKK..",
                        "..K..KGGGGK..K..",
                        ".....KK..KK.....",
                        "................",
                        "................",
                        "................",
                        "................",
                        "................"
                }
        ));

        register(new DemonEntry(
                "the_summoner:gorgon",
                5,
                "Górgona",
                3,
                "Veneno & Terra",
                "Cavernas Profundas",
                "Demônio reptiliano de escamas esmeralda e olhar paralisante, capaz de secretar toxinas corrosivas.",
                List.of(
                        new DemonAttack("Presas Peçonhentas", 1, "Corpo-a-Corpo • Veneno", "Envenena o alvo continuamente após o golpe."),
                        new DemonAttack("Olhar Petrificante", 3, "Controle • Lentidão", "Imobiliza temporariamente quem encara seus olhos."),
                        new DemonAttack("Nuvem Tóxica", 5, "Área • Veneno", "Exala névoa venenosa ao redor.")
                ),
                Map.of(
                        'E', 0xFF10B981,
                        'D', 0xFF065F46,
                        'Y', 0xFFFACC15,
                        'P', 0xFF9333EA
                ),
                new String[]{
                        "................",
                        "....PE.PE.EP....",
                        "....DEEEEEED....",
                        "...DEEYEEYEED...",
                        "...DEEEEEEEED...",
                        "....DEPPPPED....",
                        ".....DEEEED.....",
                        "....DDEEEEDD....",
                        "...DD.DEED.DD...",
                        "......DEED......",
                        ".....DD..DD.....",
                        "................",
                        "................",
                        "................",
                        "................",
                        "................"
                }
        ));

        register(new DemonEntry(
                "the_summoner:gryphon",
                6,
                "Grifo",
                4,
                "Vento & Tempestade",
                "Picos Montanhosos",
                "Majestosa fera alada com corpo de leão e cabeça de águia dourada, símbolo dos nobres Invocadores de Hominum.",
                List.of(
                        new DemonAttack("Investida Aérea", 1, "Corpo-a-Corpo • Impacto", "Mergulha dos céus golpeando com garras afiadas."),
                        new DemonAttack("Vendaval Cortante", 3, "Distância • Vento", "Lança lâminas de ar comprimido ao bater as asas."),
                        new DemonAttack("Rugido dos Céus", 5, "Suporte • Impulso", "Concede velocidade e leveza ao Invocador.")
                ),
                Map.of(
                        'G', 0xFFF59E0B,
                        'Y', 0xFFFDE047,
                        'B', 0xFF92400E,
                        'W', 0xFFFEF3C7
                ),
                new String[]{
                        "................",
                        ".WW....GG....WW.",
                        "WWWW..GYYG..WWWW",
                        "WWWW.GYWWYG.WWWW",
                        ".WW..GYYYYG..WW.",
                        ".....BGGGGB.....",
                        "....BBGGGGBB....",
                        "...BB.BGGGB.BB..",
                        "......BGGGB.....",
                        ".....BB..BB.....",
                        "................",
                        "................",
                        "................",
                        "................",
                        "................",
                        "................"
                }
        ));

        register(new DemonEntry(
                "the_summoner:wyvern",
                7,
                "Serpe (Wyvern)",
                4,
                "Fogo & Ácido",
                "Desfiladeiros Vulcânicos",
                "Dragão bípede de couro blindado e cauda farpada, temido nos campos de batalha por sua resistência e baforada cáustica.",
                List.of(
                        new DemonAttack("Cauda Farpada", 1, "Corpo-a-Corpo • Alcance", "Varre os inimigos próximos com sua cauda espinhosa."),
                        new DemonAttack("Jato Cáustico", 3, "Distância • Ácido/Fogo", "Cospe uma rajada corrosiva que derrete armaduras."),
                        new DemonAttack("Voo Rasante", 5, "Área • Impacto", "Sobrevoa o campo incendiando o solo.")
                ),
                Map.of(
                        'T', 0xFF0F766E,
                        'C', 0xFF14B8A6,
                        'O', 0xFFF97316,
                        'Y', 0xFFFACC15
                ),
                new String[]{
                        "................",
                        "CC....TTTT....CC",
                        "CCC..TCYYCT..CCC",
                        "CCC..TCCCCT..CCC",
                        ".CC...TOOOT..CC.",
                        "......TCCCCT....",
                        ".....TTCCCCTT...",
                        "......TCCCCT....",
                        ".....TT.TT.TT...",
                        "........TT......",
                        ".......TTT......",
                        "................",
                        "................",
                        "................",
                        "................",
                        "................"
                }
        ));

        register(new DemonEntry(
                "the_summoner:phoenix",
                8,
                "Fênix",
                5,
                "Chama Primordial",
                "Núcleo do Éter Superior",
                "Ave lendária de fogo eterno, vinculada apenas aos maiores Invocadores da história. Capaz de renascer das próprias cinzas.",
                List.of(
                        new DemonAttack("Pluma Solar", 1, "Distância • Fogo Sagrado", "Dispara penas incandescentes que atravessam inimigos."),
                        new DemonAttack("Supernova", 3, "Área • Devastação", "Explode em chamas douradas purificadoras."),
                        new DemonAttack("Renascimento das Cinzas", 5, "Passivo • Imortalidade", "Restaura toda a vida ao cair em combate.")
                ),
                Map.of(
                        'O', 0xFFEA580C,
                        'Y', 0xFFFACC15,
                        'W', 0xFFFEF9C3,
                        'R', 0xFFDC2626
                ),
                new String[]{
                        ".......YY.......",
                        "RR....YWWY....RR",
                        "ORR..YWWWWY..RRO",
                        "OORR.YWWWWY.RROO",
                        ".OOR.RYYYYR.ROO.",
                        "..OR..ROOR..RO..",
                        "......ROOR......",
                        ".....RROORR.....",
                        "....YR.YY.RY....",
                        "...YY..YY..YY...",
                        "................",
                        "................",
                        "................",
                        "................",
                        "................",
                        "................"
                }
        ));
        register(new DemonEntry("the_summoner:golem", 15, "Golem", 5, "Rocha", "Montanhas", "Colosso de rocha.",
                List.of(new DemonAttack("Punho Sísmico", 1, "Habilidade", "Arremessa o alvo.")),
                Map.of('S', 0xFF64748B, 'L', 0xFF94A3B8, 'D', 0xFF334155, 'K', 0xFF090D16),
                new String[]{"................", "....SSSSSSSS....", "...SLLLLLLLLS...", "...SLKKLLKKLS...", "...SLLLLLLLLS...", "..DDSSSSSSSSDD..", ".DDDSSSSSSSSDDD.", ".DDDSSSSSSSSDDD.", ".DD..SSSSSS..DD.", ".....SS..SS.....", "....DDD..DDD....", "................", "................", "................", "................", "................"}));

    }

    private static void register(DemonEntry entry) {
        ENTRIES.put(entry.id(), entry);
    }

    public static List<DemonEntry> getAll() {
        return List.copyOf(ENTRIES.values());
    }

    public static DemonEntry getById(String id) {
        if ("the_summoner:mite".equals(id)) {
            return ENTRIES.get("the_summoner:lesser_mite");
        }
        return ENTRIES.get(id);
    }

    public static Map<String, DemonEntry> getMap() {
        return Collections.unmodifiableMap(ENTRIES);
    }
}
