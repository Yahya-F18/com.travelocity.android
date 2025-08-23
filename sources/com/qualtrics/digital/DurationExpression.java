package com.qualtrics.digital;

/* compiled from: Expressions.java */
/* loaded from: classes11.dex */
class DurationExpression extends Expression {
    private String RightOperand;
    private String TimeType;

    public DurationExpression(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3);
        this.RightOperand = str4;
        this.TimeType = str5;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d A[Catch: NumberFormatException -> 0x00c7, TryCatch #0 {NumberFormatException -> 0x00c7, blocks: (B:3:0x0003, B:23:0x0044, B:25:0x005b, B:28:0x0076, B:30:0x008e, B:34:0x0096, B:36:0x00a6, B:40:0x00ae, B:26:0x0064, B:27:0x006d, B:10:0x001f, B:13:0x0029, B:16:0x0033), top: B:44:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e A[Catch: NumberFormatException -> 0x00c7, TryCatch #0 {NumberFormatException -> 0x00c7, blocks: (B:3:0x0003, B:23:0x0044, B:25:0x005b, B:28:0x0076, B:30:0x008e, B:34:0x0096, B:36:0x00a6, B:40:0x00ae, B:26:0x0064, B:27:0x006d, B:10:0x001f, B:13:0x0029, B:16:0x0033), top: B:44:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096 A[Catch: NumberFormatException -> 0x00c7, TryCatch #0 {NumberFormatException -> 0x00c7, blocks: (B:3:0x0003, B:23:0x0044, B:25:0x005b, B:28:0x0076, B:30:0x008e, B:34:0x0096, B:36:0x00a6, B:40:0x00ae, B:26:0x0064, B:27:0x006d, B:10:0x001f, B:13:0x0029, B:16:0x0033), top: B:44:0x0003 }] */
    @Override // com.qualtrics.digital.Expression, com.qualtrics.digital.IEvaluable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean evaluate() throws java.lang.NumberFormatException {
        /*
            r11 = this;
            java.lang.String r0 = "Qualtrics"
            r1 = 0
            java.lang.String r2 = r11.TimeType     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r2 = r2.toLowerCase()     // Catch: java.lang.NumberFormatException -> Lc7
            int r3 = r2.hashCode()     // Catch: java.lang.NumberFormatException -> Lc7
            r4 = 99469071(0x5edc70f, float:2.2360495E-35)
            r5 = 2
            r6 = 1
            if (r3 == r4) goto L33
            r4 = 1064901855(0x3f791cdf, float:0.9730968)
            if (r3 == r4) goto L29
            r4 = 1970096767(0x756d4a7f, float:3.0080208E32)
            if (r3 == r4) goto L1f
            goto L3d
        L1f:
            java.lang.String r3 = "seconds"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.NumberFormatException -> Lc7
            if (r2 == 0) goto L3d
            r2 = r1
            goto L3e
        L29:
            java.lang.String r3 = "minutes"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.NumberFormatException -> Lc7
            if (r2 == 0) goto L3d
            r2 = r6
            goto L3e
        L33:
            java.lang.String r3 = "hours"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.NumberFormatException -> Lc7
            if (r2 == 0) goto L3d
            r2 = r5
            goto L3e
        L3d:
            r2 = -1
        L3e:
            if (r2 == 0) goto L6d
            if (r2 == r6) goto L64
            if (r2 == r5) goto L5b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> Lc7
            r2.<init>()     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r3 = "Unexpected duration time metric: "
            r2.append(r3)     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r3 = r11.TimeType     // Catch: java.lang.NumberFormatException -> Lc7
            r2.append(r3)     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r2 = r2.toString()     // Catch: java.lang.NumberFormatException -> Lc7
            android.util.Log.e(r0, r2)     // Catch: java.lang.NumberFormatException -> Lc7
            return r1
        L5b:
            com.qualtrics.digital.DurationTimer r2 = com.qualtrics.digital.DurationTimer.instance()     // Catch: java.lang.NumberFormatException -> Lc7
            double r2 = r2.getElapsedHours()     // Catch: java.lang.NumberFormatException -> Lc7
            goto L76
        L64:
            com.qualtrics.digital.DurationTimer r2 = com.qualtrics.digital.DurationTimer.instance()     // Catch: java.lang.NumberFormatException -> Lc7
            double r2 = r2.getElapsedMinutes()     // Catch: java.lang.NumberFormatException -> Lc7
            goto L76
        L6d:
            com.qualtrics.digital.DurationTimer r2 = com.qualtrics.digital.DurationTimer.instance()     // Catch: java.lang.NumberFormatException -> Lc7
            long r2 = r2.getElapsedSeconds()     // Catch: java.lang.NumberFormatException -> Lc7
            double r2 = (double) r2     // Catch: java.lang.NumberFormatException -> Lc7
        L76:
            java.lang.String r4 = r11.RightOperand     // Catch: java.lang.NumberFormatException -> Lc7
            long r4 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r7 = r11.getOperator()     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r7 = r7.toLowerCase()     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r8 = "greaterthan"
            boolean r7 = r7.equals(r8)     // Catch: java.lang.NumberFormatException -> Lc7
            r8 = 0
            if (r7 == 0) goto L96
            double r4 = (double) r4     // Catch: java.lang.NumberFormatException -> Lc7
            double r2 = r2 - r4
            int r11 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r11 <= 0) goto L95
            return r6
        L95:
            return r1
        L96:
            java.lang.String r7 = r11.getOperator()     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r7 = r7.toLowerCase()     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r10 = "lessthan"
            boolean r7 = r7.equals(r10)     // Catch: java.lang.NumberFormatException -> Lc7
            if (r7 == 0) goto Lae
            double r4 = (double) r4     // Catch: java.lang.NumberFormatException -> Lc7
            double r2 = r2 - r4
            int r11 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r11 >= 0) goto Lad
            return r6
        Lad:
            return r1
        Lae:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> Lc7
            r2.<init>()     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r3 = "Unexpected duration operator: "
            r2.append(r3)     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r3 = r11.getOperator()     // Catch: java.lang.NumberFormatException -> Lc7
            r2.append(r3)     // Catch: java.lang.NumberFormatException -> Lc7
            java.lang.String r2 = r2.toString()     // Catch: java.lang.NumberFormatException -> Lc7
            android.util.Log.e(r0, r2)     // Catch: java.lang.NumberFormatException -> Lc7
            goto Ldd
        Lc7:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unexpected duration number format"
            r2.append(r3)
            java.lang.String r11 = r11.RightOperand
            r2.append(r11)
            java.lang.String r11 = r2.toString()
            android.util.Log.e(r0, r11)
        Ldd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.DurationExpression.evaluate():boolean");
    }
}
