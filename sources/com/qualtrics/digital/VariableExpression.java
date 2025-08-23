package com.qualtrics.digital;

import android.util.Log;

/* compiled from: Expressions.java */
/* loaded from: classes11.dex */
class VariableExpression extends Expression {
    private String Key;
    private String PropertyType;
    private String RightOperand;
    private Properties properties;

    public VariableExpression(String str, String str2, String str3, String str4, String str5, String str6) {
        super(str, str2, str3);
        this.Key = str4;
        this.RightOperand = str5;
        this.PropertyType = str6;
        this.properties = Qualtrics.instance().properties;
    }

    private boolean evaluateDatePropertyType() {
        Long dateTime;
        dateTime = this.properties.getDateTime(this.Key);
        String lowerCase = getOperator().toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "equalto":
                return dateTime != null && getMillisecondsInDays((double) (System.currentTimeMillis() - dateTime.longValue())) == Double.parseDouble(this.RightOperand);
            case "empty":
                return dateTime == null;
            case "greaterthan":
                return dateTime != null && ((double) (System.currentTimeMillis() - dateTime.longValue())) > getDaysInMilliseconds(Double.parseDouble(this.RightOperand));
            case "notempty":
                return dateTime != null;
            case "lessthan":
                return dateTime != null && ((double) (System.currentTimeMillis() - dateTime.longValue())) < getDaysInMilliseconds(Double.parseDouble(this.RightOperand));
            default:
                Log.e("Qualtrics", "Unexpected variable operator: " + getOperator());
                return false;
        }
    }

    private double getDaysInMilliseconds(double d14) {
        return d14 * 24.0d * 60.0d * 60.0d * 1000.0d;
    }

    private double getMillisecondsInDays(double d14) {
        return Math.floor((((((((d14 * 1.0d) / 1000.0d) * 1.0d) / 60.0d) * 1.0d) / 60.0d) * 1.0d) / 24.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
    @Override // com.qualtrics.digital.Expression, com.qualtrics.digital.IEvaluable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean evaluate() {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.VariableExpression.evaluate():boolean");
    }
}
