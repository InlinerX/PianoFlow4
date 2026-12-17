package de.pianoflow.data

import de.pianoflow.domain.*

/** Gemeinfreie Melodien (vereinfachte Fassungen) als Start-Bibliothek. Mehr kommt per Import / Phase 4. */
object SeedSongs {
    private fun melody(pairs: List<Pair<Int, Double>>, hand: Hand, start: Double = 0.0): List<NoteEvent> {
        var t = start
        return pairs.map { (m, d) -> NoteEvent(m, t, d, hand).also { t += d } }
    }
    private fun bass(root: List<Int>, beatsEach: Double) =
        root.mapIndexed { i, m -> NoteEvent(m, i * beatsEach, beatsEach, Hand.LEFT) }

    private fun tune(t: String) = melody(t.trim().split(" ").map { x ->
        val base = mapOf('C' to 60, 'D' to 62, 'E' to 64, 'F' to 65, 'G' to 67, 'A' to 69, 'B' to 71).getValue(x[0].uppercaseChar())
        val up = x.getOrNull(1) == '\''
        (base + (if (x[0].isLowerCase()) -12 else 0) + (if (up) 12 else 0)) to (x.drop(if (up) 2 else 1).toDoubleOrNull() ?: 1.0)
    }, Hand.RIGHT)

    /** Volksliedsammlung (Essen Folksong Collection), eine Zeile pro Lied. */
    private fun archive(): List<Song> = SeedSongs::class.java.getResourceAsStream("/songs.txt")
        ?.bufferedReader()?.readLines().orEmpty().mapIndexed { i, line ->
            val (title, meter, key, notes) = line.split("|")
            val pairs = notes.split(",").map { it.substringBefore(":").toInt() to it.substringAfter(":").toDouble() }
            Song("essen$i", title, "Volkslied", "Traditionell", "Volksliedarchiv", 100, meter, key, melody(pairs, Hand.RIGHT), 100 + i, "")
        }

    private val LYRICS = mapOf(
        "m1" to "Fuchs, du hast die Gans ge- stoh- len, gib sie wie- der her, gib sie wie- der her! Sonst wird dich der Jä- ger ho- len mit dem Schieß- ge- wehr, sonst wird dich der Jä- ger ho- len mit dem Schieß- ge- wehr.",
        "hanschen2" to "Häns- chen klein ging al- lein in die wei- te Welt hin- ein. Stock und Hut steht ihm gut, ist gar wohl- ge- mut. A- ber Mut- ter wei- net sehr, hat ja nun kein Häns- chen mehr. Da be- sinnt sich das Kind, läuft nach Haus ge- schwind.",
        "summ" to "Summ, summ, summ! Bien- chen summ her- um! Ei, wir tun dir nichts zu- lei- de, flieg nur aus in Wald und Hei- de! Summ, summ, summ! Bien- chen summ her- um!",
        "ode" to "Freu- de schö- ner Göt- ter- fun- ken, Toch- ter aus E- ly- si- um, wir be- tre- ten feu- er- trun- ken, Himm- li- sche, dein Hei- lig- tum",
        "entchen" to "Al- le mei- ne Ent- chen schwim- men auf dem See, schwim- men auf dem See, Köpf- chen in das Was- ser, Schwänz- chen in die Höh",
        "twinkle" to "Twin- kle twin- kle lit- tle star, how I won- der what you are, up a- bove the world so high, like a dia- mond in the sky, twin- kle twin- kle lit- tle star, how I won- der what you are",
        "jakob" to "Bru- der Ja- kob, Bru- der Ja- kob, schläfst du noch, schläfst du noch, hörst du nicht die Glo- cken, hörst du nicht die Glo- cken, ding dang dong, ding dang dong",
        "mary" to "Ma- ry had a lit- tle lamb, lit- tle lamb, lit- tle lamb, Ma- ry had a lit- tle lamb, its fleece was white as snow",
    )

    val all: List<Song> = listOf(
        Song("ode", "Ode an die Freude", "Ludwig van Beethoven", "Ludwig van Beethoven", "Klassik", 100, "4/4", "C-Dur",
            melody(listOf(64 to 1.0, 64 to 1.0, 65 to 1.0, 67 to 1.0, 67 to 1.0, 65 to 1.0, 64 to 1.0, 62 to 1.0,
                60 to 1.0, 60 to 1.0, 62 to 1.0, 64 to 1.0, 64 to 1.5, 62 to 0.5, 62 to 2.0,
                64 to 1.0, 64 to 1.0, 65 to 1.0, 67 to 1.0, 67 to 1.0, 65 to 1.0, 64 to 1.0, 62 to 1.0,
                60 to 1.0, 60 to 1.0, 62 to 1.0, 64 to 1.0, 62 to 1.5, 60 to 0.5, 60 to 2.0), Hand.RIGHT) +
                bass(listOf(48, 55, 48, 55, 48, 55, 48, 55), 4.0), 1, "Hauptthema (8 Takte), vereinfacht"),
        Song("entchen", "Alle meine Entchen", "Volkslied", "Traditionell", "Kinderlieder", 90, "4/4", "C-Dur",
            melody(listOf(60 to 1.0, 62 to 1.0, 64 to 1.0, 65 to 1.0, 67 to 2.0, 67 to 2.0,
                69 to 1.0, 69 to 1.0, 69 to 1.0, 69 to 1.0, 67 to 4.0,
                69 to 1.0, 69 to 1.0, 69 to 1.0, 69 to 1.0, 67 to 4.0,
                65 to 1.0, 65 to 1.0, 65 to 1.0, 65 to 1.0, 64 to 2.0, 64 to 2.0,
                62 to 1.0, 62 to 1.0, 62 to 1.0, 62 to 1.0, 60 to 4.0), Hand.RIGHT), 2),
        Song("twinkle", "Twinkle, Twinkle, Little Star", "Volkslied", "Traditionell", "Kinderlieder", 100, "4/4", "C-Dur",
            melody(listOf(60 to 1.0, 60 to 1.0, 67 to 1.0, 67 to 1.0, 69 to 1.0, 69 to 1.0, 67 to 2.0,
                65 to 1.0, 65 to 1.0, 64 to 1.0, 64 to 1.0, 62 to 1.0, 62 to 1.0, 60 to 2.0,
                67 to 1.0, 67 to 1.0, 65 to 1.0, 65 to 1.0, 64 to 1.0, 64 to 1.0, 62 to 2.0,
                67 to 1.0, 67 to 1.0, 65 to 1.0, 65 to 1.0, 64 to 1.0, 64 to 1.0, 62 to 2.0,
                60 to 1.0, 60 to 1.0, 67 to 1.0, 67 to 1.0, 69 to 1.0, 69 to 1.0, 67 to 2.0,
                65 to 1.0, 65 to 1.0, 64 to 1.0, 64 to 1.0, 62 to 1.0, 62 to 1.0, 60 to 2.0), Hand.RIGHT), 6),
        Song("jakob", "Bruder Jakob", "Volkslied", "Traditionell", "Kinderlieder", 100, "4/4", "C-Dur",
            melody(listOf(60 to 1.0, 62 to 1.0, 64 to 1.0, 60 to 1.0, 60 to 1.0, 62 to 1.0, 64 to 1.0, 60 to 1.0,
                64 to 1.0, 65 to 1.0, 67 to 2.0, 64 to 1.0, 65 to 1.0, 67 to 2.0,
                67 to 0.5, 69 to 0.5, 67 to 0.5, 65 to 0.5, 64 to 1.0, 60 to 1.0, 67 to 0.5, 69 to 0.5, 67 to 0.5, 65 to 0.5, 64 to 1.0, 60 to 1.0,
                60 to 1.0, 55 to 1.0, 60 to 2.0, 60 to 1.0, 55 to 1.0, 60 to 2.0), Hand.RIGHT), 7),
        Song("mary", "Mary Had a Little Lamb", "Volkslied", "Traditionell", "Kinderlieder", 100, "4/4", "C-Dur",
            melody(listOf(64 to 1.0, 62 to 1.0, 60 to 1.0, 62 to 1.0, 64 to 1.0, 64 to 1.0, 64 to 2.0,
                62 to 1.0, 62 to 1.0, 62 to 2.0, 64 to 1.0, 67 to 1.0, 67 to 2.0,
                64 to 1.0, 62 to 1.0, 60 to 1.0, 62 to 1.0, 64 to 1.0, 64 to 1.0, 64 to 1.0, 64 to 1.0,
                62 to 1.0, 62 to 1.0, 64 to 1.0, 62 to 1.0, 60 to 4.0), Hand.RIGHT), 8),
        // --- Weihnachts-Paket (gemeinfreie Weisen, vereinfacht) ---
        Song("stille", "Stille Nacht, heilige Nacht", "Franz Xaver Gruber", "Franz Xaver Gruber", "Weihnachtslieder", 80, "6/8", "C-Dur",
            melody(listOf(
                67 to 0.75, 69 to 0.25, 67 to 0.5, 64 to 1.5,   67 to 0.75, 69 to 0.25, 67 to 0.5, 64 to 1.5,
                74 to 1.0, 74 to 0.5, 71 to 1.5,   72 to 1.0, 72 to 0.5, 67 to 1.5,
                69 to 0.75, 69 to 0.25, 72 to 0.5, 71 to 0.75, 69 to 0.75,   67 to 0.75, 69 to 0.25, 67 to 0.5, 64 to 1.5,
                69 to 0.75, 69 to 0.25, 72 to 0.5, 71 to 0.75, 69 to 0.75,   67 to 0.75, 69 to 0.25, 67 to 0.5, 64 to 1.5,
                74 to 0.75, 74 to 0.25, 77 to 0.5, 74 to 0.75, 71 to 0.75,   72 to 1.0, 76 to 2.0,
                72 to 0.75, 67 to 0.25, 64 to 0.5, 67 to 0.75, 65 to 0.75,   62 to 1.0, 60 to 2.0), Hand.RIGHT) +
                bass(listOf(48, 48, 43, 48, 41, 48, 41, 48, 43, 48, 43, 48), 3.0), 10, "Ganzes Lied, vereinfacht (3 Schläge pro Takt)"),
        Song("wishyou", "We Wish You a Merry Christmas", "Traditionell (England)", "Traditionell", "Weihnachtslieder", 100, "3/4", "C-Dur",
            melody(listOf(67 to 1.0), Hand.RIGHT, 2.0) +
                melody(listOf(
                    72 to 1.0, 72 to 0.5, 74 to 0.5, 72 to 0.5, 71 to 0.5,   69 to 1.0, 69 to 1.0, 69 to 1.0,
                    74 to 1.0, 74 to 0.5, 76 to 0.5, 74 to 0.5, 72 to 0.5,   71 to 1.0, 67 to 1.0, 67 to 1.0,
                    76 to 1.0, 76 to 0.5, 77 to 0.5, 76 to 0.5, 74 to 0.5,   72 to 1.0, 69 to 1.0, 67 to 1.0,
                    67 to 1.0, 69 to 1.0, 74 to 1.0,   71 to 1.0, 72 to 2.0), Hand.RIGHT, 3.0) +
                listOf(48, 41, 48, 43, 48, 41, 43, 48).mapIndexed { i, m -> NoteEvent(m, 3.0 + 3.0 * i, 3.0, Hand.LEFT) }, 11, "Mit Auftakt, vereinfacht"),
        Song("hanschen2", "Hänschen klein", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("G E E2 F D D2 C D E F G G G2 G E E2 F D D2 C E G G C4 D D D D D E F2 E E E E E F G2 G E E2 F D D2 C E G G C4"), 20),
        Song("clair2", "Au clair de la lune", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C C C D E2 D2 C E D D C4 C C C D E2 D2 C E D D C4 D D D D a2 a2 D C b a g4 C C C D E2 D2 C E D D C4 "), 21),
        Song("summ", "Summ, summ, summ", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("G F E2 D E F D C2 E F G E D E F D E F G E D E F D G F E2 D E F D C2"), 22),
        Song("london", "London Bridge", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("G1.5 A.5 G F E F G2 D E F2 E F G2 G1.5 A.5 G F E F G2 D2 G2 E C3"), 23),
        Song("row", "Row, Row, Row Your Boat", "Traditionell", "Traditionell", "Volkslieder", 100, "6/8", "C-Dur", tune("C1.5 C1.5 C D.5 E1.5 E D.5 E F.5 G3 C'.5 C'.5 C'.5 G.5 G.5 G.5 E.5 E.5 E.5 C.5 C.5 C.5 G F.5 E D.5 C3"), 24),
        Song("saints", "When the Saints Go Marching In", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C E F G5 C E F G5 C E F G2 E2 C2 E2 D5 E E D C3 C E2 G G F4 E F G2 E2 C2 D2 C4"), 25),
        Song("birthday", "Happy Birthday", "Traditionell", "Traditionell", "Volkslieder", 100, "3/4", "C-Dur", tune("g.75 g.25 a g C b2 g.75 g.25 a g D C2 g.75 g.25 G E C b a F.75 F.25 E C D C2"), 26),
        Song("m0", "Hot Cross Buns", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("E D C2 E D C2 C.5 C.5 C.5 C.5 D.5 D.5 D.5 D.5 E D C2"), 40),
        Song("m1", "Fuchs, du hast die Gans gestohlen", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C D E F G G G G A F C' A G4 A F C' A G4 G F F F F E E E E D E D C E G G2 G F F F F E E E E D E D C C4"), 41),
        Song("m2", "Kuckuck, ruft's aus dem Wald", "Traditionell", "Traditionell", "Volkslieder", 100, "3/4", "C-Dur", tune("G E2 G E2 D C D C3 D D E F2 E E F G3 G E G E F E D C3"), 42),
        Song("m3", "Old MacDonald", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C C C g a a g2 E E D D C3 g C C C g a a g2 E E D D C4 g.5 g.5 C C C g.5 g.5 C C C2 C.5 C.5 C C.5 C.5 C C.5 C.5 C.5 C.5 C C C C C g a a g2 E E D D C4"), 43),
        Song("m4", "Yankee Doodle", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C C D E C E D g C C D E C2 b2 C C D E F E D C b g a b C2 C2 a b a g a b C2 g a g f e2 g2 a b a g a b C a g C b D C2 C2"), 44),
        Song("m5", "Oh! Susanna", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C D E G G A G E C D E E D C D2 C D E G G A G E C D E E D D C3 F2 F2 A A2 A G G E C D2 C D E G G A G E C D E E D D C4"), 45),
        Song("m6", "Clementine", "Traditionell", "Traditionell", "Volkslieder", 100, "3/4", "C-Dur", tune("C.75 C.25 C g E.75 E.25 E C C.75 E.25 G G F.75 E.25 D2 D.75 E.25 F F E.75 D.25 E C C.75 E.25 D g b.75 D.25 C2"), 46),
        Song("m7", "Jingle Bells", "Traditionell", "Traditionell", "Weihnachtslieder", 100, "4/4", "C-Dur", tune("g E D C g3 g E D C a3 a F E D b3 G G F D E3 g E D C g3 g E D C a3 a F E D G G G G A G F D C2 G2 E E E2 E E E2 E G C1.5 D.5 E4 F F F1.5 F.5 F E E E.5 E.5 E D D E D2 G2 E E E2 E E E2 E G C1.5 D.5 E4 F F F1.5 F.5 F E E E.5 E.5 G G F D C4"), 47),
        Song("m8", "O Tannenbaum", "Traditionell", "Traditionell", "Weihnachtslieder", 100, "3/4", "C-Dur", tune("g C.75 C.25 C D E.75 E.25 E E D E F b D C3 G G E A1.5 G.5 G F F F F D G1.5 F.5 F E E g C.75 C.25 C D E.75 E.25 E E D E F b D C3"), 48),
        Song("m9", "Amazing Grace", "Traditionell", "Traditionell", "Volkslieder", 100, "3/4", "C-Dur", tune("g C2 E.5 C.5 E2 D C2 a g2 g C2 E.5 C.5 E2 D G3 E G2 E.5 G.5 E.5 C.5 g2 a C.5 C.5 a g2 g C2 E.5 C.5 E2 D C3"), 49),
        Song("m10", "Auld Lang Syne", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("g C1.5 C.5 C E D1.5 C.5 D E C1.5 C.5 E G A3 A G1.5 E.5 E C D1.5 C.5 D E C1.5 a.5 a g C4"), 50),
        Song("m11", "Brahms’ Wiegenlied", "Traditionell", "Traditionell", "Volkslieder", 100, "3/4", "C-Dur", tune("E.5 E.5 G2 E.5 E.5 G2 E.5 G.5 C' B1.5 A.5 A G D.5 E.5 F D D.5 E.5 F2 D.5 F.5 B.5 A.5 G B C'2 C.5 C.5 C'2 A.5 F.5 G2 E.5 C.5 F G A G2 C.5 C.5 C'2 A.5 F.5 G2 E.5 C.5 F E D C2"), 51),
        Song("m12", "Skip to My Lou", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("E E C C E E G2 D D b b D D F2 E E C C E E G2 D E F D C2 C2"), 52),
        Song("m13", "This Old Man", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("G E G2 G E G2 A G F E D E F2 E F G C C C C.5 D.5 E.5 F.5 G2 D D F E D C2"), 53),
        Song("m14", "Three Blind Mice", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("E D C3 E D C3 G F F E3 G F F E3"), 54),
        Song("m15", "Michael, Row the Boat Ashore", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C E G1.5 E.5 G A G2 E G A2 G3 E G G1.5 E.5 F E D2 C D E D C3"), 55),
        Song("m16", "Kumbaya", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C E G G G A A G3 C E G G G F E D3 C E G G G A A G3 F E C D D C3"), 56),
        Song("m17", "Go Tell Aunt Rhody", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("E2 E D C C2 D D F E D C2 G2 G F E E D C D E C4"), 57),
        Song("m18", "Der Mond ist aufgegangen", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C D C F E D2 C2 E E E A G F2 E2 E E E D C D2 E2 C D C F E D2 C3"), 58),
        Song("m19", "Largo (Dvořák)", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("E1.5 G.5 G2 E1.5 D.5 C2 D E G E D4 E1.5 G.5 G2 E1.5 D.5 C2 D E D1.5 C.5 C4"), 59),
        Song("m20", "Can-Can (Offenbach, Thema)", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C2 D.5 F.5 E.5 D.5 G G G.5 A.5 E.5 F.5 D D D.5 F.5 E.5 D.5 C.5 C'.5 B.5 A.5 G.5 F.5 E.5 D.5 C2"), 60),
        Song("m21", "Alle Vögel sind schon da", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C E G C' A C' A G3 F G E C D2 C2 G G F F E G D2 G G F F E G D2 C E G C' A C' A G3 F G E C D2 C2"), 61),
        Song("m22", "Long, Long Ago", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C C.5 D.5 E E.5 F.5 G A.5 G.5 E2 G F.5 E.5 D2 F E.5 D.5 C2 C C.5 D.5 E E.5 F.5 G A.5 G.5 E2 G F.5 E.5 D E.5 D.5 C2"), 62),
        Song("m23", "For He’s a Jolly Good Fellow", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("g E E E D E F2 E D D D C D E3 g E E E D E F2 A G G F D C3"), 63),
        Song("m24", "Pop Goes the Weasel", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C C D D E.5 G.5 E C g C C D D E2 C g C C D D E.5 G.5 E C A2 D F E2 C2"), 64),
        Song("m25", "Aura Lee", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("g C b C D a D2 C b a b C4 g C b C D a D2 C b a b C4 E E E2 E E E2 E D C D E4 g C b C D a D2 C b a b C4"), 65),
        Song("m26", "Alouette", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("C1.5 D.5 E E D C.5 D.5 E C g2 C1.5 D.5 E E D C.5 D.5 C4"), 66),
        Song("m27", "Drunken Sailor", "Traditionell", "Traditionell", "Volkslieder", 100, "4/4", "C-Dur", tune("A A.5 A.5 A A.5 A.5 A D F A G G.5 G.5 G G.5 G.5 G C E G A A.5 A.5 A A.5 A.5 A B C' D' C' A G E D2 D2"), 67),
    ).map { sg ->
        val withLyrics = LYRICS[sg.id]?.let { sg.copy(lyrics = assignLyrics(sg.notes, it)) } ?: sg
        withLyrics.withAutoChords()
    } + archive()
}
