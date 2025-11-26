package com.example.cobolintelijplugin

import com.example.cobolintelijplugin.parser.CobolParser
import com.example.cobolintelijplugin.psi.CobolFile
import com.example.cobolintelijplugin.psi.CobolTypes
import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.lexer.Lexer
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet

class CobolParserDefinition : ParserDefinition {
    override fun createLexer(project: Project): Lexer = CobolLexerAdapter()

    override fun createParser(project: Project): PsiParser = CobolParser()

    override fun getFileNodeType(): IFileElementType = FILE

    override fun getCommentTokens(): TokenSet = TokenSet.EMPTY

    override fun getStringLiteralElements(): TokenSet = TokenSet.create(CobolTypes.STRING)

    override fun createElement(node: ASTNode): PsiElement = CobolTypes.Factory.createElement(node)

    override fun createFile(viewProvider: FileViewProvider): PsiFile = CobolFile(viewProvider)

    companion object {
        val FILE = IFileElementType(CobolLanguage)
    }
}
