package com.example.data.dataset

import com.example.data.model.ChemicalElement
import com.example.data.model.ElementBlock
import com.example.data.model.ElementCategory

/**
 * Verified IUPAC elements 61 (Promethium) through 118 (Oganesson).
 * Includes all d-block & f-block electronic configuration exceptions and strictly distinguishes
 * IUPAC standard atomic weights (e.g. Th 232.04, Pa 231.04, U 238.03) from mass-number brackets.
 */
internal object ElementDatabasePart2 {
    val elements: List<ChemicalElement> = listOf(
        ChemicalElement(
            61, "Pm", "Promethium", 145.0, "[145]", false, "[Xe] 4f⁵ 6s²", 6, null, 9, 8,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3", "Solid", 205, 540.0, 1.13, 1315.0, 3273.0,
            "ONLY radioactive element in the lanthanoid series; emits beta radiation used in nuclear micro-batteries.",
            "Exhibits standard +3 lanthanoid oxidation state.",
            "JEE/NEET FACT: Promethium (Z=61) is the sole radioactive lanthanoid; no standard atomic weight ([145]).",
            false, "Only radioactive lanthanoid; mass number notation [145].",
            "Pm³⁺ salts exhibit pale pink fluorescence."
        ),
        ChemicalElement(
            62, "Sm", "Samarium", 150.36, "150.36", true, "[Xe] 4f⁶ 6s²", 6, null, 9, 9,
            ElementBlock.F, ElementCategory.LANTHANOID, "+2, +3", "Solid", 238, 544.5, 1.17, 1345.0, 2067.0,
            "Hard silvery metal used in high-temperature SmCo₅ permanent magnets.",
            "Exhibits +2 (SmI₂, strong one-electron reducing agent in organic synthesis) alongside +3.",
            "Sm²⁺ (4f⁶) approaches half-filled 4f⁷ stability.",
            false, "",
            "2Sm + 3I₂ → 2SmI₃"
        ),
        ChemicalElement(
            63, "Eu", "Europium", 151.96, "151.96", true, "[Xe] 4f⁷ 6s²", 6, null, 9, 10,
            ElementBlock.F, ElementCategory.LANTHANOID, "+2, +3", "Solid", 231, 547.1, 1.20, 1099.0, 1802.0,
            "Most reactive lanthanoid; anomalously large metallic radius (contributes only 2e⁻ to metallic sea).",
            "Forms stable Eu²⁺ (half-filled 4f⁷); strong reducing agent; red/blue phosphors in anti-counterfeiting euro banknotes.",
            "JEE CLASSIC: Metallic radius peaks at Eu and Yb in the lanthanoid series because they exist as M²⁺ cores in the metal lattice!",
            false, "Metallic radius anomaly (much larger than Sm/Gd) due to divalent 4f⁷ metallic bonding.",
            "Eu²⁺ → Eu³⁺ + e⁻ (strong reducing agent)"
        ),
        ChemicalElement(
            64, "Gd", "Gadolinium", 157.25, "157.25", true, "[Xe] 4f⁷ 5d¹ 6s²", 6, null, 9, 11,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3", "Solid", 233, 593.4, 1.20, 1585.0, 3546.0,
            "Ferromagnetic below 20 °C; highest thermal neutron capture cross-section of any stable element.",
            "Gd³⁺ (4f⁷, 7 unpaired electrons) is colorless and widely used in MRI contrast chelates.",
            "CLASSIC EXCEPTION: [Xe] 4f⁷ 5d¹ 6s² (extra electron enters 5d to preserve half-filled 4f⁷); low third IE₃.",
            true, "Electronic configuration exception: [Xe] 4f⁷ 5d¹ 6s² due to half-filled 4f⁷ stability.",
            "2Gd + 3Cl₂ → 2GdCl₃"
        ),
        ChemicalElement(
            65, "Tb", "Terbium", 158.93, "158.93", true, "[Xe] 4f⁹ 6s²", 6, null, 9, 12,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3, +4", "Solid", 225, 565.8, 1.20, 1629.0, 3503.0,
            "Silvery malleable rare-earth metal; emits bright green fluorescence in phosphors.",
            "Shows +4 state in TbO₂ because Tb⁴⁺ attains half-filled 4f⁷ configuration!",
            "Tb⁴⁺ (4f⁷) is a powerful oxidant in solid state.",
            false, "",
            "4Tb + 7O₂ → Tb₄O₇ (mixed III/IV oxide)"
        ),
        ChemicalElement(
            66, "Dy", "Dysprosium", 162.50, "162.50", true, "[Xe] 4f¹⁰ 6s²", 6, null, 9, 13,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3", "Solid", 228, 573.0, 1.22, 1680.0, 2840.0,
            "Bright silver metal with one of the highest magnetic susceptibilities; added to EV motor magnets.",
            "Predominantly +3 (yellowish Dy³⁺); high thermal neutron absorber.",
            "Used in Terfenol-D magnetostrictive alloys.",
            false, "",
            "2Dy + 6H₂O → 2Dy(OH)₃ + 3H₂"
        ),
        ChemicalElement(
            67, "Ho", "Holmium", 164.93, "164.93", true, "[Xe] 4f¹¹ 6s²", 6, null, 9, 14,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3", "Solid", 226, 581.0, 1.23, 1734.0, 2993.0,
            "Highest magnetic moment of any naturally occurring element (10.6 μB); used in magnetic pole pieces.",
            "Forms yellow/pink Ho³⁺ salts depending on lighting (alexandrite effect).",
            "Ionic radius of Ho³⁺ closely matches Y³⁺ due to lanthanoid contraction.",
            false, "",
            "4Ho + 3O₂ → 2Ho₂O₃"
        ),
        ChemicalElement(
            68, "Er", "Erbium", 167.26, "167.26", true, "[Xe] 4f¹² 6s²", 6, null, 9, 15,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3", "Solid", 226, 589.3, 1.24, 1802.0, 3141.0,
            "Silvery rare-earth metal; Er³⁺ ions give pink glass and power optical fiber amplifiers (EDFA).",
            "Standard +3 lanthanoid reactivity; basicity of hydroxide continues decreasing across series.",
            "Key enabler of long-distance internet fiber-optic repeaters.",
            false, "",
            "4Er + 3O₂ → 2Er₂O₃ (pink oxide)"
        ),
        ChemicalElement(
            69, "Tm", "Thulium", 168.93, "168.93", true, "[Xe] 4f¹³ 6s²", 6, null, 9, 16,
            ElementBlock.F, ElementCategory.LANTHANOID, "+2, +3", "Solid", 222, 596.7, 1.25, 1818.0, 2223.0,
            "Least abundant naturally occurring non-radioactive rare-earth metal.",
            "Forms pale green Tm³⁺; irradiated ¹⁷⁰Tm serves in portable X-ray devices.",
            "Follows steady decrease in ionic radius along lanthanoid series.",
            false, "",
            "2Tm + 3F₂ → 2TmF₃"
        ),
        ChemicalElement(
            70, "Yb", "Ytterbium", 173.05, "173.05", true, "[Xe] 4f¹⁴ 6s²", 6, null, 9, 17,
            ElementBlock.F, ElementCategory.LANTHANOID, "+2, +3", "Solid", 222, 603.4, 1.10, 1097.0, 1469.0,
            "Soft silvery metal with second anomalously large metallic radius (after Eu) due to divalent 4f¹⁴ core.",
            "Forms stable colorless diamagnetic Yb²⁺ (complete 4f¹⁴) alongside Yb³⁺ (4f¹³).",
            "JEE CLASSIC: Like Eu²⁺ (4f⁷), Yb²⁺ (4f¹⁴) is stabilized by a completely filled f-subshell and acts as a reducing agent.",
            false, "Metallic radius anomaly & low melting point due to 4f¹⁴ divalent bonding.",
            "Yb²⁺ → Yb³⁺ + e⁻"
        ),
        ChemicalElement(
            71, "Lu", "Lutetium", 174.97, "174.97", true, "[Xe] 4f¹⁴ 5d¹ 6s²", 6, null, 9, 18,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3", "Solid", 217, 523.5, 1.27, 1925.0, 3675.0,
            "Densest, hardest, and smallest-radius lanthanoid; Lu³⁺ (4f¹⁴) is colorless and diamagnetic.",
            "Lu(OH)₃ is the LEAST basic lanthanoid hydroxide (due to maximum Fajans covalent character of smallest Lu³⁺).",
            "Note: Some IUPAC periodic tables place Lu (and Lr) in Group 3 as d-block; NCERT groups 58–71 (or 57–71) as lanthanoids.",
            false, "Smallest ionic radius & least basic hydroxide among lanthanoids.",
            "2Lu + 6HCl → 2LuCl₃ + 3H₂"
        ),
        ChemicalElement(
            72, "Hf", "Hafnium", 178.49, "178.49", true, "[Xe] 4f¹⁴ 5d² 6s²", 6, 4, 6, 4,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+4", "Solid", 208, 658.5, 1.30, 2506.0, 4876.0,
            "Lustrous corrosion-resistant metal; strong neutron absorber (opposite of Zr); HfO₂ used as high-k gate dielectric in CPUs.",
            "Chemical twin of Zirconium: metallic radius Hf (159 pm) ≈ Zr (160 pm) due to lanthanoid contraction.",
            "JEE CLASSIC: Almost double the density of Zr with nearly identical size because 14 4f electrons shield nuclear charge poorly!",
            false, "Nearly identical radius to Zr (lanthanoid contraction).",
            "Hf + O₂ → HfO₂"
        ),
        ChemicalElement(
            73, "Ta", "Tantalum", 180.95, "180.95", true, "[Xe] 4f¹⁴ 5d³ 6s²", 6, 5, 6, 5,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+5", "Solid", 200, 761.0, 1.50, 3290.0, 5731.0,
            "Extremely corrosion-resistant blue-gray refractory metal; inert to most acids below 150 °C (except HF).",
            "Chemical twin of Niobium (Nb/Ta pair); widely used in miniature capacitors and surgical implants.",
            "Very high melting point (3290 K) due to strong 5d-electron metallic bonding.",
            false, "",
            "2Ta + 5F₂ → 2TaF₅"
        ),
        ChemicalElement(
            74, "W", "Tungsten", 183.84, "183.84", true, "[Xe] 4f¹⁴ 5d⁴ 6s²", 6, 6, 6, 6,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+4, +6", "Solid", 193, 770.0, 2.36, 3695.0, 5828.0,
            "HIGHEST melting point of all metals (3695 K / 3422 °C); symbol W from Wolfram; incandescent filaments & WC cutting tools.",
            "NOTE: Unlike Cr (3d⁵ 4s¹) and Mo (4d⁵ 5s¹), Tungsten is [Xe] 4f¹⁴ 5d⁴ 6s² (NOT 5d⁵ 6s¹)!",
            "JEE TRAP: Cr & Mo are d⁵ s¹, whereas Tungsten (W) is 5d⁴ 6s² due to relativistic stabilization of 6s!",
            false, "Does NOT follow the Cr/Mo d⁵s¹ pattern — ground state is 5d⁴ 6s²!",
            "WO₃ + 3H₂ → W + 3H₂O"
        ),
        ChemicalElement(
            75, "Re", "Rhenium", 186.21, "186.21", true, "[Xe] 4f¹⁴ 5d⁵ 6s²", 6, 7, 6, 7,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+4, +7", "Solid", 188, 760.0, 1.90, 3459.0, 5869.0,
            "One of the rarest and highest-melting metals; used in jet turbine superalloys and reforming catalysts.",
            "Forms Re₂Cl₈²⁻ — the first characterized quadruple metal-metal bond (σ + 2π + δ).",
            "ReO₄⁻ is far less oxidizing than MnO₄⁻ (higher oxidation states stabilize down d-block groups).",
            false, "",
            "2Re + 7F₂ → 2ReF₇"
        ),
        ChemicalElement(
            76, "Os", "Osmium", 190.23, "190.23", true, "[Xe] 4f¹⁴ 5d⁶ 6s²", 6, 8, 6, 8,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+4, +6, +8", "Solid", 185, 840.0, 2.20, 3306.0, 5285.0,
            "DENSEST naturally occurring element (22.59 g/cm³); hard brittle blue-white platinum-group metal.",
            "Forms volatile tetrahedral OsO₄ (+8 oxidation state — highest common oxidation state in periodic table), used for syn-dihydroxylation of alkenes.",
            "JEE FACT: Os (and Ru) achieve +8 oxidation state in OsO₄ / RuO₄; Os is densest element.",
            false, "",
            "Os + 2O₂ → OsO₄; Alkene + OsO₄/NaHSO₃ → syn-1,2-diol"
        ),
        ChemicalElement(
            77, "Ir", "Iridium", 192.22, "192.22", true, "[Xe] 4f¹⁴ 5d⁷ 6s²", 6, 9, 6, 9,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+3, +4", "Solid", 180, 880.0, 2.20, 2719.0, 4701.0,
            "Most corrosion-resistant metal (insoluble even in aqua regia); second densest element (22.56 g/cm³).",
            "Abundant in the K–Pg boundary clay layer (asteroid impact signature); IrO₄⁺ reaches +9 in gas phase.",
            "Used in spark plug tips and Pt-Ir standard meter/kilogram alloys.",
            false, "",
            "Resistant to aqua regia at room temperature."
        ),
        ChemicalElement(
            78, "Pt", "Platinum", 195.08, "195.08", true, "[Xe] 4f¹⁴ 5d⁹ 6s¹", 6, 10, 6, 10,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +4", "Solid", 177, 870.0, 2.28, 2041.4, 4098.0,
            "Dense malleable precious noble metal; dissolves in aqua regia forming H₂[PtCl₆].",
            "Cisplatin cis-[Pt(NH₃)₂Cl₂] (square planar, dsp²) is a landmark anticancer drug; Pt gauze catalyzes Ostwald process.",
            "CLASSIC EXCEPTION: [Xe] 4f¹⁴ 5d⁹ 6s¹ (compare Ni 3d⁸ 4s², Pd 4d¹⁰ 5s⁰, Pt 5d⁹ 6s¹ — all 3 Group 10 elements differ!).",
            true, "Electronic configuration exception: [Xe] 4f¹⁴ 5d⁹ 6s¹.",
            "3Pt + 4HNO₃ + 18HCl → 3H₂[PtCl₆] + 4NO + 8H₂O"
        ),
        ChemicalElement(
            79, "Au", "Gold", 196.97, "196.97", true, "[Xe] 4f¹⁴ 5d¹⁰ 6s¹", 6, 11, 6, 11,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+1, +3", "Solid", 174, 890.1, 2.54, 1337.33, 3129.0,
            "Most malleable & ductile metal; distinctive yellow color arises from relativistic contraction of 6s–5d band gap!",
            "Highest electronegativity among metals (2.54); dissolves in aqua regia to H[AuCl₄] and in NaCN/O₂ to [Au(CN)₂]⁻.",
            "CLASSIC EXCEPTION: [Xe] 4f¹⁴ 5d¹⁰ 6s¹; forms CsAu (auride ion Au⁻) due to high electron affinity.",
            true, "Electronic configuration exception: [Xe] 4f¹⁴ 5d¹⁰ 6s¹.",
            "Au + HNO₃ + 4HCl → H[AuCl₄] + NO + 2H₂O"
        ),
        ChemicalElement(
            80, "Hg", "Mercury", 200.59, "200.59", true, "[Xe] 4f¹⁴ 5d¹⁰ 6s²", 6, 12, 6, 12,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+1, +2", "Liquid", 171, 1007.1, 2.00, 234.32, 629.88,
            "ONLY metallic element that is liquid at room temperature (m.p. -38.8 °C) due to relativistic 6s² inertness.",
            "Mercury(I) exists as dimeric Hg₂²⁺ (metal-metal bond, diamagnetic); forms amalgams with most metals except Fe, Pt.",
            "Not a true transition metal (5d¹⁰); Nessler's reagent K₂[HgI₄] detects NH₃/NH₄⁺.",
            false, "Liquid metal due to relativistic contraction of 6s²; Hg(I) is dimeric Hg₂²⁺.",
            "HgS + O₂ → Hg + SO₂; 2HgCl₂ + SnCl₂ → Hg₂Cl₂↓ + SnCl₄"
        ),
        ChemicalElement(
            81, "Tl", "Thallium", 204.38, "204.38", true, "[Xe] 4f¹⁴ 5d¹⁰ 6s² 6p¹", 6, 13, 6, 13,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+1, +3", "Solid", 156, 589.4, 1.62, 577.0, 1746.0,
            "Soft heavy toxic metal; green spectral line (Greek 'thallos' = green shoot).",
            "INERT PAIR EFFECT STAR: Tl⁺ is MUCH more stable than Tl³⁺ (TlCl₃ is a strong oxidizer; TlI₃ is actually Tl⁺(I₃⁻)!).",
            "JEE CLASSIC: IE₁(Tl) > IE₁(In) due to lanthanoid contraction; TlI₃ contains Tl(+1) and linear I₃⁻ ion!",
            false, "Inert pair effect makes +1 far more stable than +3; IE₁(Tl) > IE₁(In).",
            "Tl₂O + H₂O → 2TlOH (strong base similar to KOH)"
        ),
        ChemicalElement(
            82, "Pb", "Lead", 207.2, "207.2", true, "[Xe] 4f¹⁴ 5d¹⁰ 6s² 6p²", 6, 14, 6, 14,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+2, +4", "Solid", 154, 715.6, 2.33, 600.61, 2022.0,
            "Dense, soft, malleable bluish-gray metal; end-product of radioactive decay chains; used in lead-acid batteries.",
            "Inert pair effect makes Pb²⁺ far more stable than Pb⁴⁺; PbO₂ is a powerful oxidizing agent; PbI₄ does not exist.",
            "IE₁(Pb) > IE₁(Sn) due to lanthanoid contraction; Red lead Pb₃O₄ = 2PbO·PbO₂ (mixed +2/+4 oxide).",
            false, "Inert pair effect (+2 > +4); IE₁(Pb) > IE₁(Sn).",
            "Pb + PbO₂ + 2H₂SO₄ ⇌ 2PbSO₄ + 2H₂O (Lead storage battery)"
        ),
        ChemicalElement(
            83, "Bi", "Bismuth", 208.98, "208.98", true, "[Xe] 4f¹⁴ 5d¹⁰ 6s² 6p³", 6, 15, 6, 15,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+3, +5", "Solid", 143, 703.0, 2.02, 544.7, 1837.0,
            "Brittle metal with iridescent hopper crystals; strongly diamagnetic; virtually stable (t½ ≈ 1.9×10¹⁹ yr).",
            "Inert pair effect: Bi³⁺ is strongly favored; only well-characterized Bi(V) halide is BiF₅ (fierce oxidizer).",
            "Bi₂O₃ is basic (Group 15 oxide trend: acidic → amphoteric → basic); BiH₃ is least stable pnictogen hydride.",
            false, "Strong inert pair effect (+3 >> +5).",
            "BiCl₃ + H₂O ⇌ BiOCl↓ + 2HCl"
        ),
        ChemicalElement(
            84, "Po", "Polonium", 209.0, "[209]", false, "[Xe] 4f¹⁴ 5d¹⁰ 6s² 6p⁴", 6, 16, 6, 16,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+2, +4", "Solid", 135, 812.1, 2.00, 527.0, 1235.0,
            "Rare highly radioactive alpha-emitting metal discovered by Marie & Pierre Curie (1898); simple cubic crystal.",
            "More metallic than Te; exhibits +2 and +4 oxidation states.",
            "Radioactive — mass number notation [209] (no standard atomic weight).",
            false, "No standard atomic weight — shown as [209].",
            "Dissolves in dilute acids forming pink Po²⁺ solutions."
        ),
        ChemicalElement(
            85, "At", "Astatine", 210.0, "[210]", false, "[Xe] 4f¹⁴ 5d¹⁰ 6s² 6p⁵", 6, 17, 6, 17,
            ElementBlock.P, ElementCategory.HALOGEN, "-1, +1", "Solid", 127, 899.0, 2.20, 575.0, 610.0,
            "Rarest naturally occurring element in Earth's crust; radioactive heaviest halogen (longest t½ = 8.1 h for ²¹⁰At).",
            "Shows metalloid/halogen borderline behavior; studied for targeted alpha radiotherapy (²¹¹At).",
            "Radioactive — mass number notation [210].",
            false, "No standard atomic weight — shown as [210].",
            "Coprecipitates with AgI as AgAt."
        ),
        ChemicalElement(
            86, "Rn", "Radon", 222.0, "[222]", false, "[Xe] 4f¹⁴ 5d¹⁰ 6s² 6p⁶", 6, 18, 6, 18,
            ElementBlock.P, ElementCategory.NOBLE_GAS, "0, +2", "Gas", 120, 1037.0, 2.20, 202.0, 211.5,
            "Heavy radioactive noble gas produced by alpha decay of Radium-226; absent from normal atmosphere.",
            "Lower IE₁ than Xe; forms nonvolatile RnF₂ with fluorine, though radiolysis limits study.",
            "²²⁶Ra → ²²²Rn + ⁴He; radioactive — mass number notation [222].",
            false, "No standard atomic weight — shown as [222].",
            "Rn + F₂ → RnF₂ (trace radiochemical scale)"
        ),
        ChemicalElement(
            87, "Fr", "Francium", 223.0, "[223]", false, "[Rn] 7s¹", 7, 1, 7, 1,
            ElementBlock.S, ElementCategory.ALKALI_METAL, "+1", "Solid", 348, 380.0, 0.70, 300.0, 950.0,
            "Extremely rare, intensely radioactive alkali metal (²²³Fr t½ = 22 minutes).",
            "Relativistic contraction slightly raises IE₁(Fr) (380 kJ/mol) above Cs (375.7 kJ/mol)!",
            "JEE INSIGHT: Cs has slightly lower IE₁ than Fr due to relativistic 7s orbital stabilization.",
            false, "Relativistic effect makes IE₁(Fr) slightly > IE₁(Cs); mass number [223].",
            "Predicted to react violently with water like Cs."
        ),
        ChemicalElement(
            88, "Ra", "Radium", 226.0, "[226]", false, "[Rn] 7s²", 7, 2, 7, 2,
            ElementBlock.S, ElementCategory.ALKALINE_EARTH_METAL, "+2", "Solid", 283, 509.3, 0.90, 973.0, 2010.0,
            "Radioactive luminescent silvery alkaline earth metal isolated from pitchblende by Marie & Pierre Curie.",
            "Chemically resembles Barium; forms insoluble RaSO₄; crimson-red flame.",
            "IE₁(Ra) > IE₁(Ba) due to relativistic 7s contraction; mass number [226].",
            false, "No standard atomic weight — shown as [226].",
            "²²⁶Ra → ²²²Rn + ⁴He"
        ),
        ChemicalElement(
            89, "Ac", "Actinium", 227.0, "[227]", false, "[Rn] 6d¹ 7s²", 7, null, 10, 4,
            ElementBlock.F, ElementCategory.ACTINOID, "+3", "Solid", 195, 499.0, 1.10, 1323.0, 3471.0,
            "Radioactive silvery metal glowing pale blue in the dark; prototype of the actinoid series.",
            "Exhibits +3 oxidation state (Ac³⁺); chemically similar to Lanthanum.",
            "Ground state [Rn] 6d¹ 7s² (no 5f electron yet); mass number [227].",
            true, "Electronic configuration exception: [Rn] 6d¹ 7s² (zero 5f electrons).",
            "2Ac + 6H₂O → 2Ac(OH)₃ + 3H₂"
        ),
        ChemicalElement(
            90, "Th", "Thorium", 232.04, "232.04", true, "[Rn] 6d² 7s²", 7, null, 10, 5,
            ElementBlock.F, ElementCategory.ACTINOID, "+4", "Solid", 180, 587.0, 1.30, 2023.0, 5061.0,
            "Weakly radioactive actinoid abundant in monazite sands (Kerala, India); fertile nuclear fuel (²³²Th → ²³³U).",
            "Predominantly +4 (ThO₂ has extremely high melting point, 3663 K).",
            "CLASSIC EXCEPTION: [Rn] 6d² 7s² (ZERO 5f electrons!). Has an IUPAC standard atomic weight (232.04 u) despite radioactivity!",
            true, "Configuration exception: [Rn] 6d² 7s² (no 5f electrons). Has standard atomic weight 232.04.",
            "Th + 2O₂ → ThO₂"
        ),
        ChemicalElement(
            91, "Pa", "Protactinium", 231.04, "231.04", true, "[Rn] 5f² 6d¹ 7s²", 7, null, 10, 6,
            ElementBlock.F, ElementCategory.ACTINOID, "+4, +5", "Solid", 180, 568.0, 1.50, 1841.0, 4300.0,
            "Dense, toxic radioactive silvery actinoid; intermediate in uranium decay series.",
            "Stable +5 oxidation state; first actinoid with ground-state 5f electrons.",
            "Configuration exception: [Rn] 5f² 6d¹ 7s². One of three actinoids (Th, Pa, U) with IUPAC standard atomic weight!",
            true, "Electronic configuration exception: [Rn] 5f² 6d¹ 7s².",
            "2Pa + 5F₂ → 2PaF₅"
        ),
        ChemicalElement(
            92, "U", "Uranium", 238.03, "238.03", true, "[Rn] 5f³ 6d¹ 7s²", 7, null, 10, 7,
            ElementBlock.F, ElementCategory.ACTINOID, "+3, +4, +5, +6", "Solid", 175, 597.6, 1.38, 1405.3, 4404.0,
            "Dense silvery radioactive metal; ²³⁵U (0.72%) undergoes thermal neutron fission; UF₆ used in isotope enrichment.",
            "Wide variable oxidation states (+3 to +6, linear uranyl UO₂²⁺) because 5f, 6d, and 7s energies are very close!",
            "Configuration exception: [Rn] 5f³ 6d¹ 7s². Has standard atomic weight (238.03 u).",
            true, "Electronic configuration exception: [Rn] 5f³ 6d¹ 7s².",
            "UO₂ + 4HF → UF₄ + 2H₂O; UF₄ + F₂ → UF₆"
        ),
        ChemicalElement(
            93, "Np", "Neptunium", 237.0, "[237]", false, "[Rn] 5f⁴ 6d¹ 7s²", 7, null, 10, 8,
            ElementBlock.F, ElementCategory.ACTINOID, "+3, +4, +5, +6, +7", "Solid", 175, 604.5, 1.36, 917.0, 4273.0,
            "First transuranium (synthetic) element; dense silvery radioactive actinoid.",
            "Exhibits maximum actinoid oxidation state of +7 (along with Pu).",
            "Configuration exception: [Rn] 5f⁴ 6d¹ 7s²; actinoids show greater oxidation-state range than lanthanoids.",
            true, "Electronic configuration exception: [Rn] 5f⁴ 6d¹ 7s².",
            "Forms NpO₂⁺ and NpO₂²⁺ oxocations."
        ),
        ChemicalElement(
            94, "Pu", "Plutonium", 244.0, "[244]", false, "[Rn] 5f⁶ 7s²", 7, null, 10, 9,
            ElementBlock.F, ElementCategory.ACTINOID, "+3, +4, +5, +6, +7", "Solid", 175, 584.7, 1.28, 912.5, 3505.0,
            "Complex radioactive metal with six solid allotropes; ²³⁹Pu is fissile nuclear fuel and ²³⁸Pu powers deep-space RTGs.",
            "Four oxidation states (+3, +4, +5, +6) can coexist simultaneously in aqueous acid; reaches +7 in alkaline media.",
            "Actinoid contraction is greater from element to element than lanthanoid contraction due to poorer 5f shielding.",
            false, "No standard atomic weight — shown as [244].",
            "Pu + O₂ → PuO₂"
        ),
        ChemicalElement(
            95, "Am", "Americium", 243.0, "[243]", false, "[Rn] 5f⁷ 7s²", 7, null, 10, 10,
            ElementBlock.F, ElementCategory.ACTINOID, "+3, +4, +5, +6", "Solid", 175, 578.0, 1.30, 1449.0, 2880.0,
            "Silvery radioactive transuranic metal; ²⁴¹Am is used in household ionization smoke detectors.",
            "Half-filled 5f⁷ configuration analogous to Europium; +3 becomes dominant from Am onwards.",
            "Later actinoids behave much more like lanthanoids (dominant +3 state).",
            false, "",
            "AmO₂ + 4HCl → AmCl₃ + ½Cl₂ + 2H₂O"
        ),
        ChemicalElement(
            96, "Cm", "Curium", 247.0, "[247]", false, "[Rn] 5f⁷ 6d¹ 7s²", 7, null, 10, 11,
            ElementBlock.F, ElementCategory.ACTINOID, "+3, +4", "Solid", 176, 581.0, 1.30, 1613.0, 3383.0,
            "Hard dense silvery radioactive actinoid; ²⁴⁴Cm powers Mars rover alpha-particle X-ray spectrometers.",
            "Analogous to Gadolinium (4f⁷ 5d¹ 6s²): Cm adopts [Rn] 5f⁷ 6d¹ 7s² to preserve half-filled 5f⁷!",
            "CLASSIC EXCEPTION: [Rn] 5f⁷ 6d¹ 7s² (mirroring Gd in lanthanoids).",
            true, "Electronic configuration exception: [Rn] 5f⁷ 6d¹ 7s² (half-filled 5f⁷ stability).",
            "2Cm + 3F₂ → 2CmF₃"
        ),
        ChemicalElement(
            97, "Bk", "Berkelium", 247.0, "[247]", false, "[Rn] 5f⁹ 7s²", 7, null, 10, 12,
            ElementBlock.F, ElementCategory.ACTINOID, "+3, +4", "Solid", 176, 601.0, 1.30, 1259.0, 2900.0,
            "Synthetic transuranium actinoid named after Berkeley, California; used as target to synthesize Tennessine (Z=117).",
            "Exhibits +3 and +4 (Bk⁴⁺ reaches half-filled 5f⁷, analogous to Tb⁴⁺).",
            "Radioactive — mass number notation [247].",
            false, "",
            "Bk³⁺ oxidizes readily to Bk⁴⁺ with strong oxidants."
        ),
        ChemicalElement(
            98, "Cf", "Californium", 251.0, "[251]", false, "[Rn] 5f¹⁰ 7s²", 7, null, 10, 13,
            ElementBlock.F, ElementCategory.ACTINOID, "+3", "Solid", 176, 608.0, 1.30, 1173.0, 1743.0,
            "Intense neutron emitter (²⁵²Cf undergoes spontaneous fission); used for nuclear reactor startup and gold/coal analysis.",
            "Dominantly +3; also shows +2 in solid halides.",
            "Target element used with ⁴⁸Ca beam to synthesize Oganesson (Z=118).",
            false, "",
            "CfCl₃ + ½H₂ → CfCl₂ + HCl (high temp)"
        ),
        ChemicalElement(
            99, "Es", "Einsteinium", 252.0, "[252]", false, "[Rn] 5f¹¹ 7s²", 7, null, 10, 14,
            ElementBlock.F, ElementCategory.ACTINOID, "+3", "Solid", 176, 619.0, 1.30, 1133.0, 1269.0,
            "Synthetic radioactive actinoid discovered in 1952 thermonuclear test debris; named after Albert Einstein.",
            "Predominantly +3; glows blue due to intense self-irradiation.",
            "Radioactive — mass number notation [252].",
            false, "",
            "Forms Es₂O₃ and EsCl₃."
        ),
        ChemicalElement(
            100, "Fm", "Fermium", 257.0, "[257]", false, "[Rn] 5f¹² 7s²", 7, null, 10, 15,
            ElementBlock.F, ElementCategory.ACTINOID, "+3", "Solid", 176, 627.0, 1.30, 1800.0, null,
            "Heaviest element producible by neutron bombardment of lighter elements; named after Enrico Fermi.",
            "Shows +3 and increasingly stable +2 state in solution.",
            "IUPAC systematic name for Z=100 is Unnilnilium (Unn); official name Fermium.",
            false, "",
            "Studied only in trace sub-microgram quantities."
        ),
        ChemicalElement(
            101, "Md", "Mendelevium", 258.0, "[258]", false, "[Rn] 5f¹³ 7s²", 7, null, 10, 16,
            ElementBlock.F, ElementCategory.ACTINOID, "+2, +3", "Solid", 176, 635.0, 1.30, 1100.0, null,
            "Synthetic actinoid named in honor of Dmitri Mendeleev; produced atom-by-atom via alpha bombardment of Es.",
            "Shows both +3 and relatively stable +2 oxidation states.",
            "NCERT IUPAC Nomenclature Rule: Z=101 provisional name Unnilunium (Unu) → Mendelevium (Md).",
            false, "",
            "Md³⁺ readily reduced to Md²⁺ in aqueous solution."
        ),
        ChemicalElement(
            102, "No", "Nobelium", 259.0, "[259]", false, "[Rn] 5f¹⁴ 7s²", 7, null, 10, 17,
            ElementBlock.F, ElementCategory.ACTINOID, "+2, +3", "Solid", 176, 642.0, 1.30, 1100.0, null,
            "Synthetic actinoid named after Alfred Nobel; complete 5f¹⁴ subshell.",
            "UNIQUE ACTINOID: +2 (No²⁺, 5f¹⁴) is MORE stable than +3 in aqueous solution!",
            "JEE FACT: Unlike most actinoids (+3), Nobelium prefers +2 because of its closed 5f¹⁴ shell. IUPAC provisional: Unnilbium (Unb).",
            false, "No²⁺ (5f¹⁴) is more stable than No³⁺ in aqueous solution.",
            "Requires strong oxidizing agents to oxidize No²⁺ to No³⁺."
        ),
        ChemicalElement(
            103, "Lr", "Lawrencium", 266.0, "[266]", false, "[Rn] 5f¹⁴ 7s² 7p¹", 7, null, 10, 18,
            ElementBlock.F, ElementCategory.ACTINOID, "+3", "Solid", 171, 470.0, 1.30, 1900.0, null,
            "Final element of the actinoid series; named after Ernest O. Lawrence (inventor of cyclotron).",
            "Forms Lr³⁺ in aqueous solution; experimentally verified very low first ionisation enthalpy (470 kJ/mol).",
            "RELATIVISTIC EXCEPTION: Ground state is [Rn] 5f¹⁴ 7s² 7p¹ (NOT 6d¹ 7s²) due to relativistic stabilization of 7p₁/₂! Provisional: Unniltrium (Unt).",
            true, "Relativistic configuration exception: [Rn] 5f¹⁴ 7s² 7p¹ (7p₁/₂ lower than 6d).",
            "Exhibits trivalent Lr³⁺ chemistry."
        ),
        ChemicalElement(
            104, "Rf", "Rutherfordium", 267.0, "[267]", false, "[Rn] 5f¹⁴ 6d² 7s²", 7, 4, 7, 4,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+4", "Solid", null, 580.0, null, null, null,
            "First transactinoid (superheavy) 6d element; named after Ernest Rutherford.",
            "Chemically behaves as a Group 4 homologue of Zr and Hf (+4 halides RfCl₄).",
            "NCERT Z>100 Rule: Unnilquadium (Unq) → Rutherfordium (Rf).",
            false, "",
            "Forms volatile RfCl₄ in gas-phase chromatography."
        ),
        ChemicalElement(
            105, "Db", "Dubnium", 268.0, "[268]", false, "[Rn] 5f¹⁴ 6d³ 7s²", 7, 5, 7, 5,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+5", "Solid", null, 665.0, null, null, null,
            "Synthetic Group 5 transactinoid named after Dubna (JINR, Russia).",
            "Predominantly +5 oxidation state, resembling Nb and Ta.",
            "IUPAC provisional name: Unnilpentium (Unp) → Dubnium (Db).",
            false, "",
            "Forms pentahalides DbCl₅ / DbBr₅ in single-atom experiments."
        ),
        ChemicalElement(
            106, "Sg", "Seaborgium", 269.0, "[269]", false, "[Rn] 5f¹⁴ 6d⁴ 7s²", 7, 6, 7, 6,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+6", "Solid", null, 757.0, null, null, null,
            "Synthetic Group 6 transactinoid named after Glenn T. Seaborg (only person living when named).",
            "Forms volatile SgO₂Cl₂ and hexacarbonyl Sg(CO)₆ like Mo and W.",
            "IUPAC provisional name: Unnilhexium (Unh) → Seaborgium (Sg).",
            false, "",
            "Sg + 6CO → Sg(CO)₆ (gas-phase verification)"
        ),
        ChemicalElement(
            107, "Bh", "Bohrium", 270.0, "[270]", false, "[Rn] 5f¹⁴ 6d⁵ 7s²", 7, 7, 7, 7,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+7", "Solid", null, 740.0, null, null, null,
            "Synthetic Group 7 transactinoid named after Niels Bohr.",
            "Forms volatile oxytrichloride BhO₃Cl analogous to ReO₃Cl (+7 state).",
            "IUPAC provisional name: Unnilseptium (Uns) → Bohrium (Bh).",
            false, "",
            "Verified Group 7 homology via BhO₃Cl volatility."
        ),
        ChemicalElement(
            108, "Hs", "Hassium", 277.0, "[277]", false, "[Rn] 5f¹⁴ 6d⁶ 7s²", 7, 8, 7, 8,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+8", "Solid", null, 730.0, null, null, null,
            "Synthetic Group 8 transactinoid named after the German state of Hesse (GSI Darmstadt).",
            "Forms volatile tetroxide HsO₄ (+8 oxidation state), confirming Group 8 homology with OsO₄.",
            "IUPAC provisional name: Unniloctium (Uno) → Hassium (Hs).",
            false, "",
            "Hs + 2O₂ → HsO₄"
        ),
        ChemicalElement(
            109, "Mt", "Meitnerium", 278.0, "[278]", false, "[Rn] 5f¹⁴ 6d⁷ 7s²", 7, 9, 7, 9,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+3, +6", "Solid", null, 800.0, null, null, null,
            "Synthetic Group 9 superheavy element named after Lise Meitner (co-discoverer of nuclear fission).",
            "Predicted to behave as a noble metal homologous to Iridium.",
            "IUPAC provisional name: Unnilennium (Une) → Meitnerium (Mt).",
            false, "",
            "Too short-lived for bulk chemical study (t½ ≈ 4.5 s for ²⁷⁸Mt)."
        ),
        ChemicalElement(
            110, "Ds", "Darmstadtium", 281.0, "[281]", false, "[Rn] 5f¹⁴ 6d⁸ 7s²", 7, 10, 7, 10,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +4", "Solid", null, 960.0, null, null, null,
            "Synthetic Group 10 superheavy element named after Darmstadt, Germany.",
            "Predicted noble metal similar to Platinum; relativistic effects favor 6d⁸ 7s² over 6d⁹ 7s¹.",
            "IUPAC provisional name: Ununnilium (Uun) → Darmstadtium (Ds).",
            false, "",
            "Predicted extremely high density and noble-metal inertness."
        ),
        ChemicalElement(
            111, "Rg", "Roentgenium", 282.0, "[282]", false, "[Rn] 5f¹⁴ 6d⁹ 7s²", 7, 11, 7, 11,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+3", "Solid", null, 1020.0, null, null, null,
            "Synthetic Group 11 superheavy element named after Wilhelm Röntgen (X-rays).",
            "Predicted coinage metal homologue of Gold; relativistic effects strongly stabilize 7s².",
            "IUPAC provisional name: Unununium (Uuu) → Roentgenium (Rg).",
            false, "",
            "Predicted to favor +3 oxidation state like Au."
        ),
        ChemicalElement(
            112, "Cn", "Copernicium", 285.0, "[285]", false, "[Rn] 5f¹⁴ 6d¹⁰ 7s²", 7, 12, 7, 12,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2", "Gas", null, 1155.0, null, null, null,
            "Synthetic Group 12 superheavy element named after Nicolaus Copernicus; closes the 6d transition series.",
            "Extreme relativistic contraction of 7s² makes Cn extraordinarily volatile — predicted liquid or gas at room temp!",
            "IUPAC provisional name: Ununbium (Uub) → Copernicium (Cn).",
            false, "",
            "Weakly adsorbs onto gold surfaces, showing noble-gas-like volatility."
        ),
        ChemicalElement(
            113, "Nh", "Nihonium", 286.0, "[286]", false, "[Rn] 5f¹⁴ 6d¹⁰ 7s² 7p¹", 7, 13, 7, 13,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+1", "Solid", null, 704.9, null, null, null,
            "First element discovered in Asia (RIKEN, Japan); named from 'Nihon' (Japan).",
            "Heaviest Group 13 element; strong relativistic inert pair effect predicts +1 dominance.",
            "NEET/JEE QUESTION: IUPAC provisional name Ununtrium (Uut) → Nihonium (Nh).",
            false, "",
            "Predicted to form NhOH and NhCl."
        ),
        ChemicalElement(
            114, "Fl", "Flerovium", 289.0, "[289]", false, "[Rn] 5f¹⁴ 6d¹⁰ 7s² 7p²", 7, 14, 7, 14,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+2", "Solid", null, 823.9, null, null, null,
            "Synthetic Group 14 superheavy element named after Flerov Laboratory (Dubna); near predicted island of stability.",
            "Relativistic spin-orbit splitting closes 7p₁/₂ subshell, giving volatile quasi-noble-gas behavior.",
            "IUPAC provisional name: Ununquadium (Uuq) → Flerovium (Fl).",
            false, "",
            "Shows very weak interaction with gold detectors."
        ),
        ChemicalElement(
            115, "Mc", "Moscovium", 290.0, "[290]", false, "[Rn] 5f¹⁴ 6d¹⁰ 7s² 7p³", 7, 15, 7, 15,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+1, +3", "Solid", null, 538.0, null, null, null,
            "Synthetic Group 15 superheavy element named after Moscow Oblast.",
            "Predicted metallic pnictogen with stable +1 state due to relativistic 7p₁/₂ pair.",
            "IUPAC provisional name: Ununpentium (Uup) → Moscovium (Mc).",
            false, "",
            "Decays rapidly via alpha emission to Nihonium."
        ),
        ChemicalElement(
            116, "Lv", "Livermorium", 293.0, "[293]", false, "[Rn] 5f¹⁴ 6d¹⁰ 7s² 7p⁴", 7, 16, 7, 16,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+2", "Solid", null, 663.9, null, null, null,
            "Synthetic Group 16 superheavy element named after Lawrence Livermore National Laboratory.",
            "Heaviest chalcogen homologue of Polonium; predicted dominant +2 oxidation state.",
            "IUPAC provisional name: Ununhexium (Uuh) → Livermorium (Lv).",
            false, "",
            "Short half-life (~53 ms for ²⁹³Lv)."
        ),
        ChemicalElement(
            117, "Ts", "Tennessine", 294.0, "[294]", false, "[Rn] 5f¹⁴ 6d¹⁰ 7s² 7p⁵", 7, 17, 7, 17,
            ElementBlock.P, ElementCategory.HALOGEN, "-1, +1, +3", "Solid", null, 742.9, null, null, null,
            "Second-heaviest known element; named after Tennessee (ORNL/Vanderbilt/UT).",
            "Group 17 member, though relativistic effects predict semimetallic/metallic character rather than typical halogen.",
            "NEET/JEE QUESTION: IUPAC provisional name Ununseptium (Uus) → Tennessine (Ts).",
            false, "",
            "Synthesized by bombarding ²⁴⁹Bk with ⁴⁸Ca."
        ),
        ChemicalElement(
            118, "Og", "Oganesson", 294.0, "[294]", false, "[Rn] 5f¹⁴ 6d¹⁰ 7s² 7p⁶", 7, 18, 7, 18,
            ElementBlock.P, ElementCategory.NOBLE_GAS, "0, +2, +4", "Solid", null, 860.0, null, null, null,
            "Heaviest known element completing Period 7; named after nuclear physicist Yuri Oganessian.",
            "Group 18 member, yet strong relativistic effects predict Og is a polarizable solid semiconductor at room temperature rather than an inert gas!",
            "NEET/JEE QUESTION: IUPAC provisional name Ununoctium (Uuo) → Oganesson (Og). Completes Period 7.",
            false, "Relativistic effects predict solid state & nonzero electron affinity despite Group 18 placement.",
            "Synthesized via ²⁴⁹Cf + ⁴⁸Ca → ²⁹⁴Og + 3n."
        )
    )
}
