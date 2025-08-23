package com.quantummetric.instrument.internal;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* renamed from: com.quantummetric.instrument.internal.x */
/* loaded from: classes11.dex */
public final class ComponentCallbacks2C20048x implements ComponentCallbacks2 {

    /* renamed from: a */
    private final C19985cy f68110a;

    public ComponentCallbacks2C20048x(C19985cy c19985cy) {
        this.f68110a = c19985cy;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.content.ComponentCallbacks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTrimMemory(int r6) {
        /*
            r5 = this;
            com.quantummetric.instrument.internal.cy r0 = r5.f68110a
            boolean r0 = r0.m56817c()
            if (r0 == 0) goto L80
            com.quantummetric.instrument.internal.cy r5 = r5.f68110a
            com.quantummetric.instrument.internal.cm r5 = r5.m56820f()
            r0 = 0
            r1 = 1
            java.lang.String r2 = "memory_management"
            org.json.JSONObject r5 = r5.optJSONObject(r2)     // Catch: java.lang.Exception -> L25
            if (r5 == 0) goto L25
            java.lang.String r2 = "ignore_memory_warnings"
            boolean r2 = r5.optBoolean(r2)     // Catch: java.lang.Exception -> L25
            java.lang.String r3 = "ignore_background_warnings"
            boolean r5 = r5.optBoolean(r3, r1)     // Catch: java.lang.Exception -> L26
            goto L27
        L25:
            r2 = r0
        L26:
            r5 = r1
        L27:
            r3 = 5
            r4 = 0
            if (r6 == r3) goto L59
            r3 = 10
            if (r6 == r3) goto L55
            r3 = 15
            if (r6 == r3) goto L51
            r3 = 60
            if (r6 == r3) goto L49
            r3 = 80
            if (r6 == r3) goto L3c
            goto L4f
        L3c:
            if (r2 != 0) goto L41
            if (r5 != 0) goto L41
            goto L42
        L41:
            r1 = r0
        L42:
            if (r5 != 0) goto L47
            java.lang.String r5 = "Background - Critical"
            goto L5c
        L47:
            r5 = r4
            goto L5c
        L49:
            if (r5 != 0) goto L4f
            java.lang.String r5 = "Background - Moderate"
        L4d:
            r1 = r0
            goto L5c
        L4f:
            r1 = r0
            goto L47
        L51:
            r1 = r1 ^ r2
            java.lang.String r5 = "Non-Expendable - Critical"
            goto L5c
        L55:
            r1 = r1 ^ r2
            java.lang.String r5 = "Non-Expendable - Low"
            goto L5c
        L59:
            java.lang.String r5 = "Non-Expendable - Moderate"
            goto L4d
        L5c:
            boolean r6 = com.quantummetric.instrument.internal.C20020ed.m57232b(r5)
            if (r6 != 0) goto L73
            java.lang.String r6 = "Trim Memory Request Received: "
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r5 = r6.concat(r5)
            com.quantummetric.instrument.internal.dc[] r6 = new com.quantummetric.instrument.internal.C19991dc[r0]
            r0 = -34
            com.quantummetric.instrument.internal.C20012dx.m57161a(r0, r5, r4, r6)
        L73:
            boolean r5 = com.quantummetric.instrument.internal.C20014dz.m57168a()
            if (r5 != 0) goto L80
            if (r1 == 0) goto L80
            java.lang.String r5 = "Trim memory request received. Stopping Quantum Metric SDK"
            com.quantummetric.instrument.internal.C20012dx.m57163a(r5)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.ComponentCallbacks2C20048x.onTrimMemory(int):void");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
