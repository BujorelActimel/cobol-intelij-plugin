package com.example.cobolintelijplugin

import com.example.cobolintelijplugin.psi.CobolTypes
import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.HighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType

class CobolSyntaxHighlighter : SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer = CobolLexerAdapter()

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> =
        when (tokenType) {
            CobolTypes.IDENTIFICATION, CobolTypes.DIVISION, CobolTypes.DATA,
            CobolTypes.PROCEDURE, CobolTypes.SECTION, CobolTypes.PROGRAM_ID,
            CobolTypes.WORKING_STORAGE, CobolTypes.PERFORM, CobolTypes.VARYING,
            CobolTypes.FROM, CobolTypes.BY, CobolTypes.UNTIL, CobolTypes.STOP,
            CobolTypes.RUN, CobolTypes.DISPLAY, CobolTypes.PIC, CobolTypes.VALUE ->
                KEYWORD_KEYS

            CobolTypes.LINE_NUMBER ->
                LINE_NUMBER_KEYS

            CobolTypes.NUMBER ->
                NUMBER_KEYS

            CobolTypes.STRING ->
                STRING_KEYS

            CobolTypes.IDENTIFIER ->
                IDENTIFIER_KEYS

            CobolTypes.DOT, CobolTypes.EQUALS ->
                OPERATOR_KEYS

            TokenType.BAD_CHARACTER ->
                BAD_CHARACTER_KEYS

            else ->
                EMPTY_KEYS
        }

    companion object {
        val KEYWORD = TextAttributesKey.createTextAttributesKey(
            "COBOL_KEYWORD",
            DefaultLanguageHighlighterColors.KEYWORD
        )

        val LINE_NUMBER = TextAttributesKey.createTextAttributesKey(
            "COBOL_LINE_NUMBER",
            DefaultLanguageHighlighterColors.LINE_COMMENT
        )

        val NUMBER = TextAttributesKey.createTextAttributesKey(
            "COBOL_NUMBER",
            DefaultLanguageHighlighterColors.NUMBER
        )

        val STRING = TextAttributesKey.createTextAttributesKey(
            "COBOL_STRING",
            DefaultLanguageHighlighterColors.STRING
        )

        val IDENTIFIER = TextAttributesKey.createTextAttributesKey(
            "COBOL_IDENTIFIER",
            DefaultLanguageHighlighterColors.IDENTIFIER
        )

        val OPERATOR = TextAttributesKey.createTextAttributesKey(
            "COBOL_OPERATOR",
            DefaultLanguageHighlighterColors.OPERATION_SIGN
        )

        val BAD_CHARACTER = TextAttributesKey.createTextAttributesKey(
            "COBOL_BAD_CHARACTER",
            HighlighterColors.BAD_CHARACTER
        )

        private val KEYWORD_KEYS = arrayOf(KEYWORD)
        private val LINE_NUMBER_KEYS = arrayOf(LINE_NUMBER)
        private val NUMBER_KEYS = arrayOf(NUMBER)
        private val STRING_KEYS = arrayOf(STRING)
        private val IDENTIFIER_KEYS = arrayOf(IDENTIFIER)
        private val OPERATOR_KEYS = arrayOf(OPERATOR)
        private val BAD_CHARACTER_KEYS = arrayOf(BAD_CHARACTER)
        private val EMPTY_KEYS = emptyArray<TextAttributesKey>()
    }
}
