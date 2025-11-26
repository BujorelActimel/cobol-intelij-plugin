// This is a generated file. Not intended for manual editing.
package com.example.cobolintelijplugin.psi.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static com.example.cobolintelijplugin.psi.CobolTypes.*;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import com.example.cobolintelijplugin.psi.*;

public class CobolLineImpl extends ASTWrapperPsiElement implements CobolLine {

  public CobolLineImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitLine(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public CobolStatement getStatement() {
    return findNotNullChildByClass(CobolStatement.class);
  }

  @Override
  @NotNull
  public PsiElement getLineNumber() {
    return findNotNullChildByType(LINE_NUMBER);
  }

}
