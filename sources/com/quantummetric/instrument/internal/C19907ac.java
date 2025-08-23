package com.quantummetric.instrument.internal;

import android.view.View;
import android.view.ViewGroup;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.quantummetric.instrument.QuantumMetric;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.ac */
/* loaded from: classes11.dex */
public final class C19907ac {

    /* renamed from: c */
    private boolean f66543c;

    /* renamed from: d */
    private C19958bz f66544d;

    /* renamed from: e */
    private a f66545e;

    /* renamed from: f */
    private int f66546f;

    /* renamed from: g */
    private int f66547g;

    /* renamed from: h */
    private int f66548h;

    /* renamed from: j */
    private boolean f66550j;

    /* renamed from: k */
    private long f66551k;

    /* renamed from: l */
    private long f66552l;

    /* renamed from: n */
    private long f66554n;

    /* renamed from: i */
    private boolean f66549i = true;

    /* renamed from: m */
    private final long[] f66553m = new long[10];

    /* renamed from: a */
    private List<String> f66541a = new ArrayList();

    /* renamed from: b */
    private List<String> f66542b = new ArrayList();

    /* renamed from: com.quantummetric.instrument.internal.ac$a */
    public static abstract class a {

        /* renamed from: a */
        C19958bz f66555a;

        /* renamed from: b */
        int f66556b = C20020ed.m57221b();

        public a(C19958bz c19958bz) {
            this.f66555a = c19958bz;
        }

        /* renamed from: a */
        public abstract int mo56183a();

        /* renamed from: b */
        public abstract int mo56184b();

        /* renamed from: c */
        public abstract int mo56185c();

        /* renamed from: d */
        public abstract int mo56186d();
    }

    /* renamed from: com.quantummetric.instrument.internal.ac$b */
    public static class b extends a {

        /* renamed from: c */
        private final int f66557c;

        public b(C19957by c19957by) {
            super(c19957by);
            this.f66557c = 10;
        }

        @Override // com.quantummetric.instrument.internal.C19907ac.a
        /* renamed from: a */
        public final int mo56183a() {
            return ((C19957by) this.f66555a).f67070q * 10;
        }

        @Override // com.quantummetric.instrument.internal.C19907ac.a
        /* renamed from: b */
        public final int mo56184b() {
            return ((C19957by) this.f66555a).f67071r * 10;
        }

        @Override // com.quantummetric.instrument.internal.C19907ac.a
        /* renamed from: c */
        public final int mo56185c() {
            return (((C19957by) this.f66555a).f67069p - 1) * 10;
        }

        @Override // com.quantummetric.instrument.internal.C19907ac.a
        /* renamed from: d */
        public final int mo56186d() {
            return ((C19957by) this.f66555a).f67071r * 10;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ac$c */
    public static class c extends a {

        /* renamed from: c */
        private int f66558c;

        public c(C19958bz c19958bz) {
            super(c19958bz);
            m56187e();
        }

        /* renamed from: e */
        private void m56187e() {
            C19958bz c19958bz = this.f66555a;
            if (c19958bz == null || c19958bz.f67122E.get() == null) {
                return;
            }
            this.f66558c = this.f66555a.f67122E.get().getHeight();
        }

        @Override // com.quantummetric.instrument.internal.C19907ac.a
        /* renamed from: a */
        public final int mo56183a() {
            return this.f66555a.f67077u;
        }

        @Override // com.quantummetric.instrument.internal.C19907ac.a
        /* renamed from: b */
        public final int mo56184b() {
            return this.f66555a.f67077u + this.f66558c;
        }

        @Override // com.quantummetric.instrument.internal.C19907ac.a
        /* renamed from: c */
        public final int mo56185c() {
            C19958bz c19958bz = this.f66555a;
            if (c19958bz != null && c19958bz.f67122E.get() != null) {
                ViewGroup viewGroup = (ViewGroup) this.f66555a.f67122E.get();
                View childAt = viewGroup.getChildCount() > 0 ? viewGroup.getChildAt(0) : null;
                if (childAt != null) {
                    return childAt.getHeight();
                }
            }
            return 0;
        }

        @Override // com.quantummetric.instrument.internal.C19907ac.a
        /* renamed from: d */
        public final int mo56186d() {
            m56187e();
            return this.f66558c;
        }
    }

    /* renamed from: d */
    private void m56175d() {
        int iMo56185c = this.f66545e.mo56185c();
        if (iMo56185c == this.f66546f || iMo56185c <= 0) {
            this.f66549i = false;
            return;
        }
        int iMo56186d = this.f66545e.mo56186d();
        this.f66546f = iMo56185c;
        this.f66547g = (iMo56186d * 100) / iMo56185c;
    }

    /* renamed from: a */
    public final void m56176a() {
        C19958bz c19958bz = this.f66544d;
        if (c19958bz != null) {
            c19958bz.f67082z = false;
        }
        this.f66544d = null;
        this.f66547g = 0;
        this.f66548h = 0;
        this.f66546f = 0;
        this.f66549i = true;
        this.f66551k = 0L;
        Arrays.fill(this.f66553m, 0L);
        this.f66554n = 0L;
        this.f66550j = false;
    }

    /* renamed from: b */
    public final void m56180b() {
        int iM57222b = C20020ed.m57222b(C20020ed.m57221b());
        if (iM57222b > this.f66548h) {
            this.f66548h = iM57222b;
            QuantumMetric.sendOutOfBandData("sd", Integer.valueOf(iM57222b));
        }
    }

    /* renamed from: c */
    public final boolean m56182c() {
        return this.f66549i;
    }

    /* renamed from: a */
    private void m56173a(long j14) {
        long j15 = j14 - this.f66552l;
        this.f66554n = j14;
        for (int i14 = 0; i14 < this.f66553m.length; i14++) {
            QuantumMetric.sendOutOfBandData("sd".concat(String.valueOf(i14)), Long.valueOf((this.f66553m[i14] * 100) / j15));
        }
    }

    /* renamed from: b */
    public final void m56181b(C19958bz c19958bz) {
        try {
            if (this.f66544d == c19958bz) {
                this.f66550j = true;
                m56175d();
                if (this.f66546f > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f66551k;
                    if (jCurrentTimeMillis2 > 1000) {
                        m56174a(jCurrentTimeMillis, jCurrentTimeMillis2);
                        m56179a(false, jCurrentTimeMillis);
                    }
                    int iMo56184b = (this.f66545e.mo56184b() * 100) / this.f66546f;
                    if (iMo56184b > 100 || iMo56184b <= this.f66547g) {
                        return;
                    }
                    this.f66547g = iMo56184b;
                    QuantumMetric.sendOutOfBandData("xs", Integer.valueOf(iMo56184b));
                    a aVar = this.f66545e;
                    int iM57222b = C20020ed.m57222b(aVar.f66556b + aVar.f66555a.f67077u);
                    if (iM57222b > this.f66548h) {
                        this.f66548h = iM57222b;
                        QuantumMetric.sendOutOfBandData("sd", Integer.valueOf(iM57222b));
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m56174a(long j14, long j15) {
        this.f66551k = j14;
        int i14 = this.f66546f / 10;
        if (i14 > 0) {
            float f14 = i14;
            int iRound = Math.round(this.f66545e.mo56183a() / f14);
            int iRound2 = Math.round(this.f66545e.mo56184b() / f14);
            if (iRound >= iRound2 || iRound2 > this.f66553m.length) {
                return;
            }
            while (iRound < iRound2) {
                long[] jArr = this.f66553m;
                jArr[iRound] = jArr[iRound] + j15;
                iRound++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56177a(com.quantummetric.instrument.internal.C19958bz r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            if (r7 == 0) goto Lc7
            java.lang.ref.WeakReference<android.view.View> r0 = r7.f67122E
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Lc7
            java.lang.ref.WeakReference<android.view.View> r0 = r7.f67122E
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r1 = r6.f66543c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L5d
            java.lang.String r1 = com.quantummetric.instrument.internal.C20020ed.m57195a(r0)
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.util.List<java.lang.String> r4 = r6.f66541a
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L3f
            java.util.List<java.lang.String> r4 = r6.f66541a
            boolean r4 = r4.contains(r1)
            if (r4 != 0) goto L3f
            java.util.List<java.lang.String> r4 = r6.f66541a
            boolean r4 = r4.contains(r0)
            if (r4 == 0) goto L3d
            goto L3f
        L3d:
            r4 = r2
            goto L40
        L3f:
            r4 = r3
        L40:
            if (r4 == 0) goto L5e
            java.util.List<java.lang.String> r5 = r6.f66542b
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L5e
            java.util.List<java.lang.String> r4 = r6.f66542b
            boolean r1 = r4.contains(r1)
            if (r1 != 0) goto L5b
            java.util.List<java.lang.String> r1 = r6.f66542b
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L5b
            goto L5d
        L5b:
            r4 = r2
            goto L5e
        L5d:
            r4 = r3
        L5e:
            if (r4 == 0) goto Lc7
            java.lang.ref.WeakReference<android.view.View> r0 = r7.f67122E
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r1 = r0 instanceof android.widget.ScrollView
            if (r1 != 0) goto L78
            boolean r1 = com.quantummetric.instrument.internal.C20029j.m57351g(r0)
            if (r1 != 0) goto L78
            boolean r1 = com.quantummetric.instrument.internal.C20029j.m57328a(r0)
            if (r1 == 0) goto Lc7
        L78:
            int r1 = r0.getHeight()
            float r1 = (float) r1
            int r4 = com.quantummetric.instrument.internal.C20020ed.m57221b()
            float r4 = (float) r4
            float r1 = r1 / r4
            r4 = 1058642330(0x3f19999a, float:0.6)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 <= 0) goto L9e
            int r0 = r0.getWidth()
            float r0 = (float) r0
            int r1 = com.quantummetric.instrument.internal.C20020ed.m57185a()
            float r1 = (float) r1
            float r0 = r0 / r1
            r1 = 1063675494(0x3f666666, float:0.9)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L9e
            r0 = r3
            goto L9f
        L9e:
            r0 = r2
        L9f:
            if (r0 == 0) goto Lc7
            r6.f66549i = r2
            r6.f66544d = r7
            boolean r0 = r7 instanceof com.quantummetric.instrument.internal.C19957by
            if (r0 == 0) goto Lb4
            com.quantummetric.instrument.internal.ac$b r0 = new com.quantummetric.instrument.internal.ac$b
            r1 = r7
            com.quantummetric.instrument.internal.by r1 = (com.quantummetric.instrument.internal.C19957by) r1
            r0.<init>(r1)
        Lb1:
            r6.f66545e = r0
            goto Lba
        Lb4:
            com.quantummetric.instrument.internal.ac$c r0 = new com.quantummetric.instrument.internal.ac$c
            r0.<init>(r7)
            goto Lb1
        Lba:
            long r0 = java.lang.System.currentTimeMillis()
            r6.f66551k = r0
            r6.f66552l = r0
            r6.m56175d()
            r7.f67082z = r3
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19907ac.m56177a(com.quantummetric.instrument.internal.bz):void");
    }

    /* renamed from: a */
    public final void m56178a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f66541a = C19973cm.m56649a(jSONObject, "root_names");
            this.f66542b = C19973cm.m56649a(jSONObject, "ignore_names");
            this.f66543c = (this.f66541a.isEmpty() && this.f66542b.isEmpty()) ? false : true;
        }
    }

    /* renamed from: a */
    public final void m56179a(boolean z14, long j14) {
        try {
            C19958bz c19958bz = this.f66544d;
            if (c19958bz == null || c19958bz.f67122E.get() == null || this.f66546f <= 0) {
                return;
            }
            if (this.f66554n == 0) {
                this.f66554n = j14;
            }
            if (z14 && this.f66550j) {
                this.f66550j = false;
                if (j14 - this.f66554n >= 30000) {
                    return;
                } else {
                    m56174a(j14, j14 - this.f66551k);
                }
            } else if (j14 - this.f66554n <= ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY) {
                return;
            }
            m56173a(j14);
        } catch (Exception unused) {
        }
    }
}
