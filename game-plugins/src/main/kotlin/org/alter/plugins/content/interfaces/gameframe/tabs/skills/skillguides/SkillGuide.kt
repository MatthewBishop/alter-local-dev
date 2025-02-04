package org.alter.plugins.content.interfaces.skillguides

class SkillGuide(val child: Int, val bit: Int) {

    companion object {

        //this is compoent:bit
        fun values(): List<Pair<Int, Int>> {
            return listOf(
                1 to 1,
                2 to 2,
                3 to 5,
                4 to 3,
                5 to 7,
                6 to 4,
                7 to 12,
                8 to 22,
                9 to 6,
                10 to 8,
                11 to 9,
                12 to 10,
                13 to 11,
                14 to 19,
                15 to 20,
                16 to 23,
                17 to 13,
                18 to 14,
                19 to 15,
                20 to 16,
                21 to 17,
                22 to 18,
                23 to 21
            )
        }

    }


}
