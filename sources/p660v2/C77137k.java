package p660v2;

import p502p2.C59327d;
import p660v2.C77131e;

/* compiled from: Optimizer.java */
/* renamed from: v2.k */
/* loaded from: classes.dex */
public class C77137k {

    /* renamed from: a */
    public static boolean[] f313464a = new boolean[3];

    /* renamed from: a */
    public static void m242165a(C77132f c77132f, C59327d c59327d, C77131e c77131e) {
        c77131e.f313359t = -1;
        c77131e.f313361u = -1;
        C77131e.b bVar = c77132f.f313320Z[0];
        C77131e.b bVar2 = C77131e.b.WRAP_CONTENT;
        if (bVar != bVar2 && c77131e.f313320Z[0] == C77131e.b.MATCH_PARENT) {
            int i14 = c77131e.f313309O.f313270g;
            int iM241991Y = c77132f.m241991Y() - c77131e.f313311Q.f313270g;
            C77130d c77130d = c77131e.f313309O;
            c77130d.f313272i = c59327d.m185621q(c77130d);
            C77130d c77130d2 = c77131e.f313311Q;
            c77130d2.f313272i = c59327d.m185621q(c77130d2);
            c59327d.m185610f(c77131e.f313309O.f313272i, i14);
            c59327d.m185610f(c77131e.f313311Q.f313272i, iM241991Y);
            c77131e.f313359t = 2;
            c77131e.m241976Q0(i14, iM241991Y);
        }
        if (c77132f.f313320Z[1] == bVar2 || c77131e.f313320Z[1] != C77131e.b.MATCH_PARENT) {
            return;
        }
        int i15 = c77131e.f313310P.f313270g;
        int iM242053x = c77132f.m242053x() - c77131e.f313312R.f313270g;
        C77130d c77130d3 = c77131e.f313310P;
        c77130d3.f313272i = c59327d.m185621q(c77130d3);
        C77130d c77130d4 = c77131e.f313312R;
        c77130d4.f313272i = c59327d.m185621q(c77130d4);
        c59327d.m185610f(c77131e.f313310P.f313272i, i15);
        c59327d.m185610f(c77131e.f313312R.f313272i, iM242053x);
        if (c77131e.f313344l0 > 0 || c77131e.m241989X() == 8) {
            C77130d c77130d5 = c77131e.f313313S;
            c77130d5.f313272i = c59327d.m185621q(c77130d5);
            c59327d.m185610f(c77131e.f313313S.f313272i, c77131e.f313344l0 + i15);
        }
        c77131e.f313361u = 2;
        c77131e.m242013h1(i15, iM242053x);
    }

    /* renamed from: b */
    public static final boolean m242166b(int i14, int i15) {
        return (i14 & i15) == i15;
    }
}
