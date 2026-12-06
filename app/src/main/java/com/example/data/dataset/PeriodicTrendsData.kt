package com.example.data.dataset

import com.example.data.model.PeriodicTrendInfo

object PeriodicTrendsData {
    val allTrends: List<PeriodicTrendInfo> = listOf(
        PeriodicTrendInfo(
            id = "atomic_radius",
            title = "Atomic Radius",
            definition = "Half the internuclear distance between two bonded identical atoms (covalent/metallic) or non-bonded adjacent atoms (van der Waals radius: r_vdW > r_metallic > r_covalent).",
            acrossPeriodTrend = "Generally DECREASES left to right across a period as effective nuclear charge (Z_eff) increases while electrons enter the same principal shell.",
            downGroupTrend = "INCREASES down a group as a new principal quantum shell (n) is added, outweighing increased nuclear charge.",
            periodDirectionUp = false,
            groupDirectionUp = true,
            samplePeriod2Values = listOf("Li" to 152f, "Be" to 111f, "B" to 88f, "C" to 77f, "N" to 74f, "O" to 66f, "F" to 64f, "Ne" to 154f),
            unit = "pm",
            keyExceptions = listOf(
                "Noble Gases Jump Up" to "Noble gas radii are measured as van der Waals radii (non-bonded), making Ne appear larger than Li.",
                "r(Ga) < r(Al)" to "Poor shielding by 10 3d-electrons pulls Ga's valence shell inward (135 pm vs 143 pm).",
                "Zr ≈ Hf & Nb ≈ Ta" to "Lanthanoid contraction (poor 4f shielding) makes 4d and 5d congeners nearly identical in size.",
                "3d Series Mid-to-End" to "Radii decrease Sc→Mn, stay almost constant Fe–Co–Ni, and slightly rise at Cu & Zn due to d¹⁰ electron-electron repulsion."
            ),
            examRelevance = "Board • NEET • JEE Main & Advanced (Very High)"
        ),
        PeriodicTrendInfo(
            id = "ionic_radius",
            title = "Ionic Radius & Isoelectronic Species",
            definition = "Effective radius of a cation or anion in an ionic crystal lattice. Cations are ALWAYS smaller than their parent atom (r(M⁺) < r(M)); anions are ALWAYS larger (r(X⁻) > r(X)).",
            acrossPeriodTrend = "For isoelectronic species (same electron count, e.g., N³⁻, O²⁻, F⁻, Na⁺, Mg²⁺, Al³⁺ — all 10 e⁻), ionic radius strictly DECREASES as nuclear charge Z increases!",
            downGroupTrend = "Increases down a group for ions of the same charge (Li⁺ < Na⁺ < K⁺ < Rb⁺ < Cs⁺; F⁻ < Cl⁻ < Br⁻ < I⁻).",
            periodDirectionUp = false,
            groupDirectionUp = true,
            samplePeriod2Values = listOf("N³⁻" to 171f, "O²⁻" to 140f, "F⁻" to 133f, "Na⁺" to 102f, "Mg²⁺" to 72f, "Al³⁺" to 53.5f),
            unit = "pm",
            keyExceptions = listOf(
                "H⁻ Radius" to "Hydride ion H⁻ (208 pm) is unusually large — larger than F⁻ and Cl⁻ — because 1 proton holds 2 electrons weakly.",
                "Hydrated Radius Reversal" to "In aqueous solution, smaller gaseous ions attract more water shells: r_hyd(Li⁺) > Na⁺ > K⁺ > Rb⁺ > Cs⁺!"
            ),
            examRelevance = "Class 11–12 • NEET • JEE Main (Isoelectronic order guaranteed)"
        ),
        PeriodicTrendInfo(
            id = "ionisation_enthalpy",
            title = "Ionisation Enthalpy (IE₁)",
            definition = "Minimum energy required to remove the most loosely bound electron from an isolated gaseous atom in its ground state: X(g) → X⁺(g) + e⁻ (always endothermic, ΔH > 0).",
            acrossPeriodTrend = "Generally INCREASES across a period due to rising Z_eff and shrinking atomic radius, peaking at Group 18 noble gases.",
            downGroupTrend = "Generally DECREASES down a group as valence electrons sit farther from the nucleus and are better shielded.",
            periodDirectionUp = true,
            groupDirectionUp = false,
            samplePeriod2Values = listOf("Li" to 520f, "Be" to 900f, "B" to 801f, "C" to 1087f, "N" to 1402f, "O" to 1314f, "F" to 1681f, "Ne" to 2081f),
            unit = "kJ/mol",
            keyExceptions = listOf(
                "IE₁(Be) > IE₁(B) & IE₁(Mg) > IE₁(Al)" to "Removing an electron from penetrating, fully-filled ns² requires more energy than from higher-energy np¹.",
                "IE₁(N) > IE₁(O) & IE₁(P) > IE₁(S)" to "Extra exchange-energy stability of half-filled np³ (N, P) exceeds np⁴ (O, S) where pairing repulsion lowers IE₁.",
                "IE₂(O) > IE₂(N) & IE₂(Cu) > IE₂(Zn)" to "Second ionisation removes an electron from half-filled 2p³ (O⁺) or full 3d¹⁰ (Cu⁺)!",
                "Group 13 & 14 Anomalies" to "B > Tl > Ga > Al > In and IE₁(Pb) > IE₁(Sn) due to 3d & 4f contractions."
            ),
            examRelevance = "NEET • JEE Main • JEE Advanced (Top 3 most tested trend!)"
        ),
        PeriodicTrendInfo(
            id = "electron_gain_enthalpy",
            title = "Electron Gain Enthalpy (ΔegH)",
            definition = "Enthalpy change when an electron is added to a neutral isolated gaseous atom: X(g) + e⁻ → X⁻(g). Negative ΔegH = exothermic (high electron affinity). Second electron addition is ALWAYS endothermic!",
            acrossPeriodTrend = "Becomes MORE NEGATIVE across a period, reaching maximum negative value at Group 17 halogens, then jumps to positive at Group 18.",
            downGroupTrend = "Generally becomes LESS NEGATIVE down a group as added electron enters a shell farther from the nucleus.",
            periodDirectionUp = true,
            groupDirectionUp = false,
            samplePeriod2Values = listOf("Li" to 60f, "Be" to -10f, "B" to 27f, "C" to 122f, "N" to -7f, "O" to 141f, "F" to 328f, "Ne" to -116f),
            unit = "-ΔegH (kJ/mol)",
            keyExceptions = listOf(
                "Cl > F (Most Famous Exception!)" to "Cl (-349 kJ/mol) has MORE negative ΔegH than F (-328 kJ/mol) because compact 2p orbitals in F cause severe inter-electronic repulsion.",
                "S > Se > Te > Po > O" to "Oxygen (-141 kJ/mol) has the LEAST negative ΔegH in Group 16 due to compact 2p repulsion!",
                "Positive/Endothermic ΔegH" to "Be, Mg (ns²), N (2p³), and all Noble Gases (ns²np⁶) have positive/near-zero ΔegH."
            ),
            examRelevance = "NEET & JEE Main Classic (Cl > F > Br > I and S > Se > Te > Po > O)"
        ),
        PeriodicTrendInfo(
            id = "electronegativity",
            title = "Electronegativity (Pauling Scale)",
            definition = "Qualitative tendency of an atom in a chemical bond to attract the shared pair of electrons toward itself (dimensionless; not a property of isolated atoms).",
            acrossPeriodTrend = "INCREASES steadily left to right across a period as atomic radius shrinks and Z_eff rises (peaks at F = 3.98).",
            downGroupTrend = "Generally DECREASES down a group as atomic size grows (minimum at Cs = 0.79 / Fr = 0.70).",
            periodDirectionUp = true,
            groupDirectionUp = false,
            samplePeriod2Values = listOf("Li" to 0.98f, "Be" to 1.57f, "B" to 2.04f, "C" to 2.55f, "N" to 3.04f, "O" to 3.44f, "F" to 3.98f),
            unit = "Pauling",
            keyExceptions = listOf(
                "Top 4 Electronegative Elements" to "F (3.98) > O (3.44) > Cl (3.16) > N (3.04) — note Cl > N on Pauling scale!",
                "Hybridisation & Oxidation State Effect" to "EN is not constant for an atom: sp C (3.25) > sp² C (2.75) > sp³ C (2.5); higher oxidation state increases EN (Fe³⁺ > Fe²⁺).",
                "Group 13 Reversal" to "B (2.04) > Tl (2.04/1.62) > Ga (1.81) > In (1.78) > Al (1.61) due to d/f contraction."
            ),
            examRelevance = "Class 10–12 • Organic GOC • NEET • JEE"
        ),
        PeriodicTrendInfo(
            id = "metallic_character",
            title = "Metallic Character (Electropositivity)",
            definition = "Tendency of an element to lose valence electrons and form positive cations (M → Mⁿ⁺ + ne⁻), inversely related to ionisation enthalpy.",
            acrossPeriodTrend = "DECREASES left to right across a period (Metals → Metalloids → Non-metals).",
            downGroupTrend = "INCREASES down a group (e.g., Group 15: N, P nonmetals → As, Sb metalloids → Bi metal).",
            periodDirectionUp = false,
            groupDirectionUp = true,
            samplePeriod2Values = listOf("Li" to 95f, "Be" to 78f, "B" to 45f, "C" to 22f, "N" to 10f, "O" to 5f, "F" to 2f),
            unit = "Relative Index",
            keyExceptions = listOf(
                "Amphoteric Boundary Oxides" to "BeO, Al₂O₃, ZnO, Ga₂O₃, SnO, SnO₂, PbO, PbO₂, Cr₂O₃, V₂O₅ react with BOTH acids and bases!",
                "Coinage & Noble Metals" to "Cu, Ag, Au, Pt are less electropositive metals with high IE₁ and positive reduction potentials."
            ),
            examRelevance = "Class 9–10 Foundation • Board • NEET"
        ),
        PeriodicTrendInfo(
            id = "nonmetallic_character",
            title = "Non-Metallic Character & Oxide Acidity",
            definition = "Tendency of an element to gain or share electrons to complete its octet; non-metal oxides are generally acidic (or neutral: CO, NO, N₂O).",
            acrossPeriodTrend = "INCREASES left to right across a period (Group 17 halogens are the strongest non-metals).",
            downGroupTrend = "DECREASES down a group (F is the most reactive non-metal; I shows slight metallic sheen).",
            periodDirectionUp = true,
            groupDirectionUp = false,
            samplePeriod2Values = listOf("Li" to 5f, "Be" to 20f, "B" to 52f, "C" to 75f, "N" to 88f, "O" to 94f, "F" to 100f),
            unit = "Relative Index",
            keyExceptions = listOf(
                "Neutral Oxides (Memorize!)" to "CO, NO, N₂O, and H₂O are neutral non-metal oxides — neither acidic nor basic.",
                "Cl₂O₇ Acid Strength" to "Cl₂O₇ reacts with water to form HClO₄ (perchloric acid), the strongest simple oxyacid."
            ),
            examRelevance = "Class 10 • Board • NEET • JEE Main"
        ),
        PeriodicTrendInfo(
            id = "reactivity",
            title = "Chemical Reactivity",
            definition = "Ease with which an element undergoes chemical change — highest at the two reactive extremes of a period (Group 1 metals & Group 17 non-metals) and lowest in the middle / Group 18.",
            acrossPeriodTrend = "U-shaped curve: High at Group 1, drops through middle groups, rises sharply to Group 17, then drops to ~0 at Group 18.",
            downGroupTrend = "For METALS (Groups 1–2): INCREASES down the group. For NON-METALS (Group 17): DECREASES down the group (F₂ > Cl₂ > Br₂ > I₂).",
            periodDirectionUp = false,
            groupDirectionUp = true,
            samplePeriod2Values = listOf("Li" to 85f, "Be" to 45f, "B" to 30f, "C" to 25f, "N" to 20f, "O" to 78f, "F" to 100f, "Ne" to 2f),
            unit = "Relative Index",
            keyExceptions = listOf(
                "N₂ Kinetic Inertness" to "N₂ has a huge triple bond enthalpy (941.4 kJ/mol), making it unreactive at room temperature despite high electronegativity.",
                "White vs Red Phosphorus" to "White P₄ is pyrophoric due to 60° bond-angle strain, whereas polymeric Red P is stable in air."
            ),
            examRelevance = "Class 9–10 • Board • JEE Main"
        ),
        PeriodicTrendInfo(
            id = "oxidation_states",
            title = "Valency & Oxidation States",
            definition = "Valency is combining capacity (1→4→1→0 across main groups); oxidation state is the apparent charge assigned assuming ionic bonding with more electronegative partners.",
            acrossPeriodTrend = "Maximum positive oxidation state increases from +1 (Group 1) to +7 (Group 17) and +8 (Os, Ru in Group 8).",
            downGroupTrend = "In p-block (Groups 13–15), lower oxidation state (Group − 2) becomes more stable down the group (Inert Pair Effect). In d-block, HIGHER oxidation states stabilize down the group (CrO₄²⁻ oxidizing vs MoO₄²⁻/WO₄²⁻ stable)!",
            periodDirectionUp = true,
            groupDirectionUp = false,
            samplePeriod2Values = listOf("Li" to 1f, "Be" to 2f, "B" to 3f, "C" to 4f, "N" to 5f, "O" to 2f, "F" to 1f, "Ne" to 0f),
            unit = "Max +ve OS",
            keyExceptions = listOf(
                "Fluorine is ALWAYS -1" to "Never positive (except theoretically/transiently) because F is the most electronegative element.",
                "Oxygen Positive States" to "O is +2 in OF₂ and +1 in O₂F₂, -1 in peroxides (H₂O₂), -½ in superoxides (KO₂).",
                "Opposite d-block vs p-block Stability" to "p-block heavier elements favor LOWER OS (Pb²⁺ > Pb⁴⁺), while d-block heavier elements favor HIGHER OS (W(VI) > Cr(VI))!"
            ),
            examRelevance = "Board • NEET • JEE Main & Advanced"
        )
    )
}
