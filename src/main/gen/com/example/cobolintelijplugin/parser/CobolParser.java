// This is a generated file. Not intended for manual editing.
package com.example.cobolintelijplugin.parser;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static com.example.cobolintelijplugin.psi.CobolTypes.*;
import static com.intellij.lang.parser.GeneratedParserUtilBase.*;
import com.intellij.psi.tree.IElementType;
import com.intellij.lang.ASTNode;
import com.intellij.psi.tree.TokenSet;
import com.intellij.lang.PsiParser;
import com.intellij.lang.LightPsiParser;

@SuppressWarnings({"SimplifiableIfStatement", "UnusedAssignment"})
public class CobolParser implements PsiParser, LightPsiParser {

  public ASTNode parse(IElementType t, PsiBuilder b) {
    parseLight(t, b);
    return b.getTreeBuilt();
  }

  public void parseLight(IElementType t, PsiBuilder b) {
    boolean r;
    b = adapt_builder_(t, b, this, null);
    Marker m = enter_section_(b, 0, _COLLAPSE_, null);
    r = parse_root_(t, b);
    exit_section_(b, 0, m, t, r, true, TRUE_CONDITION);
  }

  protected boolean parse_root_(IElementType t, PsiBuilder b) {
    return parse_root_(t, b, 0);
  }

  static boolean parse_root_(IElementType t, PsiBuilder b, int l) {
    return cobolFile(b, l + 1);
  }

  /* ********************************************************** */
  // line*
  static boolean cobolFile(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobolFile")) return false;
    while (true) {
      int c = current_position_(b);
      if (!line(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "cobolFile", c)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // IDENTIFIER EQUALS NUMBER
  public static boolean condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition")) return false;
    if (!nextTokenIs(b, IDENTIFIER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, IDENTIFIER, EQUALS, NUMBER);
    exit_section_(b, m, CONDITION, r);
    return r;
  }

  /* ********************************************************** */
  // LINE_NUMBER IDENTIFIER PIC PICTURE_STRING (VALUE NUMBER)?
  public static boolean dataDeclaration(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dataDeclaration")) return false;
    if (!nextTokenIs(b, LINE_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, LINE_NUMBER, IDENTIFIER, PIC, PICTURE_STRING);
    r = r && dataDeclaration_4(b, l + 1);
    exit_section_(b, m, DATA_DECLARATION, r);
    return r;
  }

  // (VALUE NUMBER)?
  private static boolean dataDeclaration_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dataDeclaration_4")) return false;
    dataDeclaration_4_0(b, l + 1);
    return true;
  }

  // VALUE NUMBER
  private static boolean dataDeclaration_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dataDeclaration_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, VALUE, NUMBER);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // DATA DIVISION
  public static boolean dataDivision(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "dataDivision")) return false;
    if (!nextTokenIs(b, DATA)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, DATA, DIVISION);
    exit_section_(b, m, DATA_DIVISION, r);
    return r;
  }

  /* ********************************************************** */
  // STRING | IDENTIFIER
  public static boolean displayItem(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "displayItem")) return false;
    if (!nextTokenIs(b, "<display item>", IDENTIFIER, STRING)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, DISPLAY_ITEM, "<display item>");
    r = consumeToken(b, STRING);
    if (!r) r = consumeToken(b, IDENTIFIER);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // DISPLAY displayItem+
  public static boolean displayStatement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "displayStatement")) return false;
    if (!nextTokenIs(b, DISPLAY)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DISPLAY);
    r = r && displayStatement_1(b, l + 1);
    exit_section_(b, m, DISPLAY_STATEMENT, r);
    return r;
  }

  // displayItem+
  private static boolean displayStatement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "displayStatement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = displayItem(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!displayItem(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "displayStatement_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // IDENTIFICATION DIVISION
  public static boolean identificationDivision(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identificationDivision")) return false;
    if (!nextTokenIs(b, IDENTIFICATION)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, IDENTIFICATION, DIVISION);
    exit_section_(b, m, IDENTIFICATION_DIVISION, r);
    return r;
  }

  /* ********************************************************** */
  // LINE_NUMBER statement DOT?
  public static boolean line(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line")) return false;
    if (!nextTokenIs(b, LINE_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LINE_NUMBER);
    r = r && statement(b, l + 1);
    r = r && line_2(b, l + 1);
    exit_section_(b, m, LINE, r);
    return r;
  }

  // DOT?
  private static boolean line_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "line_2")) return false;
    consumeToken(b, DOT);
    return true;
  }

  /* ********************************************************** */
  // IDENTIFIER
  public static boolean paragraphLabel(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraphLabel")) return false;
    if (!nextTokenIs(b, IDENTIFIER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, IDENTIFIER);
    exit_section_(b, m, PARAGRAPH_LABEL, r);
    return r;
  }

  /* ********************************************************** */
  // PERFORM IDENTIFIER (VARYING IDENTIFIER FROM NUMBER BY NUMBER UNTIL condition)?
  public static boolean performStatement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "performStatement")) return false;
    if (!nextTokenIs(b, PERFORM)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, PERFORM, IDENTIFIER);
    r = r && performStatement_2(b, l + 1);
    exit_section_(b, m, PERFORM_STATEMENT, r);
    return r;
  }

  // (VARYING IDENTIFIER FROM NUMBER BY NUMBER UNTIL condition)?
  private static boolean performStatement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "performStatement_2")) return false;
    performStatement_2_0(b, l + 1);
    return true;
  }

  // VARYING IDENTIFIER FROM NUMBER BY NUMBER UNTIL condition
  private static boolean performStatement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "performStatement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, VARYING, IDENTIFIER, FROM, NUMBER, BY, NUMBER, UNTIL);
    r = r && condition(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // PROCEDURE DIVISION
  public static boolean procedureDivision(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedureDivision")) return false;
    if (!nextTokenIs(b, PROCEDURE)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, PROCEDURE, DIVISION);
    exit_section_(b, m, PROCEDURE_DIVISION, r);
    return r;
  }

  /* ********************************************************** */
  // PROGRAM_ID DOT IDENTIFIER
  public static boolean programIdStatement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "programIdStatement")) return false;
    if (!nextTokenIs(b, PROGRAM_ID)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, PROGRAM_ID, DOT, IDENTIFIER);
    exit_section_(b, m, PROGRAM_ID_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // identificationDivision
  //             | programIdStatement
  //             | dataDivision
  //             | workingStorageSection
  //             | dataDeclaration
  //             | procedureDivision
  //             | performStatement
  //             | stopStatement
  //             | displayStatement
  //             | paragraphLabel
  public static boolean statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "statement")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, STATEMENT, "<statement>");
    r = identificationDivision(b, l + 1);
    if (!r) r = programIdStatement(b, l + 1);
    if (!r) r = dataDivision(b, l + 1);
    if (!r) r = workingStorageSection(b, l + 1);
    if (!r) r = dataDeclaration(b, l + 1);
    if (!r) r = procedureDivision(b, l + 1);
    if (!r) r = performStatement(b, l + 1);
    if (!r) r = stopStatement(b, l + 1);
    if (!r) r = displayStatement(b, l + 1);
    if (!r) r = paragraphLabel(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // STOP RUN
  public static boolean stopStatement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "stopStatement")) return false;
    if (!nextTokenIs(b, STOP)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, STOP, RUN);
    exit_section_(b, m, STOP_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // WORKING_STORAGE SECTION
  public static boolean workingStorageSection(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "workingStorageSection")) return false;
    if (!nextTokenIs(b, WORKING_STORAGE)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, WORKING_STORAGE, SECTION);
    exit_section_(b, m, WORKING_STORAGE_SECTION, r);
    return r;
  }

}
