package com.example.cobolintelijplugin.psi

import com.example.cobolintelijplugin.CobolLanguage
import com.intellij.psi.tree.IElementType

class CobolElementType(debugName: String) : IElementType(debugName, CobolLanguage) {
    override fun toString(): String = "CobolElementType.${super.toString()}"
}
