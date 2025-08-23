package com.quantummetric.instrument.internal;

import com.quantummetric.instrument.QuantumMetric;

/* renamed from: com.quantummetric.instrument.internal.dz */
/* loaded from: classes11.dex */
public final class C20014dz {

    /* renamed from: a */
    private static volatile boolean f67756a;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m57167a(boolean r4) {
        /*
            if (r4 == 0) goto L5
            java.lang.String r0 = "pause"
            goto L7
        L5:
            java.lang.String r0 = "resume"
        L7:
            com.quantummetric.instrument.internal.cy r1 = com.quantummetric.instrument.internal.C19985cy.m56806a()
            boolean r1 = r1.m56816b()
            java.lang.String r2 = "QM Native SDK"
            if (r1 != 0) goto L1d
            java.lang.String r1 = "QM is not initialized, cannot call "
            java.lang.String r0 = r1.concat(r0)
        L19:
            android.util.Log.e(r2, r0)
            goto L38
        L1d:
            boolean r1 = com.quantummetric.instrument.internal.C20014dz.f67756a
            if (r1 != r4) goto L38
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "QM is already "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r3 = "d, no need to call "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L19
        L38:
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L42
            boolean r2 = com.quantummetric.instrument.internal.C20014dz.f67756a
            if (r2 != 0) goto L42
            r2 = r1
            goto L43
        L42:
            r2 = r0
        L43:
            com.quantummetric.instrument.internal.cy r3 = com.quantummetric.instrument.internal.C19985cy.m56806a()
            boolean r3 = r3.m56816b()
            if (r3 == 0) goto L54
            if (r4 != 0) goto L54
            boolean r3 = com.quantummetric.instrument.internal.C20014dz.f67756a
            if (r3 == 0) goto L54
            r0 = r1
        L54:
            com.quantummetric.instrument.internal.C20014dz.f67756a = r4
            if (r2 == 0) goto L66
            com.quantummetric.instrument.internal.cy r4 = com.quantummetric.instrument.internal.C19985cy.m56806a()
            com.quantummetric.instrument.internal.l r4 = r4.m56832r()
            com.quantummetric.instrument.internal.l$a r0 = com.quantummetric.instrument.internal.C20033l.a.SDK_PAUSE
        L62:
            r4.m57368a(r0)
            return
        L66:
            if (r0 == 0) goto L73
            com.quantummetric.instrument.internal.cy r4 = com.quantummetric.instrument.internal.C19985cy.m56806a()
            com.quantummetric.instrument.internal.l r4 = r4.m56832r()
            com.quantummetric.instrument.internal.l$a r0 = com.quantummetric.instrument.internal.C20033l.a.SDK_RESUME
            goto L62
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20014dz.m57167a(boolean):void");
    }

    /* renamed from: b */
    public static boolean m57169b() {
        return f67756a || !C19985cy.m56806a().m56816b();
    }

    /* renamed from: c */
    public static QuantumMetric.State m57170c() {
        return !C19985cy.m56806a().m56816b() ? QuantumMetric.State.Uninitialized : f67756a ? QuantumMetric.State.Paused : QuantumMetric.State.Running;
    }

    /* renamed from: a */
    public static boolean m57168a() {
        return f67756a;
    }
}
