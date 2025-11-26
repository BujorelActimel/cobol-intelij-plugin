package com.example.cobolintelijplugin.psi

import com.example.cobolintelijplugin.CobolFileType
import com.example.cobolintelijplugin.CobolLanguage
import com.intellij.extapi.psi.PsiFileBase
import com.intellij.openapi.fileTypes.FileType
import com.intellij.psi.FileViewProvider

class CobolFile(viewProvider: FileViewProvider) : PsiFileBase(viewProvider, CobolLanguage) {
    override fun getFileType(): FileType = CobolFileType

    override fun toString(): String = "Cobol File"
}
