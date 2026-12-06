package com.example.data.dataset

import com.example.data.model.BlockCurriculum
import com.example.data.model.BlockRevisionCard
import com.example.data.model.ElementBlock

object BlockCurriculumData {

    val allModules: List<BlockCurriculum> = listOf(
        BlockCurriculum(
            key = "S",
            title = "s-Block Elements",
            subtitle = "Group 1 (Alkali Metals) & Group 2 (Alkaline Earth Metals)",
            blockEnum = ElementBlock.S,
            overviewFoundation = "s-Block elements are the soft, highly reactive metals on the far left of the periodic table (Groups 1 and 2). Group 1 metals (Li, Na, K, Rb, Cs) have 1 valence electron and form +1 ions; Group 2 metals (Be, Mg, Ca, Sr, Ba) have 2 valence electrons and form +2 ions.",
            overviewBoard = "Elements in which the last electron enters the outermost s-orbital (ns¹ for Group 1, ns² for Group 2). They have low ionisation enthalpies, large atomic radii, strong electropositive character, and predominantly form ionic compounds (except Li and Be, which show significant covalent character per Fajans' rules).",
            overviewCompetitive = "High-yield JEE/NEET focus: Hydration enthalpy (Li⁺ > Na⁺ > K⁺ > Rb⁺ > Cs⁺) governs aqueous ionic mobility & Li's anomalously negative E° (-3.04 V). Liquid NH₃ solutions form ammoniated electrons (deep blue, paramagnetic, reducing; bronze & diamagnetic when concentrated). Diagonal relationships (Li–Mg, Be–Al) and carbonate/nitrate thermal stability orders are frequently tested.",
            generalProperties = listOf(
                "Electronic Configuration" to "Group 1: [Noble gas] ns¹ | Group 2: [Noble gas] ns²",
                "Atomic & Ionic Radii" to "Largest in their respective periods; increase steadily down the group. M²⁺ < M⁺ < M.",
                "Ionisation Enthalpy" to "Lowest IE₁ in each period (Group 1). Group 2 has higher IE₁ than Group 1 due to smaller size & filled ns².",
                "Hydration Enthalpy" to "Decreases down the group: Li⁺ > Na⁺ > K⁺ > Rb⁺ > Cs⁺ and Be²⁺ > Mg²⁺ > Ca²⁺ > Sr²⁺ > Ba²⁺.",
                "Flame Colours" to "Li: Crimson red | Na: Golden yellow | K: Lilac | Rb: Red-violet | Cs: Blue | Ca: Brick red | Sr: Crimson | Ba: Apple green (Be & Mg give NO Bunsen flame colour).",
                "Reactivity Trends" to "Reactivity toward water & halogens increases down both groups; reducing power in water peaks at Li!"
            ),
            keyTopics = listOf(
                "Anomalous Behaviour of Lithium" to "Exceptionally small size & high polarizing power: hardest alkali metal, forms Li₂O (monoxide) & Li₃N directly, LiCl is deliquescent & soluble in organic solvents, Li₂CO₃ & LiNO₃ decompose on heating.",
                "Anomalous Behaviour of Beryllium" to "Tiny Be²⁺ with high charge density: amphoteric BeO/Be(OH)₂, covalent polymeric BeCl₂, maximum coordination number 4 (no vacant d-orbitals), passive in conc. HNO₃.",
                "Diagonal Relationships (Li–Mg & Be–Al)" to "Similar charge/radius (ionic potential) ratio: Li & Mg both form normal oxides, nitrides, thermally unstable carbonates & hydrated chlorides. Be & Al both form amphoteric oxides, covalent bridged chlorides & methanide carbides (Be₂C, Al₄C₃ → CH₄)."
            ),
            importantExceptions = listOf(
                "Density of K < Na" to "K (0.86 g/cm³) is less dense than Na (0.97 g/cm³) due to unusual volume expansion caused by vacant 3d orbitals: Li < K < Na < Rb < Cs.",
                "Li is Strongest Reducing Agent in Water" to "Despite having the highest IE₁ in Group 1, Li⁺ has enormous hydration enthalpy making ΔH(sub) + IE₁ + ΔH(hyd) most negative (E° = -3.04 V).",
                "Be & Mg Show No Flame Colour" to "Their valence s-electrons are bound too tightly to be excited by an ordinary Bunsen burner flame.",
                "Group 2 Solubility Opposites" to "Hydroxides & fluorides become MORE soluble down Group 2 (lattice energy drops faster), whereas Sulfates & Carbonates become LESS soluble (hydration energy drops faster)."
            ),
            importantCompoundsAndReactions = listOf(
                "Oxides with Excess O₂" to "4Li + O₂ → 2Li₂O (oxide) | 2Na + O₂ → Na₂O₂ (peroxide) | K/Rb/Cs + O₂ → MO₂ (paramagnetic superoxide)",
                "Liquid Ammonia Solutions" to "M + (x+y)NH₃ → [M(NH₃)ₓ]⁺ + [e(NH₃)ᵧ]⁻ (Blue, paramagnetic; on standing slowly forms MNH₂ + ½H₂)",
                "Solvay Process (Na₂CO₃)" to "NH₃ + H₂O + CO₂ + NaCl → NaHCO₃↓ + NH₄Cl (Cannot make K₂CO₃ because KHCO₃ is too soluble!)",
                "Plaster of Paris & Gypsum" to "CaSO₄·2H₂O (Gypsum) —393 K→ CaSO₄·½H₂O (Plaster of Paris); >393 K gives dead-burnt plaster (anhydrous CaSO₄)."
            ),
            mnemonics = listOf(
                "Group 1 (Alkali Metals)" to "LiNa Ki Ruby Ce Friendship → Li, Na, K, Rb, Cs, Fr",
                "Group 2 (Alkaline Earth)" to "Beta Maange Car Scooter Baap Raazi → Be, Mg, Ca, Sr, Ba, Ra",
                "Group 2 Flame Test" to "Ca-Brick, Sr-Crimson, Ba-Apple → Brick-Red, Crimson, Apple-Green"
            ),
            revisionCards = listOf(
                BlockRevisionCard("Aqueous Ionic Mobility", "Order of ionic mobility of alkali metal ions in water?", "Cs⁺ > Rb⁺ > K⁺ > Na⁺ > Li⁺", "Small Li⁺ is heavily hydrated, making its hydrated radius largest and slowest!"),
                BlockRevisionCard("Thermal Stability of Carbonates", "Order of thermal stability of Group 2 carbonates?", "BeCO₃ < MgCO₃ < CaCO₃ < SrCO₃ < BaCO₃", "Larger M²⁺ polarizes CO₃²⁻ less, stabilizing the carbonate."),
                BlockRevisionCard("Solvay Process Trap", "Why can't K₂CO₃ be prepared by Solvay process?", "KHCO₃ is too soluble in water to precipitate out.", "Direct NCERT / NEET favourite question.")
            )
        ),
        BlockCurriculum(
            key = "P",
            title = "p-Block Elements",
            subtitle = "Groups 13 to 18 (Boron Family through Noble Gases)",
            blockEnum = ElementBlock.P,
            overviewFoundation = "p-Block occupies the right side of the periodic table (Groups 13–18) and uniquely contains metals, metalloids, and non-metals including Halogens (Group 17) and Noble Gases (Group 18).",
            overviewBoard = "Last electron enters the np subshell (ns² np¹⁻⁶). Moving down a group, heavier members (Tl, Pb, Bi) prefer an oxidation state two units lower than the group valency due to the Inert Pair Effect. Second-period elements (B, C, N, O, F) show anomalous behavior due to tiny size, high electronegativity, pπ–pπ multiple bonding, and absence of d-orbitals.",
            overviewCompetitive = "Highest-weightage inorganic unit in JEE & NEET! Master: d-block contraction (r(Ga) < r(Al)), lanthanoid contraction (IE₁(Tl) > IE₁(In), IE₁(Pb) > IE₁(Sn)), Group 15–17 hydride boiling points & acid strength, oxyacid structures (P, S, Cl), diborane 3c-2e bonding, back-bonding in BX₃, interhalogens, and Xenon fluorides/oxyfluorides (VSEPR & hydrolysis).",
            generalProperties = listOf(
                "Electronic Configuration" to "ns² np¹ (Grp 13) to ns² np⁶ (Grp 18, except He 1s²).",
                "Inert Pair Effect" to "Reluctance of ns² electrons to participate in bonding in heavier p-block elements due to poor shielding of intervening d & f electrons: Tl⁺ > Tl³⁺, Pb²⁺ > Pb⁴⁺, Bi³⁺ > Bi⁵⁺.",
                "Catenation" to "Self-linking strength: C >> Si > Ge ≈ Sn (Pb shows none); S > O (S₈ ring vs O–O lone pair repulsion).",
                "Allotropy" to "C (Diamond, Graphite, Fullerene), P (White P₄, Red, Black), S (Rhombic α-S₈, Monoclinic β-S₈), O (O₂, O₃).",
                "Oxide Acidity" to "Increases left to right across a period (Al₂O₃ amphoteric → SiO₂ → P₄O₁₀ → SO₃ → Cl₂O₇ strongly acidic) and decreases down a group.",
                "Hydrides & Halides" to "Acid strength increases down Groups 16 & 17 (H₂O < H₂S < H₂Se < H₂Te; HF < HCl < HBr < HI). NH₃, H₂O, HF have anomalously high boiling points via H-bonding."
            ),
            keyTopics = listOf(
                "Group 13–14 Highlights" to "Borax bead test, Diborane (B₂H₆: 4 terminal 2c-2e & 2 bridged 3c-2e banana bonds), Inorganic benzene (B₃N₃H₆), Silicates & Silicones.",
                "Group 15–16 Highlights" to "Ostwald (HNO₃) & Contact (H₂SO₄) processes; P-oxyacids basicity equals number of P–OH groups (H₃PO₂=1, H₃PO₃=2, H₃PO₄=3); S-oxyacids (H₂SO₅ Caro's, H₂S₂O₈ Marshall's).",
                "Group 17–18 Highlights" to "Interhalogens XX', XX'₃ (T-shaped), XX'₅ (square pyramidal), IF₇ (pentagonal bipyramidal); Xenon hydrolysis: XeF₂ → Xe+HF+O₂, XeF₄ → Xe+XeO₃+HF+O₂, XeF₆ → XeOF₄/XeO₂F₂/XeO₃."
            ),
            importantExceptions = listOf(
                "Atomic Radius: Ga < Al" to "Ga (135 pm) is smaller than Al (143 pm) due to poor shielding by 10 3d-electrons!",
                "IE₁ in Group 13" to "B > Tl > Ga > Al > In (W-shaped anomaly caused by 3d & 4f contractions!).",
                "Electron Gain Enthalpy: Cl > F & S > O" to "3p elements (Cl, S) have MORE negative ΔegH than 2p elements (F, O) because tiny 2p orbitals cause strong inter-electronic repulsion.",
                "Bond Dissociation Enthalpy of Halogens" to "Cl₂ > Br₂ > F₂ > I₂ (F–F is weak due to lone-pair–lone-pair repulsion on small F atoms).",
                "Lewis Acidity of Boron Trihalides" to "BF₃ < BCl₃ < BBr₃ < BI₃ (strongest 2pπ–2pπ back-bonding in BF₃ decreases electron deficiency of B)."
            ),
            importantCompoundsAndReactions = listOf(
                "Disproportionation of P₄" to "P₄ + 3NaOH + 3H₂O → PH₃↑ + 3NaH₂PO₂ (Sodium hypophosphite)",
                "Cl₂ with NaOH" to "Cold dil.: NaCl + NaOCl | Hot conc.: 5NaCl + NaClO₃ + 3H₂O",
                "Hydrolysis of XeF₆" to "Complete: XeF₆ + 3H₂O → XeO₃ + 6HF | Partial: XeF₆ + H₂O → XeOF₄ + 2HF",
                "Boric Acid Nature" to "H₃BO₃ + 2H₂O ⇌ [B(OH)₄]⁻ + H₃O⁺ (Monobasic Lewis acid, NOT proton donor)"
            ),
            mnemonics = listOf(
                "Group 13" to "BAl GaIn Tl → Baingan Aloo Gajar In Thaila",
                "Group 14" to "C Si Ge Sn Pb → Kahe Sita Ji Suno Prabhu",
                "Group 15" to "N P As Sb Bi → Nepal Pakistan Australia Sab Bimar",
                "Group 16" to "O S Se Te Po → O Style Se Te Po",
                "Group 17" to "F Cl Br I At → Fir Kal Bahar Aayi Aunty",
                "Group 18" to "He Ne Ar Kr Xe Rn → Heena Neena Aur Kareena Ke X-ray Rangeen"
            ),
            revisionCards = listOf(
                BlockRevisionCard("Group 13 IE₁ Order", "Arrange B, Al, Ga, In, Tl in decreasing IE₁", "B > Tl > Ga > Al > In", "Remember the W-curve: Tl jumps above Ga & Al!"),
                BlockRevisionCard("Halogen Bond Energy", "Decreasing order of X–X bond dissociation enthalpy?", "Cl₂ > Br₂ > F₂ > I₂", "F₂ slips behind Br₂ due to compact lone-pair repulsion."),
                BlockRevisionCard("XeF₄ Structure", "Hybridisation & shape of XeF₄?", "sp³d² — Square Planar (2 lone pairs trans)", "Also XeF₂ = linear, XeOF₄ = square pyramidal.")
            )
        ),
        BlockCurriculum(
            key = "D",
            title = "d-Block (Transition Elements)",
            subtitle = "Groups 3 to 12 — 3d, 4d, 5d & 6d Series",
            blockEnum = ElementBlock.D,
            overviewFoundation = "d-Block metals sit in the center of the periodic table (Groups 3–12). They include familiar metals like Iron, Copper, Silver, Gold, and Titanium — known for strength, colorful compounds, and acting as catalysts.",
            overviewBoard = "General configuration (n-1)d¹⁻¹⁰ ns¹⁻². By IUPAC definition, a transition element has an incompletely filled d-orbital in its ground state or any common oxidation state; therefore Zn, Cd, and Hg (d¹⁰) are d-block elements but NOT true transition elements. They show variable oxidation states, colored ions (d–d transitions), paramagnetism (μ = √(n(n+2)) BM), complexation, interstitial compounds, and catalytic activity.",
            overviewCompetitive = "Key JEE/NEET areas: Electronic exceptions (Cr, Cu, Nb, Mo, Ru, Rh, Pd [4d¹⁰ 5s⁰], Ag, Pt, Au; beware W is 5d⁴ 6s²!), E°(M²⁺/M) irregularities (Cu is ONLY positive +0.34 V in 3d; Mn & Zn anomalies), K₂Cr₂O₇ & KMnO₄ redox equivalents in acidic/neutral/basic media, charge-transfer color of MnO₄⁻/Cr₂O₇²⁻ (d⁰!), and Zr/Hf radii equality from lanthanoid contraction.",
            generalProperties = listOf(
                "Electronic Configuration" to "(n-1)d¹⁻¹⁰ ns¹⁻² (Pd is unique with 4d¹⁰ 5s⁰).",
                "Variable Oxidation States" to "Due to comparable energies of (n-1)d and ns orbitals. Max in 3d: Mn (+7); Max overall: Os, Ru (+8).",
                "Colour of Ions" to "Most ions with d¹–d⁹ are colored via d–d transitions. Note: MnO₄⁻ (purple) & Cr₂O₇²⁻ (orange) are d⁰ — colored via Ligand-to-Metal Charge Transfer (LMCT)!",
                "Magnetic Properties" to "Spin-only magnetic moment μ = √(n(n+2)) BM where n = unpaired d-electrons. Max in 3d ions: Mn²⁺ & Fe³⁺ (d⁵, n=5, μ = 5.92 BM).",
                "Catalytic & Complex Behaviour" to "Variable oxidation states, vacant d-orbitals & high charge/size ratio make them superb catalysts (Fe, V₂O₅, Ni, Pt, Pd) and coordination centers.",
                "Alloys & Interstitial Compounds" to "Similar atomic radii allow easy alloy formation (Brass Cu-Zn, Bronze Cu-Sn). Small H, C, N, B trap in metallic voids giving hard, high-m.p. interstitials (TiC, Mn₄N)."
            ),
            keyTopics = listOf(
                "Potassium Dichromate (K₂Cr₂O₇)" to "Prepared from Chromite ore (FeCr₂O₄). pH equilibrium: 2CrO₄²⁻ (yellow) + 2H⁺ ⇌ Cr₂O₇²⁻ (orange) + H₂O. Oxidizes Fe²⁺ → Fe³⁺, I⁻ → I₂, H₂S → S, Sn²⁺ → Sn⁴⁺ in acid (n-factor = 6).",
                "Potassium Permanganate (KMnO₄)" to "Prepared from Pyrolusite (MnO₂). Acidic: MnO₄⁻ → Mn²⁺ (n=5); Neutral/faintly alkaline: MnO₄⁻ → MnO₂ (n=3, oxidizes I⁻ → IO₃⁻!); Strongly alkaline: MnO₄⁻ → MnO₄²⁻ (n=1).",
                "Standard Electrode Potentials E°(M²⁺/M)" to "Only Cu (+0.34 V) is positive in 3d series (high ΔH_atom + IE₁+IE₂ not compensated by ΔH_hyd). Mn, Ni, Zn have more negative E° than expected."
            ),
            importantExceptions = listOf(
                "10 Major d-Block Config Exceptions" to "3d: Cr (3d⁵4s¹), Cu (3d¹⁰4s¹) | 4d: Nb, Mo, Ru, Rh, Pd (4d¹⁰5s⁰), Ag | 5d: Pt (5d⁹6s¹), Au (5d¹⁰6s¹). NOTE: Tungsten (W) is 5d⁴ 6s²!",
                "Mn & Tc Melting Point Dip" to "Mn has anomalously low m.p. (1519 K) & ΔH_atom in 3d series because its stable half-filled 3d⁵ electrons are tightly held, reducing metallic bonding.",
                "Zn, Cd, Hg Not Transition Metals" to "Full d¹⁰ shells in elemental and +2 states; low melting points (Hg is liquid at 298 K).",
                "Cu⁺ Disproportionation" to "In water, 2Cu⁺(aq) → Cu²⁺(aq) + Cu(s) because hydration enthalpy of Cu²⁺ vastly outweighs Cu's second ionisation enthalpy."
            ),
            importantCompoundsAndReactions = listOf(
                "Chromyl Chloride Test (Cl⁻)" to "K₂Cr₂O₇ + 4NaCl + 6H₂SO₄ → 2CrO₂Cl₂ (red vapor) + 2KHSO₄ + 4NaHSO₄ + 3H₂O",
                "KMnO₄ + I⁻ (Neutral/Alkaline)" to "2MnO₄⁻ + H₂O + I⁻ → 2MnO₂ + 2OH⁻ + IO₃⁻ (Yields iodate, NOT I₂!)",
                "KMnO₄ + I⁻ (Acidic)" to "2MnO₄⁻ + 16H⁺ + 10I⁻ → 2Mn²⁺ + 8H₂O + 5I₂",
                "Cu²⁺ + I⁻ Reaction" to "2Cu²⁺ + 4I⁻ → Cu₂I₂↓ (white) + I₂ (CuI₂ does not exist)"
            ),
            mnemonics = listOf(
                "3d Series (21–30)" to "Science Teacher Vineeta Criplani Man Feko Ni Kyun Zaan → Sc Ti V Cr Mn Fe Co Ni Cu Zn",
                "4d Series (39–48)" to "Yaar Zara Nibhana Maut Tak Rukaawat Raah Mein Pade Aage Kood Jana → Y Zr Nb Mo Tc Ru Rh Pd Ag Cd",
                "5d Series (57, 72–80)" to "La HafTa Warna Re Us Iron Rod Se Pitega Aur Hoga → La Hf Ta W Re Os Ir Pt Au Hg"
            ),
            revisionCards = listOf(
                BlockRevisionCard("Spin-Only Magnetic Moment", "Calculate μ for Fe³⁺ (Z=26) and Cr³⁺ (Z=24)", "Fe³⁺ (3d⁵, n=5) = 5.92 BM | Cr³⁺ (3d³, n=3) = 3.87 BM", "Shortcut: μ ≈ n + 0.9 BM!"),
                BlockRevisionCard("Color of KMnO₄", "Why is MnO₄⁻ intensely purple despite Mn(+7) having 3d⁰?", "Ligand-to-Metal Charge Transfer (O²⁻ → Mn⁷⁺), NOT d–d transition!", "Same for CrO₄²⁻ (yellow) and Cr₂O₇²⁻ (orange)."),
                BlockRevisionCard("Group 10 Configs", "Ground-state configs of Ni, Pd, Pt?", "Ni: 3d⁸4s² | Pd: 4d¹⁰5s⁰ | Pt: 5d⁹6s¹", "All three congeners in Group 10 have different outer subshell occupations!")
            )
        ),
        BlockCurriculum(
            key = "F",
            title = "f-Block (Inner Transition Elements)",
            subtitle = "Lanthanoids (4f: 57–71) & Actinoids (5f: 89–103)",
            blockEnum = ElementBlock.F,
            overviewFoundation = "f-Block elements are the two horizontal rows placed below the main periodic table: Lanthanoids (Period 6, rare-earth metals used in magnets & screens) and Actinoids (Period 7, radioactive elements like Thorium & Uranium).",
            overviewBoard = "Last electron enters the antepenultimate (n-2)f subshell. General configuration: (n-2)f¹⁻¹⁴ (n-1)d⁰⁻¹ ns². Lanthanoids predominantly show +3 oxidation state (with notable +2 for Eu, Yb and +4 for Ce, Tb) and exhibit steady shrinkage in radius called Lanthanoid Contraction. All actinoids are radioactive and exhibit wider oxidation states (+3 to +7).",
            overviewCompetitive = "High-yield JEE/NEET concepts: Exact configs of La, Ce, Gd, Lu and Ac, Th (6d²7s² — zero 5f!), Pa, U, Np, Cm, Lr (7p¹); Lanthanoid contraction consequences (Zr≈Hf, Nb≈Ta, basicity La(OH)₃ > Lu(OH)₃); Mischmetal composition (95% Ln + 5% Fe); Actinoid contraction > Lanthanoid contraction (5f shields even worse than 4f); Eu & Yb metallic radius peaks.",
            generalProperties = listOf(
                "Lanthanoid Config" to "[Xe] 4f¹⁻¹⁴ 5d⁰⁻¹ 6s² (5d¹ only in La, Ce, Gd, Lu).",
                "Actinoid Config" to "[Rn] 5f¹⁻¹⁴ 6d⁰⁻² 7s² (Th has 6d²7s²; Lr has 5f¹⁴7s²7p¹).",
                "Oxidation States" to "Lanthanoids: +3 dominant; Ce⁴⁺ (4f⁰), Tb⁴⁺ (4f⁷), Eu²⁺ (4f⁷), Yb²⁺ (4f¹⁴). Actinoids: +3 to +7 (Np, Pu reach +7) due to close 5f/6d/7s energies.",
                "Lanthanoid Contraction" to "Steady decrease in atomic & Ln³⁺ ionic radii from La³⁺ (106 pm) to Lu³⁺ (85 pm) caused by imperfect shielding of one 4f electron by another as Z increases.",
                "Magnetic & Spectral Properties" to "Sharp f–f absorption bands; La³⁺ (f⁰), Lu³⁺ (f¹⁴), Ce⁴⁺ (f⁰), Yb²⁺ (f¹⁴) are colorless & diamagnetic. Spin-orbit coupling makes μ ≠ spin-only formula.",
                "Chemical Reactivity" to "Silvery electropositive metals; tarnish in air; react with hot water → Ln(OH)₃ + H₂; form carbides LnC₂, nitrides LnN, and oxides Ln₂O₃."
            ),
            keyTopics = listOf(
                "Consequences of Lanthanoid Contraction" to "1) 4d & 5d pairs have almost identical radii (Zr 160 pm ≈ Hf 159 pm; Nb ≈ Ta; Mo ≈ W). 2) Separation of lanthanoids requires ion-exchange chromatography. 3) Basic strength decreases from La(OH)₃ (most basic) to Lu(OH)₃ (least basic). 4) 5d metals have very high densities & higher IE₁ than 4d.",
                "Lanthanoids vs Actinoids" to "Lanthanoids: only Pm radioactive, max +4 state, less complex formation, no oxocations, 4f binding stronger. Actinoids: ALL radioactive, up to +7 state, stronger complexation, form oxocations (UO₂²⁺, PuO₂²⁺, NpO₂⁺), greater contraction (5f poorer shielding)."
            ),
            importantExceptions = listOf(
                "Metallic Radius Peaks at Eu & Yb" to "Eu & Yb have anomalously large metallic radii & low melting points because they contribute only 2 electrons to the metallic band to retain 4f⁷ / 4f¹⁴.",
                "Thorium Has NO 5f Electrons" to "Th (Z=90) is [Rn] 6d² 7s² — a classic JEE trap!",
                "Lawrencium (Z=103) Ends in 7p¹" to "Relativistic stabilization places 7p₁/₂ below 6d, giving [Rn] 5f¹⁴ 7s² 7p¹.",
                "Nobelium Prefers +2 State" to "Unlike other actinoids (+3), No²⁺ (5f¹⁴) is more stable than No³⁺ in aqueous solution."
            ),
            importantCompoundsAndReactions = listOf(
                "Mischmetal Alloy" to "~95% Lanthanoid metal (mainly Ce, La, Nd) + ~5% Fe + traces of S, C, Ca, Al — used in Mg-based alloy bullets & lighter flints.",
                "Ce⁴⁺ as Analytical Oxidant" to "Ce⁴⁺ + Fe²⁺ → Ce³⁺ + Fe³⁺ (E° = +1.74 V; quantitative cerimetric titration)",
                "Ln with Hot Water / Acids" to "2Ln + 6H₂O → 2Ln(OH)₃ + 3H₂↑ | 2Ln + 6H⁺ → 2Ln³⁺ + 3H₂↑"
            ),
            mnemonics = listOf(
                "Lanthanoids (58–71)" to "Ce Pr Nd Pm Sm Eu Gd Tb Dy Ho Er Tm Yb Lu → Seene Par Nadiyan Prem Ki Samayi, Yun Gadgad Tab Dil Hua, Are Tum Yahan Bhi Lute!",
                "Actinoids (90–103)" to "Th Pa U Np Pu Am Cm Bk Cf Es Fm Md No Lr → Thode Pehelwan Unse Niptenge, Purane Aam Kam Bikenge, Cafe Mein Aise Farmaye Madam Nasta Lao!"
            ),
            revisionCards = listOf(
                BlockRevisionCard("Basicity of Ln(OH)₃", "Which is more basic: La(OH)₃ or Lu(OH)₃?", "La(OH)₃ is MORE basic than Lu(OH)₃.", "Smaller Lu³⁺ increases covalent character (Fajans' rule), weakening OH⁻ release."),
                BlockRevisionCard("Radioactive Lanthanoid", "Which single lanthanoid is radioactive?", "Promethium (Pm, Z = 61)", "All other 14 lanthanoids have stable isotopes."),
                BlockRevisionCard("4f Elements with 5d¹", "Which elements in 57–71 contain a 5d¹ electron?", "La (57), Ce (58), Gd (64), and Lu (71)", "Memorize: La-Ce-Gd-Lu!")
            )
        ),
        BlockCurriculum(
            key = "H_HE",
            title = "Special Focus: Hydrogen & Helium",
            subtitle = "The Two Period-1 Anomalies of the Periodic Table",
            blockEnum = null,
            overviewFoundation = "Period 1 has only two elements: Hydrogen (Z=1) and Helium (Z=2). Both are unique! Hydrogen behaves partly like Group 1 metals and partly like Group 17 halogens, while Helium has 2 s-electrons yet sits with the noble gases in Group 18.",
            overviewBoard = "Hydrogen (1s¹) has high IE₁ (1312 kJ/mol, halogen-like) yet forms H⁺ (alkali-like, exists as H₃O⁺ in water) and H⁻ (hydride, halogen-like). Helium (1s²) is electronically an s-block element (filled 1s² duplet) placed in Group 18 because of its completely closed valence shell and chemical inertness.",
            overviewCompetitive = "JEE/NEET focus: Ortho vs Para dihydrogen (spin isomers; 75%:25% at 300 K), Hydride types (Ionic/Saline NaH/CaH₂, Covalent/Molecular electron-deficient B₂H₆ / precise CH₄ / rich NH₃, Metallic/Interstitial non-stoichiometric LaH₂.₈₇), H₂O₂ volume strength (10V ≈ 3.035% w/v ≈ 0.89 M) & non-planar open-book structure, and Helium's record IE₁ (2372 kJ/mol).",
            generalProperties = listOf(
                "Hydrogen Dual Resemblance" to "Like Group 1: 1s¹ valence electron, forms H⁺, electropositive in HCl/H₂O, reducing agent. Like Group 17: 1e⁻ short of noble gas He, forms diatomic H₂, high IE₁, forms covalent compounds & H⁻ ion.",
                "Isotopes of Hydrogen" to "Protium (¹₁H, 99.985%, 0 neutrons), Deuterium (²₁H/D, 0.015%, heavy water D₂O moderator), Tritium (³₁H/T, radioactive β⁻ emitter, t½ = 12.33 yr).",
                "Helium Block Placement" to "Differentiating electron enters 1s orbital → strictly s-block! Placed in Group 18 (p-block column) solely due to closed-shell noble gas properties."
            ),
            keyTopics = listOf(
                "Three Classes of Hydrides" to "1) Ionic/Saline (s-block except Be, Mg): crystalline, conduct electricity molten, liberate H₂ at anode & with water. 2) Covalent (p-block): electron-deficient (B₂H₆), electron-precise (CH₄), electron-rich (NH₃, H₂O, HF). 3) Metallic/Interstitial (d & f block, except Groups 7, 8, 9 'Hydride Gap' + CrH only).",
                "Water & H₂O₂" to "Ice has open hexagonal cage H-bonded structure (less dense than liquid water, max density at 4 °C). H₂O₂ has open-book non-planar structure (dihedral angle 111.5° gas, 90.2° solid)."
            ),
            importantExceptions = listOf(
                "Hydride Gap" to "Metals of Groups 7, 8, and 9 do NOT form hydrides (and in Group 6, only Cr forms CrH).",
                "Helium's Unique Group 18 Status" to "Only noble gas with ns² (1s²) rather than ns²np⁶; highest IE₁ of all 118 elements (2372.3 kJ/mol)."
            ),
            importantCompoundsAndReactions = listOf(
                "Syngas & Water-Gas Shift" to "C + H₂O (1270 K) → CO + H₂ (Syngas) | CO + H₂O —FeCrO₄, 673 K→ CO₂ + H₂",
                "Saline Hydride Hydrolysis" to "NaH + H₂O → NaOH + H₂↑ | CaH₂ (Hydrolith) + 2H₂O → Ca(OH)₂ + 2H₂↑"
            ),
            mnemonics = listOf(
                "Hydride Gap Groups" to "7–8–9 = No Hydride Mine (except CrH in Group 6)!"
            ),
            revisionCards = listOf(
                BlockRevisionCard("Why He is in Group 18?", "He has 1s² configuration. Which block is it in?", "s-block electronically, placed in Group 18 chemically.", "Closed shell inertness matches Group 18 noble gases."),
                BlockRevisionCard("Hydride Gap", "Which d-block groups do NOT form metal hydrides?", "Groups 7, 8, and 9", "Classic NCERT Hydrogen chapter question.")
            )
        )
    )

    fun getModule(key: String): BlockCurriculum =
        allModules.firstOrNull { it.key == key } ?: allModules.first()
}
