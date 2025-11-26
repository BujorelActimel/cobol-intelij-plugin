package com.example.cobolintelijplugin

import com.intellij.openapi.fileTypes.LanguageFileType
import javax.swing.Icon

object CobolFileType : LanguageFileType(CobolLanguage) {
    override fun getName(): String = "Cobol File"

    override fun getDescription(): String = "COBOL language file"

    override fun getDefaultExtension(): String = "cbl"

    override fun getIcon(): Icon = CobolIcons.FILE
}
