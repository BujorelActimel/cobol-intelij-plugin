package com.example.cobolintelijplugin.psi

import com.intellij.psi.tree.TokenSet

interface CobolTokenSets {
    companion object {
        val KEYWORDS = TokenSet.create(
            CobolTypes.IDENTIFICATION,
            CobolTypes.DIVISION,
            CobolTypes.PROGRAM_ID,
            CobolTypes.DATA,
            CobolTypes.WORKING_STORAGE,
            CobolTypes.SECTION,
            CobolTypes.PROCEDURE,
            CobolTypes.PERFORM,
            CobolTypes.VARYING,
            CobolTypes.FROM,
            CobolTypes.BY,
            CobolTypes.UNTIL,
            CobolTypes.STOP,
            CobolTypes.RUN,
            CobolTypes.DISPLAY,
            CobolTypes.PIC,
            CobolTypes.VALUE
        )
    }
}
