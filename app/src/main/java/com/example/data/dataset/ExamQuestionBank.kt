package com.example.data.dataset

import com.example.data.model.*

/**
 * Curated, scientifically verified question bank across all 5 learning levels and all 14 formats.
 * Strictly distinguishes NCERT-Based, Board-Style, Original Practice, and Verified Concept PYQ styles
 * without fabricating fake PYQ exam years.
 */
object ExamQuestionBank {

    val curatedQuestions: List<QuizQuestion> = listOf(
        // ==================== LEVEL 1: CLASS 9–10 FOUNDATION ====================
        QuizQuestion(
            id = "fnd_01",
            prompt = "Modern Periodic Law states that the physical and chemical properties of elements are periodic functions of their:",
            format = QuestionFormat.SINGLE_MCQ,
            options = listOf("Atomic mass", "Atomic number", "Mass number", "Number of neutrons"),
            correctIndices = setOf(1),
            explanation = "Henry Moseley's X-ray spectra (1913) showed atomic number (Z, proton count) is the fundamental periodic property, resolving Mendeleev's Ar/K, Co/Ni, and Te/I inversions.",
            level = LearningLevel.FOUNDATION,
            exam = TargetExam.CBSE_BOARD,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "Modern Periodic Law",
            difficulty = QuizDifficulty.BEGINNER
        ),
        QuizQuestion(
            id = "fnd_02",
            prompt = "Which set contains ONLY metalloids (semimetals)?",
            format = QuestionFormat.SINGLE_MCQ,
            options = listOf("B, Si, Ge, As", "Na, Mg, Al, Si", "C, N, O, F", "Fe, Co, Ni, Cu"),
            correctIndices = setOf(0),
            explanation = "Boron (B), Silicon (Si), Germanium (Ge), and Arsenic (As) lie along the zig-zag metalloid boundary of the p-block.",
            level = LearningLevel.FOUNDATION,
            exam = TargetExam.CBSE_BOARD,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "Metals & Metalloids",
            block = ElementBlock.P,
            difficulty = QuizDifficulty.BEGINNER
        ),
        QuizQuestion(
            id = "fnd_03",
            prompt = "An element X has electronic shell distribution 2, 8, 7. Identify its Period, Group, and Valency.",
            format = QuestionFormat.SINGLE_MCQ,
            options = listOf(
                "Period 3, Group 17, Valency 1",
                "Period 3, Group 7, Valency 7",
                "Period 2, Group 17, Valency 1",
                "Period 3, Group 15, Valency 3"
            ),
            correctIndices = setOf(0),
            explanation = "3 shells (K=2, L=8, M=7) → Period 3. 7 valence electrons → Group 17 (Chlorine, Z=17). Valency = 8 − 7 = 1.",
            level = LearningLevel.FOUNDATION,
            exam = TargetExam.STATE_BOARD,
            sourceType = QuestionSourceType.BOARD_STYLE,
            topicTag = "Groups & Periods",
            block = ElementBlock.P,
            elementZ = 17,
            difficulty = QuizDifficulty.EASY
        ),
        QuizQuestion(
            id = "fnd_04",
            prompt = "Among the first 20 elements, which element is a noble gas in Period 3?",
            format = QuestionFormat.SINGLE_MCQ,
            options = listOf("Neon (Ne)", "Argon (Ar)", "Helium (He)", "Chlorine (Cl)"),
            correctIndices = setOf(1),
            explanation = "Argon (Z = 18, shells 2, 8, 8) completes Period 3 in Group 18.",
            level = LearningLevel.FOUNDATION,
            exam = TargetExam.CBSE_BOARD,
            sourceType = QuestionSourceType.ORIGINAL_PRACTICE,
            topicTag = "First 20 Elements",
            block = ElementBlock.P,
            elementZ = 18,
            difficulty = QuizDifficulty.BEGINNER
        ),

        // ==================== LEVEL 2: CLASS 11–12 BOARD (CBSE & STATE) ====================
        QuizQuestion(
            id = "brd_01",
            prompt = "Why is the first ionisation enthalpy of Nitrogen (1402 kJ/mol) greater than that of Oxygen (1314 kJ/mol)?",
            format = QuestionFormat.SINGLE_MCQ,
            options = listOf(
                "Nitrogen has a larger atomic radius than Oxygen",
                "Nitrogen has a half-filled 2p³ configuration with extra exchange stability, while Oxygen has paired electrons in one 2p orbital",
                "Oxygen is more metallic than Nitrogen",
                "Nitrogen has higher nuclear charge than Oxygen"
            ),
            correctIndices = setOf(1),
            explanation = "N (1s² 2s² 2p³) has symmetrical half-filled 2p orbitals. O (1s² 2s² 2p⁴) has one doubly-occupied 2p orbital experiencing electron-electron repulsion, lowering IE₁.",
            level = LearningLevel.BOARD,
            exam = TargetExam.CBSE_BOARD,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "Ionisation Enthalpy",
            block = ElementBlock.P,
            elementZ = 7,
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "brd_02",
            prompt = "Arrange the isoelectronic ions N³⁻, O²⁻, F⁻, Na⁺, Mg²⁺, Al³⁺ in INCREASING order of ionic radius.",
            format = QuestionFormat.ORDER_ARRANGEMENT,
            options = listOf(
                "Al³⁺ < Mg²⁺ < Na⁺ < F⁻ < O²⁻ < N³⁻",
                "N³⁻ < O²⁻ < F⁻ < Na⁺ < Mg²⁺ < Al³⁻",
                "F⁻ < O²⁻ < N³⁻ < Al³⁺ < Mg²⁺ < Na⁺",
                "Na⁺ < Mg²⁺ < Al³⁺ < F⁻ < O²⁻ < N³⁻"
            ),
            correctIndices = setOf(0),
            explanation = "All six ions have 10 electrons. Greater nuclear charge Z pulls the 10-electron cloud tighter: Al³⁺ (Z=13) is smallest and N³⁻ (Z=7) is largest.",
            level = LearningLevel.BOARD,
            exam = TargetExam.CBSE_BOARD,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "Ionic Radius",
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "brd_03",
            prompt = "Short Answer (2 Marks — CBSE/State Board): Explain why Zinc (Z=30), Cadmium (Z=48), and Mercury (Z=80) are d-block elements but NOT regarded as true transition elements.",
            subPrompt = "Write or mentally formulate your key points, then tap Reveal Model Answer to self-assess.",
            format = QuestionFormat.SHORT_ANSWER,
            correctNumericAnswer = "A transition element is defined by IUPAC as an element having an incompletely filled d-orbital in its ground state or any common oxidation state. Zn (3d¹⁰ 4s²), Cd (4d¹⁰ 5s²), and Hg (5d¹⁰ 6s²) have completely filled d¹⁰ configurations in both their elemental states and their common +2 oxidation states (M²⁺ = d¹⁰).",
            explanation = "Marking Rubric: 1 mark for IUPAC definition of incomplete d-subshell; 1 mark for showing d¹⁰ configuration in both ground state and M²⁺ ion.",
            level = LearningLevel.BOARD,
            exam = TargetExam.CBSE_BOARD,
            sourceType = QuestionSourceType.BOARD_STYLE,
            topicTag = "d-Block Classification",
            block = ElementBlock.D,
            elementZ = 30,
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "brd_04",
            prompt = "Descriptive Board Question (3 Marks — CBSE/State Board): What is Lanthanoid Contraction? State its cause and two major consequences in the periodic table.",
            subPrompt = "Think through definition, shielding cause, and two consequences before checking the rubric.",
            format = QuestionFormat.DESCRIPTIVE_BOARD,
            correctNumericAnswer = "1) Definition: Steady decrease in atomic and Ln³⁺ ionic radii from La (57) to Lu (71). 2) Cause: Poor shielding effect of intervening 4f electrons as nuclear charge increases by +1 each step. 3) Consequences: (a) Nearly identical atomic radii of 4d & 5d pairs like Zr (160 pm) ≈ Hf (159 pm) making separation difficult; (b) Decrease in basic strength of hydroxides from La(OH)₃ to Lu(OH)₃.",
            explanation = "Full 3-mark NCERT Board answer structure: 1 mark definition + 1 mark poor 4f shielding + 1 mark for any two verified consequences.",
            level = LearningLevel.BOARD,
            exam = TargetExam.STATE_BOARD,
            sourceType = QuestionSourceType.BOARD_STYLE,
            topicTag = "Lanthanoid Contraction",
            block = ElementBlock.F,
            elementZ = 57,
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "brd_05",
            prompt = "What is the official IUPAC name and symbol for the element with atomic number Z = 117 (provisional name Ununseptium)?",
            format = QuestionFormat.SINGLE_MCQ,
            options = listOf("Tennessine (Ts)", "Oganesson (Og)", "Nihonium (Nh)", "Livermorium (Lv)"),
            correctIndices = setOf(0),
            explanation = "Z=113 Nihonium (Nh), Z=114 Flerovium (Fl), Z=115 Moscovium (Mc), Z=116 Livermorium (Lv), Z=117 Tennessine (Ts), Z=118 Oganesson (Og).",
            level = LearningLevel.BOARD,
            exam = TargetExam.CBSE_BOARD,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "IUPAC Nomenclature Z>100",
            block = ElementBlock.P,
            elementZ = 117,
            difficulty = QuizDifficulty.EASY
        ),

        // ==================== LEVEL 3: NEET LEVEL (NCERT LINE-BY-LINE, A/R, STATEMENTS) ====================
        QuizQuestion(
            id = "neet_01",
            prompt = "Assertion (A): Chlorine has a more negative electron gain enthalpy than Fluorine.\nReason (R): Adding an electron to the compact 2p subshell of Fluorine suffers stronger inter-electronic repulsion than adding it to the larger 3p subshell of Chlorine.",
            format = QuestionFormat.ASSERTION_REASON,
            options = listOf(
                "Both A and R are true, and R is the correct explanation of A",
                "Both A and R are true, but R is NOT the correct explanation of A",
                "A is true, but R is false",
                "A is false, but R is true"
            ),
            correctIndices = setOf(0),
            explanation = "ΔegH(Cl) = -349 kJ/mol vs ΔegH(F) = -328 kJ/mol. The compact n=2 shell of F repels the incoming electron more strongly than n=3 in Cl.",
            level = LearningLevel.NEET,
            exam = TargetExam.NEET,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "Electron Gain Enthalpy",
            block = ElementBlock.P,
            elementZ = 17,
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "neet_02",
            prompt = "Statement I: In Group 13, the atomic radius of Gallium (135 pm) is smaller than that of Aluminium (143 pm).\nStatement II: The presence of 10 poorly shielding 3d electrons in Gallium increases effective nuclear charge on its outer electrons.",
            format = QuestionFormat.STATEMENT_BASED,
            options = listOf(
                "Both Statement I and Statement II are correct",
                "Both Statement I and Statement II are incorrect",
                "Statement I is correct, Statement II is incorrect",
                "Statement I is incorrect, Statement II is correct"
            ),
            correctIndices = setOf(0),
            explanation = "Direct NCERT Class XI p-Block concept: d-block contraction makes r(Ga) < r(Al) and IE₁(Ga) slightly > IE₁(Al).",
            level = LearningLevel.NEET,
            exam = TargetExam.NEET,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "p-Block Exceptions",
            block = ElementBlock.P,
            elementZ = 31,
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "neet_03",
            prompt = "Identify the INCORRECT statement regarding s-Block elements:",
            format = QuestionFormat.IDENTIFY_INCORRECT,
            options = listOf(
                "Lithium is the strongest reducing agent among alkali metals in aqueous solution",
                "BeO and Be(OH)₂ are amphoteric in nature",
                "Potassium carbonate (K₂CO₃) is commercially manufactured by the Solvay process",
                "Beryllium and Magnesium do not impart characteristic colours to a Bunsen flame"
            ),
            correctIndices = setOf(2),
            explanation = "K₂CO₃ CANNOT be prepared by the Solvay process because KHCO₃ is too soluble in water to precipitate upon passing CO₂.",
            level = LearningLevel.NEET,
            exam = TargetExam.NEET,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "s-Block Compounds",
            block = ElementBlock.S,
            elementZ = 19,
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "neet_04",
            prompt = "Match List-I (Element) with List-II (Ground-State Configuration):\n(A) Cr (Z=24)  |  (B) Pd (Z=46)  |  (C) Gd (Z=64)  |  (D) Cu (Z=29)\n(i) [Kr] 4d¹⁰ 5s⁰   (ii) [Ar] 3d⁵ 4s¹   (iii) [Ar] 3d¹⁰ 4s¹   (iv) [Xe] 4f⁷ 5d¹ 6s²",
            format = QuestionFormat.MATCH_FOLLOWING,
            options = listOf(
                "A-(ii), B-(i), C-(iv), D-(iii)",
                "A-(iii), B-(i), C-(iv), D-(ii)",
                "A-(ii), B-(iv), C-(i), D-(iii)",
                "A-(i), B-(ii), C-(iv), D-(iii)"
            ),
            correctIndices = setOf(0),
            explanation = "Cr = [Ar] 3d⁵ 4s¹; Pd = [Kr] 4d¹⁰ 5s⁰ (unique zero s-electrons!); Gd = [Xe] 4f⁷ 5d¹ 6s²; Cu = [Ar] 3d¹⁰ 4s¹.",
            level = LearningLevel.NEET,
            exam = TargetExam.NEET,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "Configuration Exceptions",
            block = ElementBlock.D,
            elementZ = 46,
            difficulty = QuizDifficulty.HARD
        ),
        QuizQuestion(
            id = "neet_05",
            prompt = "Assertion (A): Basic strength of lanthanoid hydroxides increases from La(OH)₃ to Lu(OH)₃.\nReason (R): Due to lanthanoid contraction, the size of Ln³⁺ ions decreases regularly from La³⁺ to Lu³⁺.",
            format = QuestionFormat.ASSERTION_REASON,
            options = listOf(
                "Both A and R are true, and R is the correct explanation of A",
                "Both A and R are true, but R is NOT the correct explanation of A",
                "A is true, but R is false",
                "A is false, but R is true"
            ),
            correctIndices = setOf(3),
            explanation = "A is FALSE: As Ln³⁺ shrinks from La³⁺ to Lu³⁺ (R is true), covalent character of the Ln–OH bond INCREASES (Fajans' rule), so basicity DECREASES from La(OH)₃ to Lu(OH)₃!",
            level = LearningLevel.NEET,
            exam = TargetExam.NEET,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "Lanthanoid Contraction",
            block = ElementBlock.F,
            elementZ = 71,
            difficulty = QuizDifficulty.HARD
        ),

        // ==================== LEVEL 4: JEE MAIN LEVEL ====================
        QuizQuestion(
            id = "jm_01",
            prompt = "What is the correct decreasing order of First Ionisation Enthalpy (IE₁) for Group 13 elements?",
            format = QuestionFormat.PERIODIC_TREND,
            options = listOf(
                "B > Tl > Ga > Al > In",
                "B > Al > Ga > In > Tl",
                "B > Ga > Al > In > Tl",
                "Tl > B > Ga > Al > In"
            ),
            correctIndices = setOf(0),
            explanation = "Classic W-shaped Group 13 anomaly: B (801) > Tl (589, 4f contraction) > Ga (579, 3d contraction) > Al (577) > In (558 kJ/mol).",
            level = LearningLevel.JEE_MAIN,
            exam = TargetExam.JEE_MAIN,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "Group 13 IE₁ Anomaly",
            block = ElementBlock.P,
            elementZ = 81,
            difficulty = QuizDifficulty.HARD
        ),
        QuizQuestion(
            id = "jm_02",
            prompt = "Calculate the spin-only magnetic moment (in BM) of Mn²⁺ (Z = 25), rounded to the nearest integer.",
            subPrompt = "Use μ = √(n(n + 2)) BM and enter the nearest whole number.",
            format = QuestionFormat.INTEGER_NUMERICAL,
            correctNumericAnswer = "6",
            explanation = "Mn (Z=25) is [Ar] 3d⁵ 4s² → Mn²⁺ is [Ar] 3d⁵ with n = 5 unpaired electrons. μ = √(5 × 7) = √35 ≈ 5.92 BM → rounds to 6.",
            level = LearningLevel.JEE_MAIN,
            exam = TargetExam.JEE_MAIN,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "Magnetic Properties",
            block = ElementBlock.D,
            elementZ = 25,
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "jm_03",
            prompt = "Which of the following is the correct order of the magnitude (negative value) of electron gain enthalpy for Group 16 elements?",
            format = QuestionFormat.ORDER_ARRANGEMENT,
            options = listOf(
                "S > Se > Te > Po > O",
                "O > S > Se > Te > Po",
                "S > O > Se > Te > Po",
                "Te > Se > S > O > Po"
            ),
            correctIndices = setOf(0),
            explanation = "NCERT data: S (-200) > Se (-195) > Te (-190) > Po (-174) > O (-141 kJ/mol). Compact 2p repulsion pushes Oxygen to the VERY BOTTOM of Group 16!",
            level = LearningLevel.JEE_MAIN,
            exam = TargetExam.JEE_MAIN,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "Electron Gain Enthalpy",
            block = ElementBlock.P,
            elementZ = 16,
            difficulty = QuizDifficulty.HARD
        ),
        QuizQuestion(
            id = "jm_04",
            prompt = "Which 3d transition element is the ONLY one with a POSITIVE standard electrode potential E°(M²⁺/M)?",
            format = QuestionFormat.CONCEPTUAL_APP,
            options = listOf("Copper (Cu)", "Zinc (Zn)", "Nickel (Ni)", "Chromium (Cr)"),
            correctIndices = setOf(0),
            explanation = "E°(Cu²⁺/Cu) = +0.34 V because the high sum of atomisation enthalpy + IE₁ + IE₂ is not compensated by Cu²⁺ hydration enthalpy. Hence Cu cannot liberate H₂ from dilute HCl.",
            level = LearningLevel.JEE_MAIN,
            exam = TargetExam.JEE_MAIN,
            sourceType = QuestionSourceType.NCERT_BASED,
            topicTag = "d-Block Electrode Potentials",
            block = ElementBlock.D,
            elementZ = 29,
            difficulty = QuizDifficulty.MEDIUM
        ),
        QuizQuestion(
            id = "jm_05",
            prompt = "How many 5f electrons are present in the ground-state electronic configuration of Thorium (Z = 90)?",
            subPrompt = "Enter an integer (0–14).",
            format = QuestionFormat.INTEGER_NUMERICAL,
            correctNumericAnswer = "0",
            explanation = "Thorium (Z=90) is a famous f-block exception with ground state [Rn] 6d² 7s² — it has ZERO 5f electrons!",
            level = LearningLevel.JEE_MAIN,
            exam = TargetExam.JEE_MAIN,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "Actinoid Configurations",
            block = ElementBlock.F,
            elementZ = 90,
            difficulty = QuizDifficulty.HARD
        ),
        QuizQuestion(
            id = "jm_06",
            prompt = "Identify the correct ground-state electronic configuration of Tungsten (W, Z = 74):",
            format = QuestionFormat.ELECTRONIC_CONFIG,
            options = listOf(
                "[Xe] 4f¹⁴ 5d⁴ 6s²",
                "[Xe] 4f¹⁴ 5d⁵ 6s¹",
                "[Xe] 4f¹⁴ 5d⁶ 6s⁰",
                "[Xe] 4f¹³ 5d⁵ 6s²"
            ),
            correctIndices = setOf(0),
            explanation = "Classic JEE trap! While Group 6 congeners Cr (3d⁵4s¹) and Mo (4d⁵5s¹) are exceptions, Tungsten (W) has [Xe] 4f¹⁴ 5d⁴ 6s² due to relativistic stabilization of 6s!",
            level = LearningLevel.JEE_MAIN,
            exam = TargetExam.JEE_MAIN,
            sourceType = QuestionSourceType.ORIGINAL_PRACTICE,
            topicTag = "d-Block Configurations",
            block = ElementBlock.D,
            elementZ = 74,
            difficulty = QuizDifficulty.HARD
        ),

        // ==================== LEVEL 5: JEE ADVANCED LEVEL (MULTI-CORRECT, MATRIX, INTEGER) ====================
        QuizQuestion(
            id = "ja_01",
            prompt = "MULTIPLE CORRECT (+4 / partial / -2): Which of the following statements about periodic properties and exceptions are CORRECT?",
            subPrompt = "Select ALL correct options (1 or more).",
            format = QuestionFormat.MULTIPLE_CORRECT,
            options = listOf(
                "Second ionisation enthalpy of Oxygen is greater than that of Nitrogen (IE₂(O) > IE₂(N))",
                "TlI₃ is an ionic compound containing Tl⁺ and linear I₃⁻ ions",
                "Metallic radii of Europium (Eu) and Ytterbium (Yb) show sharp upward peaks in the lanthanoid series",
                "Bond dissociation enthalpy order of halogens is F₂ > Cl₂ > Br₂ > I₂"
            ),
            correctIndices = setOf(0, 1, 2),
            explanation = "(A) True: O⁺ is half-filled 2p³ so IE₂(O) > IE₂(N). (B) True: Due to inert pair effect, Tl⁺(I₃⁻) forms rather than Tl³⁺(I⁻)₃. (C) True: Eu & Yb contribute 2e⁻ to metallic lattice (4f⁷/4f¹⁴). (D) False: Cl₂ > Br₂ > F₂ > I₂.",
            level = LearningLevel.JEE_ADVANCED,
            exam = TargetExam.JEE_ADVANCED,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "Multi-Concept Periodic Exceptions",
            difficulty = QuizDifficulty.JEE_ADVANCED
        ),
        QuizQuestion(
            id = "ja_02",
            prompt = "MULTIPLE CORRECT: Select ALL pairs of elements that exhibit nearly identical atomic/metallic radii due to poor shielding of 4f electrons (Lanthanoid Contraction):",
            subPrompt = "Select ALL correct options.",
            format = QuestionFormat.MULTIPLE_CORRECT,
            options = listOf(
                "Zirconium (Zr) and Hafnium (Hf)",
                "Niobium (Nb) and Tantalum (Ta)",
                "Molybdenum (Mo) and Tungsten (W)",
                "Aluminium (Al) and Gallium (Ga)"
            ),
            correctIndices = setOf(0, 1, 2),
            explanation = "Zr/Hf, Nb/Ta, and Mo/W are 4d/5d pairs contracted by intervening 4f electrons (Lanthanoid Contraction). Al/Ga contraction is caused by 3d electrons (d-block contraction), NOT 4f electrons!",
            level = LearningLevel.JEE_ADVANCED,
            exam = TargetExam.JEE_ADVANCED,
            sourceType = QuestionSourceType.ORIGINAL_PRACTICE,
            topicTag = "Lanthanoid vs d-Block Contraction",
            block = ElementBlock.F,
            difficulty = QuizDifficulty.JEE_ADVANCED
        ),
        QuizQuestion(
            id = "ja_03",
            prompt = "MATRIX MATCH: Match the Xenon / Halogen species in Column I with their Geometry & Lone Pairs on Central Atom in Column II:\nP) XeF₄   Q) XeOF₄   R) ClF₃   S) I₃⁻\n1) Square planar, 2 LP   2) Square pyramidal, 1 LP   3) T-shaped, 2 LP   4) Linear, 3 LP",
            format = QuestionFormat.MATRIX_MATCH,
            options = listOf(
                "P→1, Q→2, R→3, S→4",
                "P→2, Q→1, R→3, S→4",
                "P→1, Q→2, R→4, S→3",
                "P→3, Q→2, R→1, S→4"
            ),
            correctIndices = setOf(0),
            explanation = "XeF₄ (sp³d², 4 BP + 2 LP → square planar); XeOF₄ (sp³d², 5 BP + 1 LP → square pyramidal); ClF₃ (sp³d, 3 BP + 2 LP → bent T-shaped); I₃⁻ (sp³d, 2 BP + 3 LP → linear).",
            level = LearningLevel.JEE_ADVANCED,
            exam = TargetExam.JEE_ADVANCED,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "p-Block Molecular Structures",
            block = ElementBlock.P,
            elementZ = 54,
            difficulty = QuizDifficulty.JEE_ADVANCED
        ),
        QuizQuestion(
            id = "ja_04",
            prompt = "INTEGER TYPE (JEE Advanced): Among the following oxides, how many are AMPHOTERIC in nature?\nBeO, MgO, Al₂O₃, ZnO, CO, NO, SnO₂, PbO, Cl₂O₇, Cr₂O₃",
            subPrompt = "Count strictly the amphoteric oxides and enter an integer.",
            format = QuestionFormat.INTEGER_NUMERICAL,
            correctNumericAnswer = "6",
            explanation = "Amphoteric (6): BeO, Al₂O₃, ZnO, SnO₂, PbO, Cr₂O₃. Others: MgO (basic), CO & NO (neutral), Cl₂O₇ (strongly acidic).",
            level = LearningLevel.JEE_ADVANCED,
            exam = TargetExam.JEE_ADVANCED,
            sourceType = QuestionSourceType.ORIGINAL_PRACTICE,
            topicTag = "Acidic/Basic/Amphoteric Oxides",
            difficulty = QuizDifficulty.JEE_ADVANCED
        ),
        QuizQuestion(
            id = "ja_05",
            prompt = "MULTIPLE CORRECT: Identify ALL statements that are TRUE regarding KMnO₄ and K₂Cr₂O₇:",
            subPrompt = "Select ALL correct options.",
            format = QuestionFormat.MULTIPLE_CORRECT,
            options = listOf(
                "Both MnO₄⁻ and Cr₂O₇²⁻ owe their intense colour to Ligand-to-Metal Charge Transfer (LMCT), not d–d transitions",
                "In neutral or faintly alkaline medium, MnO₄⁻ oxidizes I⁻ to iodate (IO₃⁻)",
                "Cr₂O₇²⁻ ion contains two tetrahedral CrO₄ units sharing one oxygen atom with six equivalent terminal Cr–O bonds",
                "Both KMnO₄ and K₂Cr₂O₇ are strongly paramagnetic due to unpaired d-electrons"
            ),
            correctIndices = setOf(0, 1, 2),
            explanation = "(A), (B), (C) are true! (D) is FALSE: Mn(+7) and Cr(+6) are both d⁰, so both KMnO₄ and K₂Cr₂O₇ are diamagnetic (with tiny temperature-independent paramagnetism).",
            level = LearningLevel.JEE_ADVANCED,
            exam = TargetExam.JEE_ADVANCED,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "d-Block Oxoanions",
            block = ElementBlock.D,
            elementZ = 25,
            difficulty = QuizDifficulty.JEE_ADVANCED
        ),
        QuizQuestion(
            id = "ja_06",
            prompt = "INTEGER TYPE (JEE Advanced): Among the elements La(57), Ce(58), Pr(59), Eu(63), Gd(64), Tb(65), Yb(70), Lu(71), how many have exactly ONE electron in the 5d subshell in their ground state?",
            subPrompt = "Enter an integer.",
            format = QuestionFormat.INTEGER_NUMERICAL,
            correctNumericAnswer = "4",
            explanation = "Exactly 4 lanthanoids possess 5d¹ in ground state: La ([Xe]5d¹6s²), Ce ([Xe]4f¹5d¹6s²), Gd ([Xe]4f⁷5d¹6s²), and Lu ([Xe]4f¹⁴5d¹6s²).",
            level = LearningLevel.JEE_ADVANCED,
            exam = TargetExam.JEE_ADVANCED,
            sourceType = QuestionSourceType.VERIFIED_PYQ_STYLE,
            topicTag = "Lanthanoid Electronic Configurations",
            block = ElementBlock.F,
            elementZ = 64,
            difficulty = QuizDifficulty.JEE_ADVANCED
        )
    )

    fun filterQuestions(
        level: LearningLevel? = null,
        exam: TargetExam? = null,
        block: ElementBlock? = null,
        format: QuestionFormat? = null
    ): List<QuizQuestion> {
        return curatedQuestions.filter { q ->
            (level == null || q.level == level) &&
                (exam == null || q.exam == exam) &&
                (block == null || q.block == block) &&
                (format == null || q.format == format)
        }
    }
}
