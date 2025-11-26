// This is a generated file. Not intended for manual editing.
package com.example.cobolintelijplugin.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolStatement extends PsiElement {

  @Nullable
  CobolDataDeclaration getDataDeclaration();

  @Nullable
  CobolDataDivision getDataDivision();

  @Nullable
  CobolDisplayStatement getDisplayStatement();

  @Nullable
  CobolIdentificationDivision getIdentificationDivision();

  @Nullable
  CobolParagraphLabel getParagraphLabel();

  @Nullable
  CobolPerformStatement getPerformStatement();

  @Nullable
  CobolProcedureDivision getProcedureDivision();

  @Nullable
  CobolProgramIdStatement getProgramIdStatement();

  @Nullable
  CobolStopStatement getStopStatement();

  @Nullable
  CobolWorkingStorageSection getWorkingStorageSection();

}
