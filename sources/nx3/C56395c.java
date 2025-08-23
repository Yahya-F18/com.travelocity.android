package nx3;

import java.util.regex.Pattern;

/* compiled from: DefaultCurrencyUnitDataProvider.java */
/* renamed from: nx3.c */
/* loaded from: classes11.dex */
public class C56395c extends AbstractC56394b {

    /* renamed from: a */
    public static final Pattern f223512a = Pattern.compile("([A-Z]{3}),(-1|[0-9]{1,3}),(-1|[0-9]),([A-Z]*)#?.*");

    @Override // nx3.AbstractC56394b
    /* renamed from: a */
    public void mo175689a() throws Exception {
        m175691c("/org/joda/money/MoneyData.csv", true);
        m175691c("/org/joda/money/MoneyDataExtension.csv", false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x002c: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:45), block:B:10:0x002b */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m175691c(java.lang.String r9, boolean r10) throws java.lang.Exception {
        /*
            r8 = this;
            r0 = 0
            java.lang.Class r1 = r8.getClass()     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La3
            java.io.InputStream r1 = r1.getResourceAsStream(r9)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La3
            if (r1 != 0) goto L33
            if (r10 != 0) goto Le
            goto L33
        Le:
            java.io.FileNotFoundException r8 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r10.<init>()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            java.lang.String r2 = "Data file "
            r10.append(r2)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r10.append(r9)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            java.lang.String r9 = " not found"
            r10.append(r9)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            throw r8     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
        L2a:
            r8 = move-exception
            r9 = r0
            r0 = r1
            goto La7
        L2f:
            r8 = move-exception
        L30:
            r0 = r8
            goto La6
        L33:
            if (r1 != 0) goto L3d
            if (r10 != 0) goto L3d
            if (r1 == 0) goto L9f
            r1.close()
            return
        L3d:
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            java.io.InputStreamReader r10 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            java.lang.String r2 = "UTF-8"
            r10.<init>(r1, r2)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
        L49:
            java.lang.String r10 = r9.readLine()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            if (r10 == 0) goto L9a
            java.util.regex.Pattern r2 = nx3.C56395c.f223512a     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            java.util.regex.Matcher r10 = r2.matcher(r10)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            boolean r2 = r10.matches()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            if (r2 == 0) goto L49
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r2.<init>()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r3 = 4
            java.lang.String r3 = r10.group(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r4 = 1
            java.lang.String r5 = r10.group(r4)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            int r6 = r3.length()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r7 = 2
            int r6 = r6 % r7
            if (r6 != r4) goto L73
            goto L49
        L73:
            r4 = 0
        L74:
            int r6 = r3.length()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            if (r4 >= r6) goto L85
            int r6 = r4 + 2
            java.lang.String r4 = r3.substring(r4, r6)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r2.add(r4)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r4 = r6
            goto L74
        L85:
            java.lang.String r3 = r10.group(r7)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r4 = 3
            java.lang.String r10 = r10.group(r4)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            r8.m175690b(r5, r3, r10, r2)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2f
            goto L49
        L9a:
            if (r1 == 0) goto L9f
            r1.close()
        L9f:
            return
        La0:
            r8 = move-exception
            r9 = r0
            goto La7
        La3:
            r8 = move-exception
            r1 = r0
            goto L30
        La6:
            throw r0     // Catch: java.lang.Throwable -> L2a
        La7:
            if (r0 == 0) goto Lb3
            if (r9 == 0) goto Lb0
            r0.close()     // Catch: java.io.IOException -> Laf
            goto Lb3
        Laf:
            throw r9
        Lb0:
            r0.close()
        Lb3:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: nx3.C56395c.m175691c(java.lang.String, boolean):void");
    }
}
