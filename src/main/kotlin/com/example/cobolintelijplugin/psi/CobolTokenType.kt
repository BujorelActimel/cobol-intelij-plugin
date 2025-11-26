package com.example.cobolintelijplugin.psi

import com.example.cobolintelijplugin.CobolLanguage
import com.intellij.psi.tree.IElementType

class CobolTokenType(debugName: String) : IElementType(debugName, CobolLanguage) {
    override fun toString(): String = "CobolTokenType.${super.toString()}"
}
