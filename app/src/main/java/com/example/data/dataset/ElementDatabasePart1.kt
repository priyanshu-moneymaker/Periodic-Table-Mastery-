package com.example.data.dataset

import com.example.data.model.ChemicalElement
import com.example.data.model.ElementBlock
import com.example.data.model.ElementCategory

/**
 * Verified IUPAC elements 1 (Hydrogen) through 60 (Neodymium).
 * Standard atomic weights follow IUPAC CIAAW 2021 conventional values; elements without a standard
 * atomic weight use bracketed mass numbers of the longest-lived isotope (e.g. Tc [98]).
 */
internal object ElementDatabasePart1 {
    val elements: List<ChemicalElement> = listOf(
        ChemicalElement(
            1, "H", "Hydrogen", 1.008, "1.008", true, "1s¹", 1, 1, 1, 1,
            ElementBlock.S, ElementCategory.REACTIVE_NONMETAL, "-1, +1", "Gas", 53, 1312.0, 2.20, 14.01, 20.28,
            "Colorless, odorless, lightest gas; diatomic H₂; low boiling point (20.28 K).",
            "Resembles both Group 1 (1s¹ → H⁺) and Group 17 (gains 1e⁻ → H⁻). Forms covalent, ionic & metallic hydrides.",
            "Unique position in periodic table; isotopes ¹H (Protium), ²H (Deuterium), ³H (Tritium, radioactive β⁻ emitter).",
            false, "Placed above Group 1 by convention, yet chemically distinct from alkali metals.",
            "2H₂ + O₂ → 2H₂O; NaH + H₂O → NaOH + H₂↑"
        ),
        ChemicalElement(
            2, "He", "Helium", 4.0026, "4.0026", true, "1s²", 1, 18, 1, 18,
            ElementBlock.S, ElementCategory.NOBLE_GAS, "0", "Gas", 31, 2372.3, null, 0.95, 4.22,
            "Lightest noble gas; lowest boiling point of any element; exhibits superfluidity below 2.17 K.",
            "Chemically inert closed 1s² shell; highest first ionisation enthalpy (2372.3 kJ/mol) of all elements.",
            "Technically an s-block element (1s²) placed in Group 18 due to noble gas chemical inertness.",
            false, "s-block electron configuration (1s²) placed atop p-block Group 18.",
            "Forms no stable neutral chemical compounds under standard conditions."
        ),
        ChemicalElement(
            3, "Li", "Lithium", 6.94, "6.94", true, "[He] 2s¹", 2, 1, 2, 1,
            ElementBlock.S, ElementCategory.ALKALI_METAL, "+1", "Solid", 167, 520.2, 0.98, 453.65, 1603.0,
            "Lightest solid metal (0.534 g/cm³); highest melting point among alkali metals; crimson red flame.",
            "Strongest reducing agent in aqueous solution (E° = -3.04 V) due to very high hydration enthalpy of small Li⁺.",
            "Shows diagonal relationship with Mg; only alkali metal forming nitride (Li₃N) directly with N₂; forms normal oxide Li₂O.",
            false, "Anomalous covalent character of LiCl (soluble in pyridine/ethanol) and thermal decomposition of Li₂CO₃.",
            "4Li + O₂ → 2Li₂O; 6Li + N₂ → 2Li₃N; 2LiNO₃ → Li₂O + 2NO₂ + ½O₂"
        ),
        ChemicalElement(
            4, "Be", "Beryllium", 9.0122, "9.0122", true, "[He] 2s²", 2, 2, 2, 2,
            ElementBlock.S, ElementCategory.ALKALINE_EARTH_METAL, "+2", "Solid", 112, 899.5, 1.57, 1560.0, 2742.0,
            "Hard, lightweight, brittle steel-gray metal; gives no characteristic Bunsen flame color (high IE).",
            "Amphoteric BeO and Be(OH)₂; forms covalent polymeric BeCl₂ with 3c-2e/chloro-bridged chains.",
            "IE₁(Be) > IE₁(B) due to penetrating fully-filled 2s² subshell; diagonal relationship with Aluminium (Al).",
            false, "Higher IE₁ than Boron; Be²⁺ cannot exceed coordination number 4 (no d-orbitals).",
            "Be + 2NaOH + 2H₂O → Na₂[Be(OH)₄] + H₂↑; Be₂C + 4H₂O → 2Be(OH)₂ + CH₄"
        ),
        ChemicalElement(
            5, "B", "Boron", 10.81, "10.81", true, "[He] 2s² 2p¹", 2, 13, 2, 13,
            ElementBlock.P, ElementCategory.METALLOID, "+3", "Solid", 87, 800.6, 2.04, 2349.0, 4200.0,
            "Extremely hard black crystalline metalloid; high melting point due to icosahedral B₁₂ lattice.",
            "Electron-deficient covalent compounds (BF₃ Lewis acid, B₂H₆ with 3c-2e banana bonds); H₃BO₃ is weak monobasic Lewis acid.",
            "Diagonal relationship with Silicon; back-bonding reduces Lewis acidity order: BF₃ < BCl₃ < BBr₃ < BI₃.",
            false, "IE₁(B) < IE₁(Be) because removing a 2p¹ electron is easier than a penetrating 2s² electron.",
            "B₂H₆ + 6H₂O → 2H₃BO₃ + 6H₂; H₃BO₃ + H₂O ⇌ [B(OH)₄]⁻ + H⁺"
        ),
        ChemicalElement(
            6, "C", "Carbon", 12.011, "12.011", true, "[He] 2s² 2p²", 2, 14, 2, 14,
            ElementBlock.P, ElementCategory.REACTIVE_NONMETAL, "-4 to +4", "Solid", 67, 1086.5, 2.55, 3823.0, 4098.0,
            "Allotropes: Diamond (sp³, insulator, hardest), Graphite (sp², conductor, lubricant), Fullerenes (C₆₀).",
            "Maximum catenation due to high C–C bond enthalpy (348 kJ/mol) and pπ–pπ multiple bonding.",
            "CO is neutral oxide, CO₂ is acidic; CCl₄ resists hydrolysis due to absence of vacant d-orbitals.",
            false, "",
            "C + O₂ → CO₂; CaC₂ + 2H₂O → Ca(OH)₂ + C₂H₂"
        ),
        ChemicalElement(
            7, "N", "Nitrogen", 14.007, "14.007", true, "[He] 2s² 2p³", 2, 15, 2, 15,
            ElementBlock.P, ElementCategory.REACTIVE_NONMETAL, "-3 to +5", "Gas", 56, 1402.3, 3.04, 63.15, 77.36,
            "Colorless, inert diatomic gas (78% of atmosphere); strong N≡N triple bond (941.4 kJ/mol).",
            "Cannot form pentahalides (NCl₅) due to lack of d-orbitals; maximum covalency is 4 (e.g., NH₄⁺).",
            "IE₁(N) > IE₁(O) due to extra stability of half-filled 2p³ configuration; N–N single bond weaker than P–P due to lone-pair repulsion.",
            false, "Higher IE₁ than Oxygen; positive/near-zero electron gain enthalpy (half-filled 2p³).",
            "N₂ + 3H₂ ⇌ 2NH₃ (Haber); 4NH₃ + 5O₂ → 4NO + 6H₂O (Ostwald)"
        ),
        ChemicalElement(
            8, "O", "Oxygen", 15.999, "15.999", true, "[He] 2s² 2p⁴", 2, 16, 2, 16,
            ElementBlock.P, ElementCategory.REACTIVE_NONMETAL, "-2, -1, +1, +2", "Gas", 48, 1313.9, 3.44, 54.36, 90.20,
            "Pale blue paramagnetic liquid/gas (2 unpaired e⁻ in π*2p MO); allotrope Ozone (O₃, diamagnetic, bent 117°).",
            "Second most electronegative element; exhibits +2 in OF₂ and +1 in O₂F₂; strong H-bonding in H₂O.",
            "Less negative electron gain enthalpy than Sulfur (-141 vs -200 kJ/mol) due to compact 2p inter-electronic repulsion.",
            false, "O₂ paramagnetism explained by Molecular Orbital Theory (MOT), not Lewis structure.",
            "3O₂ ⇌ 2O₃; 2KClO₃ → 2KCl + 3O₂"
        ),
        ChemicalElement(
            9, "F", "Fluorine", 18.998, "18.998", true, "[He] 2s² 2p⁵", 2, 17, 2, 17,
            ElementBlock.P, ElementCategory.HALOGEN, "-1", "Gas", 42, 1681.0, 3.98, 53.48, 85.03,
            "Pale yellow toxic gas; highest Pauling electronegativity (3.98); weak F–F bond (158.8 kJ/mol).",
            "Only exhibits -1 oxidation state; strongest oxidizing halogen in water; HF forms strong H-bonds (liquid, weak acid in water).",
            "Less negative electron gain enthalpy than Cl (-328 vs -349 kJ/mol) due to small size and 2p lone-pair repulsion.",
            false, "Bond dissociation enthalpy order: Cl₂ > Br₂ > F₂ > I₂.",
            "2F₂ + 2H₂O → 4HF + O₂; Xe + 2F₂ → XeF₄"
        ),
        ChemicalElement(
            10, "Ne", "Neon", 20.180, "20.180", true, "[He] 2s² 2p⁶", 2, 18, 2, 18,
            ElementBlock.P, ElementCategory.NOBLE_GAS, "0", "Gas", 38, 2080.7, null, 24.56, 27.07,
            "Colorless monatomic gas; emits bright reddish-orange glow in discharge tubes.",
            "Completely filled 2s² 2p⁶ octet; large positive electron gain enthalpy (+116 kJ/mol).",
            "Van der Waals radius is larger than covalent radii of Period 2 elements (Ne > Li in atomic radius charts using vdW).",
            false, "Highest positive electron gain enthalpy among Period 2 elements.",
            "Chemically inert under normal laboratory conditions."
        ),
        ChemicalElement(
            11, "Na", "Sodium", 22.990, "22.990", true, "[Ne] 3s¹", 3, 1, 3, 1,
            ElementBlock.S, ElementCategory.ALKALI_METAL, "+1", "Solid", 190, 495.8, 0.93, 370.94, 1156.0,
            "Soft silvery metal stored under kerosene; golden-yellow flame (589 nm D-lines).",
            "Reacts vigorously with water; burns in excess O₂ to form sodium peroxide (Na₂O₂); dissolves in liquid NH₃ giving deep blue paramagnetic solution.",
            "Solvay process produces Na₂CO₃; Castner-Kellner cell manufactures NaOH.",
            false, "",
            "2Na + 2H₂O → 2NaOH + H₂↑; 2Na + O₂ → Na₂O₂"
        ),
        ChemicalElement(
            12, "Mg", "Magnesium", 24.305, "24.305", true, "[Ne] 3s²", 3, 2, 3, 2,
            ElementBlock.S, ElementCategory.ALKALINE_EARTH_METAL, "+2", "Solid", 145, 737.7, 1.31, 923.0, 1363.0,
            "Light silvery-white metal; burns with dazzling white light; no characteristic Bunsen flame color.",
            "Central metal atom in Chlorophyll; forms Grignard reagents (RMgX) in dry ether.",
            "Diagonal relationship with Lithium; IE₁(Mg) > IE₁(Al) due to filled 3s² subshell.",
            false, "Higher IE₁ than Aluminium.",
            "2Mg + O₂ → 2MgO; 3Mg + N₂ → Mg₃N₂; RX + Mg → RMgX"
        ),
        ChemicalElement(
            13, "Al", "Aluminium", 26.982, "26.982", true, "[Ne] 3s² 3p¹", 3, 13, 3, 13,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+3", "Solid", 118, 577.5, 1.61, 933.47, 2792.0,
            "Most abundant metal in Earth's crust (~8.3%); lightweight, corrosion-resistant via passive Al₂O₃ layer.",
            "Amphoteric metal & oxide (Al₂O₃); AlCl₃ exists as chloro-bridged dimer Al₂Cl₆ in vapor phase.",
            "Atomic radius of Al (143 pm metallic) is slightly LARGER than Ga (135 pm) due to poor shielding of 3d¹⁰ electrons in Ga!",
            false, "Radius exception: r(Al) > r(Ga) due to d-block contraction.",
            "2Al + 2NaOH + 6H₂O → 2Na[Al(OH)₄] + 3H₂↑; 2Al + Fe₂O₃ → Al₂O₃ + 2Fe (Thermite)"
        ),
        ChemicalElement(
            14, "Si", "Silicon", 28.085, "28.085", true, "[Ne] 3s² 3p²", 3, 14, 3, 14,
            ElementBlock.P, ElementCategory.METALLOID, "-4, +4", "Solid", 111, 786.5, 1.90, 1687.0, 3538.0,
            "Second most abundant element in Earth's crust; semiconductor with diamond-cubic lattice.",
            "Forms 3D network SiO₂ (quartz, sp³ Si–O single bonds, NOT discrete O=Si=O); SiCl₄ hydrolyzes readily via vacant 3d orbitals.",
            "Forms silicones (R₂SiO)ₙ, silicates (SiO₄⁴⁻ units), and zeolites (ZSM-5).",
            false, "",
            "SiCl₄ + 4H₂O → Si(OH)₄ + 4HCl; SiO₂ + 4HF → SiF₄ + 2H₂O"
        ),
        ChemicalElement(
            15, "P", "Phosphorus", 30.974, "30.974", true, "[Ne] 3s² 3p³", 3, 15, 3, 15,
            ElementBlock.P, ElementCategory.REACTIVE_NONMETAL, "-3, +3, +5", "Solid", 98, 1011.8, 2.19, 317.3, 553.6,
            "Allotropes: White P₄ (tetrahedral 60° angle strain, waxy, pyrophoric), Red P (polymeric), Black P (most stable).",
            "Forms PCl₃ (pyramidal) and PCl₅ (trigonal bipyramidal gas, [PCl₄]⁺[PCl₆]⁻ ionic solid); oxyacids H₃PO₂ (monobasic), H₃PO₃ (dibasic), H₃PO₄ (tribasic).",
            "IE₁(P) > IE₁(S) due to half-filled 3p³ stability; P₄ + NaOH + H₂O → PH₃ + NaH₂PO₂ (disproportionation).",
            false, "Higher IE₁ than Sulfur; solid PCl₅ is ionic.",
            "P₄ + 3NaOH + 3H₂O → PH₃ + 3NaH₂PO₂"
        ),
        ChemicalElement(
            16, "S", "Sulfur", 32.06, "32.06", true, "[Ne] 3s² 3p⁴", 3, 16, 3, 16,
            ElementBlock.P, ElementCategory.REACTIVE_NONMETAL, "-2, +4, +6", "Solid", 88, 999.6, 2.58, 388.36, 717.8,
            "Yellow crown-shaped S₈ puckered ring; Rhombic (α) stable below 369 K, Monoclinic (β) above 369 K; S₂ vapor is paramagnetic.",
            "Most negative electron gain enthalpy in Group 16 (-200 kJ/mol); SF₆ is sterically protected and kinetically inert.",
            "Contact process makes H₂SO₄ (V₂O₅ catalyst); Marshall's acid (H₂S₂O₈) & Caro's acid (H₂SO₅) contain peroxo –O–O– bonds.",
            false, "More negative electron gain enthalpy than Oxygen.",
            "2SO₂ + O₂ ⇌ 2SO₃ (V₂O₅); SO₃ + H₂SO₄ → H₂S₂O₇ (Oleum)"
        ),
        ChemicalElement(
            17, "Cl", "Chlorine", 35.45, "35.45", true, "[Ne] 3s² 3p⁵", 3, 17, 3, 17,
            ElementBlock.P, ElementCategory.HALOGEN, "-1, +1, +3, +5, +7", "Gas", 79, 1251.2, 3.16, 171.6, 239.11,
            "Greenish-yellow pungent gas; strong bleaching agent via nascent oxygen [O] in moisture.",
            "MOST negative electron gain enthalpy of ALL elements in the periodic table (-349 kJ/mol).",
            "Cl₂ with cold dilute NaOH → NaCl + NaOCl; with hot conc. NaOH → NaCl + NaClO₃; acid strength: HClO < HClO₂ < HClO₃ < HClO₄.",
            false, "Most negative electron gain enthalpy of all 118 elements (beats F).",
            "Cl₂ + 2NaOH(cold) → NaCl + NaOCl + H₂O; 3Cl₂ + 6NaOH(hot) → 5NaCl + NaClO₃ + 3H₂O"
        ),
        ChemicalElement(
            18, "Ar", "Argon", 39.95, "39.95", true, "[Ne] 3s² 3p⁶", 3, 18, 3, 18,
            ElementBlock.P, ElementCategory.NOBLE_GAS, "0", "Gas", 71, 1520.6, null, 83.81, 87.30,
            "Third most abundant gas in dry air (~0.93%); colorless, odorless monatomic gas.",
            "Inert atmosphere for high-temperature metallurgy and arc welding.",
            "Mendeleev's atomic-weight anomaly pair: Ar (39.95) precedes K (39.10), resolved by Moseley's atomic number law.",
            false, "Heavier atomic weight than Potassium (Z=19) despite lower Z=18.",
            "Forms unstable HArF only at cryogenic matrix temperatures (~18 K)."
        ),
        ChemicalElement(
            19, "K", "Potassium", 39.098, "39.098", true, "[Ar] 4s¹", 4, 1, 4, 1,
            ElementBlock.S, ElementCategory.ALKALI_METAL, "+1", "Solid", 243, 418.8, 0.82, 336.7, 1032.0,
            "Soft silvery metal less dense than sodium (0.862 vs 0.971 g/cm³ — classic density exception!); lilac/violet flame.",
            "Burns in excess O₂ to form potassium superoxide (KO₂, paramagnetic O₂⁻, used in breathing masks).",
            "Density anomaly in Group 1: Li < K < Na < Rb < Cs because K has disproportionately large atomic volume (vacant 3d orbitals).",
            false, "Density of K is lower than Na.",
            "K + O₂ → KO₂; 4KO₂ + 2CO₂ → 2K₂CO₃ + 3O₂"
        ),
        ChemicalElement(
            20, "Ca", "Calcium", 40.078, "40.078", true, "[Ar] 4s²", 4, 2, 4, 2,
            ElementBlock.S, ElementCategory.ALKALINE_EARTH_METAL, "+2", "Solid", 194, 589.8, 1.00, 1115.0, 1757.0,
            "Silvery-gray reactive metal; brick-red Bunsen flame color; essential for bones & Portland cement.",
            "Forms quicklime (CaO), slaked lime Ca(OH)₂, Plaster of Paris (CaSO₄·½H₂O), and bleaching powder Ca(OCl)₂.",
            "Solubilities in Group 2: Hydroxides increase down the group; Sulfates & Carbonates decrease down the group.",
            false, "",
            "CaCO₃ → CaO + CO₂; Ca(OH)₂ + Cl₂ → CaOCl₂ + H₂O"
        ),
        ChemicalElement(
            21, "Sc", "Scandium", 44.956, "44.956", true, "[Ar] 3d¹ 4s²", 4, 3, 4, 3,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+3", "Solid", 184, 633.1, 1.36, 1814.0, 3109.0,
            "Soft silvery-white d-block metal; first transition element.",
            "Only exhibits +3 oxidation state in compounds (Sc³⁺ is 3d⁰, colorless and diamagnetic).",
            "Eka-boron predicted by Mendeleev; does NOT show variable oxidation states.",
            false, "Only 3d transition metal without variable oxidation states (Sc³⁺ only).",
            "2Sc + 6HCl → 2ScCl₃ + 3H₂↑"
        ),
        ChemicalElement(
            22, "Ti", "Titanium", 47.867, "47.867", true, "[Ar] 3d² 4s²", 4, 4, 4, 4,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +3, +4", "Solid", 176, 658.8, 1.54, 1941.0, 3560.0,
            "High strength-to-weight ratio, corrosion-resistant metal used in aerospace & implants.",
            "Ti⁴⁺ (3d⁰) is colorless; [Ti(H₂O)₆]³⁺ (3d¹) is purple due to d-d transition; TiCl₄ + Al(C₂H₅)₃ is Ziegler-Natta catalyst.",
            "Refined by Van Arkel method (TiI₄ vapor decomposition on hot tungsten filament).",
            false, "",
            "Ti + 2I₂ → TiI₄ (523 K) → Ti + 2I₂ (1700 K)"
        ),
        ChemicalElement(
            23, "V", "Vanadium", 50.942, "50.942", true, "[Ar] 3d³ 4s²", 4, 5, 4, 5,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +3, +4, +5", "Solid", 171, 650.9, 1.63, 2183.0, 3680.0,
            "Hard, silvery-gray ductile metal used in high-strength vanadium steel alloys.",
            "Exhibits colorful oxidation states: V²⁺ (violet), V³⁺ (green), VO²⁺ (blue), VO₂⁺ (yellow); V₂O₅ is amphoteric.",
            "V₂O₅ is the industrial Contact Process catalyst for oxidizing SO₂ to SO₃.",
            false, "",
            "2SO₂ + O₂ → 2SO₃ (catalyzed by V₂O₅)"
        ),
        ChemicalElement(
            24, "Cr", "Chromium", 51.996, "51.996", true, "[Ar] 3d⁵ 4s¹", 4, 6, 4, 6,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +3, +6", "Solid", 166, 652.9, 1.66, 2180.0, 2944.0,
            "Hard lustrous steel-gray metal; highest number of unpaired electrons (6) in ground state among 3d elements.",
            "CrO is basic, Cr₂O₃ amphoteric, CrO₃ acidic; K₂Cr₂O₇ (orange) ⇌ K₂CrO₄ (yellow) pH equilibrium.",
            "CLASSIC EXCEPTION: [Ar] 3d⁵ 4s¹ (not 3d⁴ 4s²) due to half-filled d⁵ symmetry & exchange energy. Cr²⁺ is reducing (d⁴ → t₂g³ Cr³⁺).",
            true, "Electronic configuration exception: [Ar] 3d⁵ 4s¹ due to exchange energy of half-filled 3d⁵.",
            "Cr₂O₇²⁻ + 14H⁺ + 6Fe²⁺ → 2Cr³⁺ + 6Fe³⁺ + 7H₂O; CrO₄²⁻ + 2H⁺ ⇌ Cr₂O₇²⁻ + H₂O"
        ),
        ChemicalElement(
            25, "Mn", "Manganese", 54.938, "54.938", true, "[Ar] 3d⁵ 4s²", 4, 7, 4, 7,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +3, +4, +6, +7", "Solid", 161, 717.3, 1.55, 1519.0, 2334.0,
            "Hard brittle metal; unexpectedly LOW melting point in 3d series due to stable half-filled 3d⁵ weakening metallic bonds.",
            "Highest oxidation state (+7) in 3d series (KMnO₄, Mn₂O₇); MnO₄⁻ is deep purple due to charge transfer (d⁰).",
            "E°(Mn³⁺/Mn²⁺) is very positive (+1.57 V) because Mn²⁺ achieves stable 3d⁵. 3MnO₄²⁻ + 4H⁺ → 2MnO₄⁻ + MnO₂ + 2H₂O.",
            false, "Dip in melting point and enthalpy of atomisation at Mn (3d⁵ stability).",
            "MnO₄⁻ + 8H⁺ + 5Fe²⁺ → Mn²⁺ + 5Fe³⁺ + 4H₂O"
        ),
        ChemicalElement(
            26, "Fe", "Iron", 55.845, "55.845", true, "[Ar] 3d⁶ 4s²", 4, 8, 4, 8,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +3, +6", "Solid", 156, 762.5, 1.83, 1811.0, 3134.0,
            "Ferromagnetic metal; most widely used engineering metal (cast iron, wrought iron, steel).",
            "Central ion in Hemoglobin; Fe³⁺ (3d⁵) more stable than Fe²⁺ (3d⁶); catalyst in Haber process.",
            "Prussian blue Fe₄[Fe(CN)₆]₃; brown ring complex [Fe(H₂O)₅(NO)]²⁺ (Fe in +1 state with NO⁺).",
            false, "",
            "Fe₂O₃ + 3CO → 2Fe + 3CO₂; 3Fe + 4H₂O(steam) ⇌ Fe₃O₄ + 4H₂"
        ),
        ChemicalElement(
            27, "Co", "Cobalt", 58.933, "58.933", true, "[Ar] 3d⁷ 4s²", 4, 9, 4, 9,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +3", "Solid", 152, 760.4, 1.88, 1768.0, 3200.0,
            "Hard ferromagnetic bluish-gray metal; essential metal in Vitamin B₁₂ (cyanocobalamin).",
            "Co³⁺ is strong oxidizer in water but strongly stabilized by strong-field ligands like NH₃, CN⁻ (low-spin t₂g⁶).",
            "Mendeleev's atomic-weight anomaly pair: Co (58.93) precedes Ni (58.69).",
            false, "Atomic weight of Co > Ni despite Z=27 < Z=28.",
            "[Co(H₂O)₆]²⁺ (pink) + 4Cl⁻ ⇌ [CoCl₄]²⁻ (blue) + 6H₂O"
        ),
        ChemicalElement(
            28, "Ni", "Nickel", 58.693, "58.693", true, "[Ar] 3d⁸ 4s²", 4, 10, 4, 10,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2", "Solid", 149, 737.1, 1.91, 1728.0, 3186.0,
            "Silvery ferromagnetic corrosion-resistant metal; Raney Ni catalyzes hydrogenation of alkenes.",
            "Forms rosy-red square planar complex [Ni(DMG)₂]; [Ni(CO)₄] is tetrahedral & diamagnetic (sp³); [Ni(CN)₄]²⁻ square planar (dsp²).",
            "Purified via Mond's process using volatile Ni(CO)₄; Ni²⁺ has more negative E° than expected due to high hydration enthalpy.",
            false, "",
            "Ni + 4CO (330–350 K) → Ni(CO)₄ (450–470 K) → Ni + 4CO"
        ),
        ChemicalElement(
            29, "Cu", "Copper", 63.546, "63.546", true, "[Ar] 3d¹⁰ 4s¹", 4, 11, 4, 11,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+1, +2", "Solid", 145, 745.5, 1.90, 1357.77, 2835.0,
            "Reddish-orange ductile metal; second highest electrical conductivity (after Ag); coinage metal.",
            "ONLY 3d metal with POSITIVE E°(M²⁺/M) = +0.34 V (does not liberate H₂ from dilute HCl/H₂SO₄). Cu⁺ disproportionates in water: 2Cu⁺ → Cu²⁺ + Cu.",
            "CLASSIC EXCEPTION: [Ar] 3d¹⁰ 4s¹ (fully-filled d¹⁰); Cu²⁺ is more stable in aqueous solution due to much higher hydration enthalpy.",
            true, "Electronic configuration exception: [Ar] 3d¹⁰ 4s¹ due to symmetrical fully-filled 3d¹⁰ subshell.",
            "2Cu²⁺ + 4I⁻ → Cu₂I₂↓ + I₂; Cu + 4HNO₃(conc) → Cu(NO₃)₂ + 2NO₂ + 2H₂O"
        ),
        ChemicalElement(
            30, "Zn", "Zinc", 65.38, "65.38", true, "[Ar] 3d¹⁰ 4s²", 4, 12, 4, 12,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2", "Solid", 142, 906.4, 1.65, 692.68, 1180.0,
            "Bluish-white metal; lowest enthalpy of atomisation (126 kJ/mol) in 3d series; used for galvanization.",
            "Amphoteric metal & ZnO; Zn²⁺ (3d¹⁰) salts are white/colorless and diamagnetic.",
            "d-block element but NOT a true transition element (fully filled 3d¹⁰ in both ground state and Zn²⁺ ion).",
            false, "Not regarded as a transition element by IUPAC definition (complete d¹⁰ shell).",
            "Zn + 2NaOH → Na₂ZnO₂ + H₂↑"
        ),
        ChemicalElement(
            31, "Ga", "Gallium", 69.723, "69.723", true, "[Ar] 3d¹⁰ 4s² 4p¹", 4, 13, 4, 13,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+1, +3", "Solid", 136, 578.8, 1.81, 302.91, 2477.0,
            "Melts in the palm of your hand (29.76 °C) yet has a huge liquid range (b.p. 2477 K) — used in high-temp thermometers.",
            "Eka-aluminium predicted by Mendeleev; GaAs is a major LED/microwave semiconductor.",
            "JEE FAVORITE: Atomic radius of Ga (135 pm) < Al (143 pm) and IE₁(Ga) > IE₁(Al) due to poor shielding of intervening 3d¹⁰ electrons!",
            false, "d-block contraction causes r(Ga) < r(Al) and IE₁(Ga) > IE₁(Al).",
            "2Ga + 6HCl → 2GaCl₃ + 3H₂"
        ),
        ChemicalElement(
            32, "Ge", "Germanium", 72.630, "72.630", true, "[Ar] 3d¹⁰ 4s² 4p²", 4, 14, 4, 14,
            ElementBlock.P, ElementCategory.METALLOID, "+2, +4", "Solid", 125, 762.0, 2.01, 1211.4, 3106.0,
            "Lustrous gray-white metalloid semiconductor; refined to ultra-high purity via zone refining.",
            "Eka-silicon predicted by Mendeleev; +4 state more stable than +2 (GeX₂ is reducing).",
            "Zone refining works because impurities are more soluble in molten Ge than solid Ge.",
            false, "",
            "GeCl₄ + 2H₂O → GeO₂ + 4HCl"
        ),
        ChemicalElement(
            33, "As", "Arsenic", 74.922, "74.922", true, "[Ar] 3d¹⁰ 4s² 4p³", 4, 15, 4, 15,
            ElementBlock.P, ElementCategory.METALLOID, "-3, +3, +5", "Solid", 114, 947.0, 2.18, 1090.0, 887.0,
            "Sublimes at standard pressure; gray metallic allotrope is most stable.",
            "Forms amphoteric As₂O₃; AsH₃ (arsine) is a stronger reducing agent than NH₃ and PH₃.",
            "Group 15 hydrides reducing power: NH₃ < PH₃ < AsH₃ < SbH₃ < BiH₃; thermal stability decreases down the group.",
            false, "",
            "As₂O₃ + 6NaOH → 2Na₃AsO₃ + 3H₂O"
        ),
        ChemicalElement(
            34, "Se", "Selenium", 78.971, "78.971", true, "[Ar] 3d¹⁰ 4s² 4p⁴", 4, 16, 4, 16,
            ElementBlock.P, ElementCategory.REACTIVE_NONMETAL, "-2, +4, +6", "Solid", 103, 941.0, 2.55, 494.0, 958.0,
            "Photoconductive nonmetal (gray Se conducts better in light); used in photocopiers and solar cells.",
            "H₂Se is stronger acid than H₂S due to weaker H–Se bond.",
            "Group 16 hydride boiling point order: H₂O >> H₂Te > H₂Se > H₂S (H-bonding in H₂O, molar mass for rest).",
            false, "",
            "Se + O₂ → SeO₂"
        ),
        ChemicalElement(
            35, "Br", "Bromine", 79.904, "79.904", true, "[Ar] 3d¹⁰ 4s² 4p⁵", 4, 17, 4, 17,
            ElementBlock.P, ElementCategory.HALOGEN, "-1, +1, +3, +5", "Liquid", 94, 1139.9, 2.96, 265.8, 332.0,
            "Only nonmetallic element that is a liquid at room temperature; deep reddish-brown fuming liquid.",
            "Decolorizes alkenes/alkynes (unsaturation test); oxidizes I⁻ to I₂ but cannot oxidize Cl⁻.",
            "Perbromates (BrO₄⁻) are hardest to form among halogens (Middle-row anomaly).",
            false, "",
            "Cl₂ + 2Br⁻ → 2Cl⁻ + Br₂; C₂H₄ + Br₂ → C₂H₄Br₂"
        ),
        ChemicalElement(
            36, "Kr", "Krypton", 83.798, "83.798", true, "[Ar] 3d¹⁰ 4s² 4p⁶", 4, 18, 4, 18,
            ElementBlock.P, ElementCategory.NOBLE_GAS, "0, +2", "Gas", 88, 1350.8, 3.00, 115.79, 119.93,
            "Colorless heavy noble gas used in high-speed photography flashes and excimer lasers.",
            "Forms linear KrF₂ (only well-characterized krypton compound, powerful fluorinating agent).",
            "Noble gas liquefaction ease increases down the group (He < Ne < Ar < Kr < Xe) with polarizability.",
            false, "",
            "Kr + F₂ (electric discharge, 77 K) → KrF₂"
        ),
        ChemicalElement(
            37, "Rb", "Rubidium", 85.468, "85.468", true, "[Kr] 5s¹", 5, 1, 5, 1,
            ElementBlock.S, ElementCategory.ALKALI_METAL, "+1", "Solid", 265, 403.0, 0.82, 312.46, 961.0,
            "Very soft silvery-white alkali metal; melts at 39.3 °C; red-violet flame.",
            "Ignites spontaneously in air forming superoxide RbO₂; reacts explosively with water.",
            "Used in atomic clocks and photoelectric cells due to low work function.",
            false, "",
            "Rb + O₂ → RbO₂"
        ),
        ChemicalElement(
            38, "Sr", "Strontium", 87.62, "87.62", true, "[Kr] 5s²", 5, 2, 5, 2,
            ElementBlock.S, ElementCategory.ALKALINE_EARTH_METAL, "+2", "Solid", 219, 549.5, 0.95, 1050.0, 1655.0,
            "Soft silvery alkaline earth metal; brilliant crimson red Bunsen flame (used in fireworks).",
            "Forms SrO and peroxide SrO₂ under pressure; SrSO₄ is sparingly soluble.",
            "Flame test colors in Group 2: Ca (brick red), Sr (crimson), Ba (apple green).",
            false, "",
            "Sr + 2H₂O → Sr(OH)₂ + H₂↑"
        ),
        ChemicalElement(
            39, "Y", "Yttrium", 88.906, "88.906", true, "[Kr] 4d¹ 5s²", 5, 3, 5, 3,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+3", "Solid", 212, 600.0, 1.22, 1799.0, 3609.0,
            "Silvery transition metal chemically very similar to heavy lanthanoids.",
            "Exclusively forms +3 oxidation state (Y³⁺); used in YBa₂Cu₃O₇ high-Tc superconductors and YAG lasers.",
            "Occurs together with rare-earth minerals because Y³⁺ radius closely matches Ho³⁺ (lanthanoid contraction).",
            false, "",
            "2Y + 6H₂O → 2Y(OH)₃ + 3H₂"
        ),
        ChemicalElement(
            40, "Zr", "Zirconium", 91.224, "91.224", true, "[Kr] 4d² 5s²", 5, 4, 5, 4,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+4", "Solid", 206, 640.1, 1.33, 2128.0, 4682.0,
            "Corrosion-resistant gray-white metal with very low neutron absorption cross-section (nuclear fuel cladding).",
            "Almost identical atomic radius to Hafnium (Zr 160 pm ≈ Hf 159 pm) due to lanthanoid contraction!",
            "JEE CLASSIC: Zr/Hf twin pair separation is extremely difficult because of lanthanoid contraction; purified by Van Arkel method.",
            false, "Nearly identical atomic radius to 5d congener Hf (lanthanoid contraction).",
            "Zr + 2I₂ → ZrI₄ (Van Arkel purification)"
        ),
        ChemicalElement(
            41, "Nb", "Niobium", 92.906, "92.906", true, "[Kr] 4d⁴ 5s¹", 5, 5, 5, 5,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+3, +5", "Solid", 198, 652.1, 1.60, 2750.0, 5017.0,
            "Ductile superconducting gray metal used in MRI magnets and superalloys.",
            "Closely resembles Tantalum (Nb/Ta twin pair via lanthanoid contraction).",
            "Configuration exception: [Kr] 4d⁴ 5s¹ instead of 4d³ 5s².",
            true, "Electronic configuration exception: [Kr] 4d⁴ 5s¹.",
            "4Nb + 5O₂ → 2Nb₂O₅"
        ),
        ChemicalElement(
            42, "Mo", "Molybdenum", 95.95, "95.95", true, "[Kr] 4d⁵ 5s¹", 5, 6, 5, 6,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+4, +6", "Solid", 190, 684.3, 2.16, 2896.0, 4912.0,
            "Very high melting point (2896 K) silvery metal; promoter in Haber ammonia synthesis.",
            "Mo(VI) is much more stable and less oxidizing than Cr(VI) (heavier d-block favors higher oxidation states).",
            "Configuration exception: [Kr] 4d⁵ 5s¹; key cofactor in nitrogenase enzyme.",
            true, "Electronic configuration exception: [Kr] 4d⁵ 5s¹ (half-filled 4d⁵).",
            "2MoS₂ + 7O₂ → 2MoO₃ + 4SO₂"
        ),
        ChemicalElement(
            43, "Tc", "Technetium", 98.0, "[98]", false, "[Kr] 4d⁵ 5s²", 5, 7, 5, 7,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+4, +7", "Solid", 183, 702.0, 1.90, 2430.0, 4538.0,
            "Lightest element with NO stable isotopes; first artificially synthesized element (1937).",
            "⁹⁹ᵐTc is the most widely used medical radioisotope for diagnostic imaging.",
            "No standard atomic weight — mass number of longest-lived isotope shown in brackets: [98].",
            false, "Radioactive element without standard atomic weight (shown as [98]).",
            "Forms pertechnetate TcO₄⁻ analogous to MnO₄⁻."
        ),
        ChemicalElement(
            44, "Ru", "Ruthenium", 101.07, "101.07", true, "[Kr] 4d⁷ 5s¹", 5, 8, 5, 8,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+3, +4, +8", "Solid", 178, 710.2, 2.20, 2607.0, 4423.0,
            "Hard platinum-group metal resistant to most acids.",
            "Achieves maximum +8 oxidation state in RuO₄; Grubbs olefin metathesis catalyst contains Ru.",
            "Configuration exception: [Kr] 4d⁷ 5s¹.",
            true, "Electronic configuration exception: [Kr] 4d⁷ 5s¹.",
            "Ru + 2O₂ → RuO₄ (volatile yellow solid)"
        ),
        ChemicalElement(
            45, "Rh", "Rhodium", 102.91, "102.91", true, "[Kr] 4d⁸ 5s¹", 5, 9, 5, 9,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+1, +3", "Solid", 173, 719.7, 2.28, 2237.0, 3968.0,
            "Rare, highly reflective silvery platinum-group metal.",
            "Wilkinson's catalyst [RhCl(PPh₃)₃] is a famous homogeneous hydrogenation catalyst; key in automotive catalytic converters.",
            "Configuration exception: [Kr] 4d⁸ 5s¹.",
            true, "Electronic configuration exception: [Kr] 4d⁸ 5s¹.",
            "Catalyzes NOx reduction in three-way catalytic converters."
        ),
        ChemicalElement(
            46, "Pd", "Palladium", 106.42, "106.42", true, "[Kr] 4d¹⁰", 5, 10, 5, 10,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2, +4", "Solid", 169, 804.4, 2.20, 1828.05, 3236.0,
            "Lustrous white metal capable of absorbing up to 900 times its own volume of H₂ gas.",
            "Catalyst in Lindlar's catalyst (Pd/BaSO₄), Rosenmund reduction, Wacker process (PdCl₂), Suzuki & Heck coupling.",
            "UNIQUE EXCEPTION: Only d-block element with ZERO s-electrons in outer shell: [Kr] 4d¹⁰ 5s⁰!",
            true, "Unique electronic configuration exception: [Kr] 4d¹⁰ (5s⁰ — zero electrons in 5s).",
            "C₂H₄ + ½O₂ → CH₃CHO (Wacker process with PdCl₂/CuCl₂)"
        ),
        ChemicalElement(
            47, "Ag", "Silver", 107.87, "107.87", true, "[Kr] 4d¹⁰ 5s¹", 5, 11, 5, 11,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+1", "Solid", 165, 731.0, 1.93, 1234.93, 2435.0,
            "Highest electrical and thermal conductivity of all elements; tarnishes in H₂S forming black Ag₂S.",
            "Extracted by MacArthur-Forrest cyanide process via [Ag(CN)₂]⁻; Tollens' reagent [Ag(NH₃)₂]⁺ tests aldehydes.",
            "Configuration exception: [Kr] 4d¹⁰ 5s¹; AgBr used in photography (dissolves in Na₂S₂O₃ hypo forming [Ag(S₂O₃)₂]³⁻).",
            true, "Electronic configuration exception: [Kr] 4d¹⁰ 5s¹.",
            "Ag⁺ + 2CN⁻ → [Ag(CN)₂]⁻; AgBr + 2S₂O₃²⁻ → [Ag(S₂O₃)₂]³⁻ + Br⁻"
        ),
        ChemicalElement(
            48, "Cd", "Cadmium", 112.41, "112.41", true, "[Kr] 4d¹⁰ 5s²", 5, 12, 5, 12,
            ElementBlock.D, ElementCategory.TRANSITION_METAL, "+2", "Solid", 161, 867.8, 1.69, 594.22, 1040.0,
            "Soft bluish-white toxic metal; strong neutron absorber used in nuclear control rods and Ni-Cd batteries.",
            "Like Zn and Hg, not considered a true transition metal (complete 4d¹⁰ in atom and Cd²⁺).",
            "CdS is yellow precipitate insoluble in dilute HCl (Group II qualitative salt analysis).",
            false, "Not a true transition metal (full 4d¹⁰ shell in Cd and Cd²⁺).",
            "Cd²⁺ + H₂S → CdS↓ (yellow) + 2H⁺"
        ),
        ChemicalElement(
            49, "In", "Indium", 114.82, "114.82", true, "[Kr] 4d¹⁰ 5s² 5p¹", 5, 13, 5, 13,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+1, +3", "Solid", 156, 558.3, 1.78, 429.75, 2345.0,
            "Very soft malleable metal that makes a 'tin cry' when bent; indium tin oxide (ITO) coats touchscreens.",
            "+3 is still more stable than +1, though +1 stability rises down Group 13 (inert pair effect).",
            "Group 13 +1 stability order: Al⁺ < Ga⁺ < In⁺ < Tl⁺.",
            false, "",
            "4In + 3O₂ → 2In₂O₃"
        ),
        ChemicalElement(
            50, "Sn", "Tin", 118.71, "118.71", true, "[Kr] 4d¹⁰ 5s² 5p²", 5, 14, 5, 14,
            ElementBlock.P, ElementCategory.POST_TRANSITION_METAL, "+2, +4", "Solid", 145, 708.6, 1.96, 505.08, 2875.0,
            "Silvery malleable metal; exists as metallic white tin (β) and brittle gray tin (α, 'tin pest' below 13.2 °C).",
            "Sn²⁺ is a reducing agent (oxidizes readily to Sn⁴⁺); SnO and SnO₂ are amphoteric.",
            "IE₁(Sn) < IE₁(Pb) exception due to lanthanoid contraction & poor 4f shielding in Pb!",
            false, "IE₁(Sn) = 708.6 kJ/mol < IE₁(Pb) = 715.6 kJ/mol.",
            "SnCl₂ + 2HgCl₂ → SnCl₄ + Hg₂Cl₂↓ (white)"
        ),
        ChemicalElement(
            51, "Sb", "Antimony", 121.76, "121.76", true, "[Kr] 4d¹⁰ 5s² 5p³", 5, 15, 5, 15,
            ElementBlock.P, ElementCategory.METALLOID, "-3, +3, +5", "Solid", 133, 834.0, 2.05, 903.78, 1860.0,
            "Brittle lustrous bluish-white metalloid; alloys expand slightly on solidifying.",
            "Sb₂O₃ is amphoteric; SbF₅ is an extraordinarily strong Lewis acid (component of fluoroantimonic superacid HSbF₆).",
            "Group 15 metallic character increases: N, P (nonmetals) → As, Sb (metalloids) → Bi (metal).",
            false, "",
            "SbCl₃ + H₂O ⇌ SbOCl↓ + 2HCl"
        ),
        ChemicalElement(
            52, "Te", "Tellurium", 127.60, "127.60", true, "[Kr] 4d¹⁰ 5s² 5p⁴", 5, 16, 5, 16,
            ElementBlock.P, ElementCategory.METALLOID, "-2, +4, +6", "Solid", 123, 869.3, 2.10, 722.66, 1261.0,
            "Silvery-white crystalline metalloid used in CdTe solar panels and thermoelectric coolers.",
            "H₂Te is the most acidic and strongest reducing hydride of Group 16.",
            "Mendeleev's famous inverted atomic-weight pair: Te (127.60, Z=52) precedes I (126.90, Z=53).",
            false, "Atomic weight of Te > I despite Z=52 < Z=53.",
            "Te + 2Cl₂ → TeCl₄"
        ),
        ChemicalElement(
            53, "I", "Iodine", 126.90, "126.90", true, "[Kr] 4d¹⁰ 5s² 5p⁵", 5, 17, 5, 17,
            ElementBlock.P, ElementCategory.HALOGEN, "-1, +1, +5, +7", "Solid", 115, 1008.4, 2.66, 386.85, 457.4,
            "Lustrous violet-black solid that sublimes to violet vapor; forms deep blue starch-iodine complex.",
            "Dissolves in KI forming brown triiodide I₃⁻ (linear, sp³d); I₂O₅ quantitatively estimates CO.",
            "Iodometric titration: I₂ + 2S₂O₃²⁻ → 2I⁻ + S₄O₆²⁻; HI is the strongest hydrohalic acid in water.",
            false, "",
            "I₂ + 2Na₂S₂O₃ → 2NaI + Na₂S₄O₆; I₂O₅ + 5CO → I₂ + 5CO₂"
        ),
        ChemicalElement(
            54, "Xe", "Xenon", 131.29, "131.29", true, "[Kr] 4d¹⁰ 5s² 5p⁶", 5, 18, 5, 18,
            ElementBlock.P, ElementCategory.NOBLE_GAS, "0, +2, +4, +6, +8", "Gas", 108, 1170.4, 2.60, 161.4, 165.03,
            "Dense colorless noble gas; Neil Bartlett synthesized first noble gas compound Xe⁺[PtF₆]⁻ (1962) because IE₁(Xe) ≈ IE₁(O₂).",
            "Forms fluorides & oxyfluorides: XeF₂ (linear), XeF₄ (square planar), XeF₆ (distorted octahedral), XeO₃ (pyramidal), XeOF₄ (square pyramidal), XeO₄ (tetrahedral).",
            "HIGH-YIELD JEE/NEET: Complete hydrolysis of XeF₄ gives Xe + XeO₃ + HF + O₂; partial hydrolysis of XeF₆ gives XeOF₄ and XeO₂F₂.",
            false, "Most chemically reactive stable noble gas (IE₁ = 1170 kJ/mol).",
            "6XeF₄ + 12H₂O → 4Xe + 2XeO₃ + 24HF + 3O₂; XeF₆ + H₂O → XeOF₄ + 2HF"
        ),
        ChemicalElement(
            55, "Cs", "Caesium", 132.91, "132.91", true, "[Xe] 6s¹", 6, 1, 6, 1,
            ElementBlock.S, ElementCategory.ALKALI_METAL, "+1", "Solid", 298, 375.7, 0.79, 301.7, 944.0,
            "Pale gold soft metal melting at 28.5 °C; blue flame; defines the SI second via ¹³³Cs hyperfine transition.",
            "Most electropositive stable element; lowest ionisation enthalpy (375.7 kJ/mol) among stable elements.",
            "Used in photoelectric cells and atomic clocks; CsCl has 8:8 body-centered cubic coordination.",
            false, "Lowest IE₁ among all stable elements.",
            "Cs + O₂ → CsO₂; 2Cs + 2H₂O → 2CsOH + H₂↑"
        ),
        ChemicalElement(
            56, "Ba", "Barium", 137.33, "137.33", true, "[Xe] 6s²", 6, 2, 6, 2,
            ElementBlock.S, ElementCategory.ALKALINE_EARTH_METAL, "+2", "Solid", 253, 502.9, 0.89, 1000.0, 2170.0,
            "Soft silvery metal; apple-green Bunsen flame; BaSO₄ is insoluble & opaque to X-rays ('barium meal').",
            "Ba(OH)₂ is the strongest and most soluble Group 2 hydroxide; BaO₂ yields H₂O₂ with dilute H₂SO₄.",
            "BaSO₄ white precipitate insoluble in conc. HCl/HNO₃ is the confirmatory test for SO₄²⁻.",
            false, "",
            "BaO₂ + H₂SO₄ → BaSO₄↓ + H₂O₂"
        ),
        ChemicalElement(
            57, "La", "Lanthanum", 138.91, "138.91", true, "[Xe] 5d¹ 6s²", 6, null, 9, 4,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3", "Solid", 195, 538.1, 1.10, 1193.0, 3737.0,
            "Soft ductile silvery metal; prototype of the 15-element lanthanoid series (La–Lu).",
            "Exclusively +3 in compounds (La³⁺ is 4f⁰, colorless, diamagnetic); La(OH)₃ is the most basic lanthanoid hydroxide.",
            "NOTE: La has [Xe] 5d¹ 6s² (zero 4f electrons). IUPAC notes La/Ac or Lu/Lr Group 3 placement conventions; NCERT includes La–Lu (57–71) in lanthanoid discussions.",
            true, "Ground-state configuration [Xe] 5d¹ 6s² (no 4f electron yet).",
            "2La + 6H₂O → 2La(OH)₃ + 3H₂"
        ),
        ChemicalElement(
            58, "Ce", "Cerium", 140.12, "140.12", true, "[Xe] 4f¹ 5d¹ 6s²", 6, null, 9, 5,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3, +4", "Solid", 185, 534.4, 1.12, 1068.0, 3716.0,
            "Most abundant rare-earth element; major constituent of Mischmetal (95% lanthanoids + 5% Fe, lighter flints).",
            "Shows stable +4 state (Ce⁴⁺ achieves noble gas [Xe] 4f⁰ core); strong analytical oxidizing agent (E° = +1.74 V).",
            "Configuration exception: [Xe] 4f¹ 5d¹ 6s² (one electron in 5d). Ce⁴⁺ oxidizes water slowly and is used in volumetric analysis.",
            true, "Electronic configuration exception: [Xe] 4f¹ 5d¹ 6s².",
            "Ce⁴⁺ + Fe²⁺ → Ce³⁺ + Fe³⁺"
        ),
        ChemicalElement(
            59, "Pr", "Praseodymium", 140.91, "140.91", true, "[Xe] 4f³ 6s²", 6, null, 9, 6,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3, +4", "Solid", 247, 527.0, 1.13, 1208.0, 3793.0,
            "Soft silvery malleable lanthanoid; colors glass welder's goggles yellow-green (didymium glass).",
            "Primarily +3 (green Pr³⁺); forms +4 only in solid oxides like PrO₂.",
            "Part of lanthanoid contraction series where poor 4f shielding steadily shrinks ionic radius.",
            false, "",
            "6Pr + 11O₂ → Pr₆O₁₁ (mixed oxide)"
        ),
        ChemicalElement(
            60, "Nd", "Neodymium", 144.24, "144.24", true, "[Xe] 4f⁴ 6s²", 6, null, 9, 7,
            ElementBlock.F, ElementCategory.LANTHANOID, "+3", "Solid", 206, 533.1, 1.14, 1297.0, 3347.0,
            "Silvery lanthanoid famous for Nd₂Fe₁₄B — the strongest permanent magnets commercially available.",
            "Nd³⁺ (4f³) is lilac/violet and powers Nd:YAG infrared solid-state lasers.",
            "Magnetic moments of lanthanoids depend on BOTH spin and orbital angular momentum (unlike 3d ions).",
            false, "",
            "2Nd + 6HCl → 2NdCl₃ + 3H₂"
        )
    )
}
