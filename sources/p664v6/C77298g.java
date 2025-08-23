package p664v6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import mm3.InterfaceC52600h;
import nm3.AbstractC55496h1;
import nm3.AbstractC55507l0;
import p261g5.C28880a;

/* compiled from: CuesWithTimingSubtitle.java */
/* renamed from: v6.g */
/* loaded from: classes12.dex */
public final class C77298g implements InterfaceC77302k {

    /* renamed from: f */
    public static final AbstractC55496h1<C77296e> f314088f = AbstractC55496h1.m172848d().m172852f(new InterfaceC52600h() { // from class: v6.f
        @Override // mm3.InterfaceC52600h
        public final Object apply(Object obj) {
            return Long.valueOf(C77298g.m242582e(((C77296e) obj).f314085b));
        }
    });

    /* renamed from: d */
    public final AbstractC55507l0<AbstractC55507l0<C28880a>> f314089d;

    /* renamed from: e */
    public final long[] f314090e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C77298g(java.util.List<p664v6.C77296e> r15) {
        /*
            r14 = this;
            r14.<init>()
            int r0 = r15.size()
            r1 = 2
            r2 = 0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = 1
            if (r0 != r5) goto L4a
            java.lang.Object r15 = nm3.C55528s0.m173037h(r15)
            v6.e r15 = (p664v6.C77296e) r15
            long r6 = r15.f314085b
            long r6 = m242582e(r6)
            long r8 = r15.f314086c
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 != 0) goto L32
            nm3.l0<g5.a> r15 = r15.f314084a
            nm3.l0 r15 = nm3.AbstractC55507l0.m172889B(r15)
            r14.f314089d = r15
            long[] r15 = new long[r5]
            r15[r2] = r6
            r14.f314090e = r15
            return
        L32:
            nm3.l0<g5.a> r0 = r15.f314084a
            nm3.l0 r3 = nm3.AbstractC55507l0.m172888A()
            nm3.l0 r0 = nm3.AbstractC55507l0.m172890C(r0, r3)
            r14.f314089d = r0
            long r3 = r15.f314086c
            long r3 = r3 + r6
            long[] r15 = new long[r1]
            r15[r2] = r6
            r15[r5] = r3
            r14.f314090e = r15
            return
        L4a:
            int r0 = r15.size()
            int r0 = r0 * r1
            long[] r0 = new long[r0]
            r14.f314090e = r0
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.util.Arrays.fill(r0, r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            nm3.h1<v6.e> r1 = p664v6.C77298g.f314088f
            nm3.l0 r15 = nm3.AbstractC55507l0.m172894H(r1, r15)
            r1 = r2
        L67:
            int r5 = r15.size()
            if (r2 >= r5) goto Ld3
            java.lang.Object r5 = r15.get(r2)
            v6.e r5 = (p664v6.C77296e) r5
            long r6 = r5.f314085b
            long r6 = m242582e(r6)
            long r8 = r5.f314086c
            long r8 = r8 + r6
            if (r1 == 0) goto Lb0
            long[] r10 = r14.f314090e
            int r11 = r1 + (-1)
            r12 = r10[r11]
            int r10 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r10 >= 0) goto L89
            goto Lb0
        L89:
            int r10 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r10 != 0) goto L9f
            java.lang.Object r10 = r0.get(r11)
            nm3.l0 r10 = (nm3.AbstractC55507l0) r10
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L9f
            nm3.l0<g5.a> r6 = r5.f314084a
            r0.set(r11, r6)
            goto Lbc
        L9f:
            java.lang.String r10 = "CuesWithTimingSubtitle"
            java.lang.String r12 = "Truncating unsupported overlapping cues."
            androidx.media3.common.util.C4203p.m19342h(r10, r12)
            long[] r10 = r14.f314090e
            r10[r11] = r6
            nm3.l0<g5.a> r6 = r5.f314084a
            r0.set(r11, r6)
            goto Lbc
        Lb0:
            long[] r10 = r14.f314090e
            int r11 = r1 + 1
            r10[r1] = r6
            nm3.l0<g5.a> r1 = r5.f314084a
            r0.add(r1)
            r1 = r11
        Lbc:
            long r5 = r5.f314086c
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto Ld0
            long[] r5 = r14.f314090e
            int r6 = r1 + 1
            r5[r1] = r8
            nm3.l0 r1 = nm3.AbstractC55507l0.m172888A()
            r0.add(r1)
            r1 = r6
        Ld0:
            int r2 = r2 + 1
            goto L67
        Ld3:
            nm3.l0 r15 = nm3.AbstractC55507l0.m172900u(r0)
            r14.f314089d = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p664v6.C77298g.<init>(java.util.List):void");
    }

    /* renamed from: e */
    public static long m242582e(long j14) {
        if (j14 == -9223372036854775807L) {
            return 0L;
        }
        return j14;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: a */
    public long mo27188a(int i14) {
        C4176a.m19070a(i14 < this.f314089d.size());
        return this.f314090e[i14];
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: b */
    public int mo27189b() {
        return this.f314089d.size();
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC55507l0<C28880a> mo27191k(long j14) {
        int iM19257h = C4197k0.m19257h(this.f314090e, j14, true, false);
        return iM19257h == -1 ? AbstractC55507l0.m172888A() : this.f314089d.get(iM19257h);
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: i */
    public int mo27190i(long j14) {
        int iM19245d = C4197k0.m19245d(this.f314090e, j14, false, false);
        if (iM19245d < this.f314089d.size()) {
            return iM19245d;
        }
        return -1;
    }
}
