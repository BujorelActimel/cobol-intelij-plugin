package com.example.cobolintelijplugin;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;
import com.example.cobolintelijplugin.psi.CobolTypes;
import com.intellij.psi.TokenType;

%%

%class CobolLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType
%eof{  return;
%eof}

%{
  private boolean atLineStart = true;
%}

LINE_NUMBER = [0-9]+
IDENTIFIER = [A-Z][A-Z0-9\-]*
NUMBER = [0-9]+
STRING = '[^']*'
PICTURE_STRING = [9AX]+("("[0-9]+")")?
WHITE_SPACE = [ \t]+
CRLF = \r?\n

%%

<YYINITIAL> {
  ^{LINE_NUMBER} / {WHITE_SPACE}      { atLineStart = false; return CobolTypes.LINE_NUMBER; }

  "IDENTIFICATION"                    { return CobolTypes.IDENTIFICATION; }
  "DIVISION"                          { return CobolTypes.DIVISION; }
  "PROGRAM-ID"                        { return CobolTypes.PROGRAM_ID; }
  "DATA"                              { return CobolTypes.DATA; }
  "WORKING-STORAGE"                   { return CobolTypes.WORKING_STORAGE; }
  "SECTION"                           { return CobolTypes.SECTION; }
  "PROCEDURE"                         { return CobolTypes.PROCEDURE; }
  "PERFORM"                           { return CobolTypes.PERFORM; }
  "VARYING"                           { return CobolTypes.VARYING; }
  "FROM"                              { return CobolTypes.FROM; }
  "BY"                                { return CobolTypes.BY; }
  "UNTIL"                             { return CobolTypes.UNTIL; }
  "STOP"                              { return CobolTypes.STOP; }
  "RUN"                               { return CobolTypes.RUN; }
  "DISPLAY"                           { return CobolTypes.DISPLAY; }
  "PIC"                               { return CobolTypes.PIC; }
  "VALUE"                             { return CobolTypes.VALUE; }

  "."                                 { return CobolTypes.DOT; }
  "="                                 { return CobolTypes.EQUALS; }

  {STRING}                            { return CobolTypes.STRING; }
  {PICTURE_STRING}                    { return CobolTypes.PICTURE_STRING; }
  {NUMBER}                            { return CobolTypes.NUMBER; }
  {IDENTIFIER}                        { return CobolTypes.IDENTIFIER; }

  {CRLF}                              { atLineStart = true; return TokenType.WHITE_SPACE; }
  {WHITE_SPACE}                       { return TokenType.WHITE_SPACE; }
}

[^]                                   { return TokenType.BAD_CHARACTER; }
