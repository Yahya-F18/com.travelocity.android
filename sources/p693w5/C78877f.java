package p693w5;

import java.util.ArrayList;
import nm3.AbstractC55507l0;
import nm3.C55528s0;
import p261g5.C28880a;
import p664v6.C77296e;

/* compiled from: ReplacingCuesResolver.java */
/* renamed from: w5.f */
/* loaded from: classes.dex */
public final class C78877f implements InterfaceC78872a {

    /* renamed from: a */
    public final ArrayList<C77296e> f323637a = new ArrayList<>();

    @Override // p693w5.InterfaceC78872a
    /* renamed from: a */
    public AbstractC55507l0<C28880a> mo247611a(long j14) {
        int iM247618f = m247618f(j14);
        if (iM247618f == 0) {
            return AbstractC55507l0.m172888A();
        }
        C77296e c77296e = this.f323637a.get(iM247618f - 1);
        long j15 = c77296e.f314087d;
        return (j15 == -9223372036854775807L || j14 < j15) ? c77296e.f314084a : AbstractC55507l0.m172888A();
    }

    @Override // p693w5.InterfaceC78872a
    /* renamed from: b */
    public long mo247612b(long j14) {
        if (this.f323637a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j14 < this.f323637a.get(0).f314085b) {
            return this.f323637a.get(0).f314085b;
        }
        for (int i14 = 1; i14 < this.f323637a.size(); i14++) {
            C77296e c77296e = this.f323637a.get(i14);
            if (j14 < c77296e.f314085b) {
                long j15 = this.f323637a.get(i14 - 1).f314087d;
                return (j15 == -9223372036854775807L || j15 <= j14 || j15 >= c77296e.f314085b) ? c77296e.f314085b : j15;
            }
        }
        long j16 = ((C77296e) C55528s0.m173034e(this.f323637a)).f314087d;
        if (j16 == -9223372036854775807L || j14 >= j16) {
            return Long.MIN_VALUE;
        }
        return j16;
    }

    @Override // p693w5.InterfaceC78872a
    /* renamed from: c */
    public void mo247613c(long j14) {
        int iM247618f = m247618f(j14);
        if (iM247618f > 0) {
            this.f323637a.subList(0, iM247618f).clear();
        }
    }

    @Override // p693w5.InterfaceC78872a
    public void clear() {
        this.f323637a.clear();
    }

    @Override // p693w5.InterfaceC78872a
    /* renamed from: d */
    public long mo247614d(long j14) {
        if (this.f323637a.isEmpty() || j14 < this.f323637a.get(0).f314085b) {
            return -9223372036854775807L;
        }
        for (int i14 = 1; i14 < this.f323637a.size(); i14++) {
            long j15 = this.f323637a.get(i14).f314085b;
            if (j14 == j15) {
                return j15;
            }
            if (j14 < j15) {
                C77296e c77296e = this.f323637a.get(i14 - 1);
                long j16 = c77296e.f314087d;
                return (j16 == -9223372036854775807L || j16 > j14) ? c77296e.f314085b : j16;
            }
        }
        C77296e c77296e2 = (C77296e) C55528s0.m173034e(this.f323637a);
        long j17 = c77296e2.f314087d;
        return (j17 == -9223372036854775807L || j14 < j17) ? c77296e2.f314085b : j17;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // p693w5.InterfaceC78872a
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo247615e(p664v6.C77296e r10, long r11) {
        /*
            r9 = this;
            long r0 = r10.f314085b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r4 = 1
            if (r0 == 0) goto Lf
            r0 = r4
            goto L10
        Lf:
            r0 = r1
        L10:
            androidx.media3.common.util.C4176a.m19070a(r0)
            long r5 = r10.f314085b
            int r0 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r0 > 0) goto L25
            long r5 = r10.f314087d
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L23
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 >= 0) goto L25
        L23:
            r0 = r4
            goto L26
        L25:
            r0 = r1
        L26:
            java.util.ArrayList<v6.e> r2 = r9.f323637a
            int r2 = r2.size()
            int r2 = r2 - r4
        L2d:
            if (r2 < 0) goto L58
            long r5 = r10.f314085b
            java.util.ArrayList<v6.e> r3 = r9.f323637a
            java.lang.Object r3 = r3.get(r2)
            v6.e r3 = (p664v6.C77296e) r3
            long r7 = r3.f314085b
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 < 0) goto L46
            java.util.ArrayList<v6.e> r9 = r9.f323637a
            int r2 = r2 + r4
            r9.add(r2, r10)
            return r0
        L46:
            java.util.ArrayList<v6.e> r3 = r9.f323637a
            java.lang.Object r3 = r3.get(r2)
            v6.e r3 = (p664v6.C77296e) r3
            long r5 = r3.f314085b
            int r3 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r3 > 0) goto L55
            r0 = r1
        L55:
            int r2 = r2 + (-1)
            goto L2d
        L58:
            java.util.ArrayList<v6.e> r9 = r9.f323637a
            r9.add(r1, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p693w5.C78877f.mo247615e(v6.e, long):boolean");
    }

    /* renamed from: f */
    public final int m247618f(long j14) {
        for (int i14 = 0; i14 < this.f323637a.size(); i14++) {
            if (j14 < this.f323637a.get(i14).f314085b) {
                return i14;
            }
        }
        return this.f323637a.size();
    }
}
