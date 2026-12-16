/* DENIS CILC – languages. The texts are in lang/<code>.js, one file per language (key: "text").
   To add a language: copy lang/en.js to lang/<code>.js, translate the texts, add a line to LANGS below and to LANG_FILES in build.py.
   A text missing in a language is shown in English only. */
const LANGS=[["","English only"],["fr","Français"],["es","Español (Latinoamérica)"],["ar","العربية"],["ko","한국어"],["ja","日本語"],["zh","中文"],["ru","Русский"],["pt","Português"],["nl","Nederlands"],["ml","മലയാളം"]];
const I={};
Object.keys(LANG_TEXT.en).forEach(k=>{I[k]=LANGS.map(([c])=>{const t=LANG_TEXT[c||"en"];return t&&t[k]!=null?t[k]:(c?"":LANG_TEXT.en[k]);});});
