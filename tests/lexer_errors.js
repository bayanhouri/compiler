// Lexical Error Test Cases
var s1 = "unclosed string
var s2 = 'another unclosed
var h = 0xG1;
var o = 0o89;
var b = 0b102;
var e = 1e+;
var bi1 = 1.5n;
var bi2 = 012n;
var suf1 = 123abc;
var suf2 = 1__0;
var suf3 = 1_;
var unk = @;
var tpl = `unclosed ${1 + 2}
/* unclosed comment
