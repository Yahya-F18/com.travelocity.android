package com.qualtrics.digital;

/* compiled from: Expressions.java */
/* loaded from: classes11.dex */
class DateExpression extends Expression {
    private final String DATE_FORMAT;
    private String LeftOperand;
    private String TimeZone;

    public DateExpression(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3);
        this.DATE_FORMAT = "yyyy-MM-dd";
        this.LeftOperand = str4;
        this.TimeZone = str5;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    @Override // com.qualtrics.digital.Expression, com.qualtrics.digital.IEvaluable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean evaluate() {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.DateExpression.evaluate():boolean");
    }
}
