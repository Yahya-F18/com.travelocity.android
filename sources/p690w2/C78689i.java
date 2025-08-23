package p690w2;

import java.util.ArrayList;
import p660v2.C77131e;
import p660v2.C77134h;
import p660v2.C77136j;

/* compiled from: Grouping.java */
/* renamed from: w2.i */
/* loaded from: classes.dex */
public class C78689i {
    /* renamed from: a */
    public static C78695o m247076a(C77131e c77131e, int i14, ArrayList<C78695o> arrayList, C78695o c78695o) {
        int iM242164u1;
        int i15 = i14 == 0 ? c77131e.f313302I0 : c77131e.f313304J0;
        if (i15 != -1 && (c78695o == null || i15 != c78695o.f322673b)) {
            int i16 = 0;
            while (true) {
                if (i16 >= arrayList.size()) {
                    break;
                }
                C78695o c78695o2 = arrayList.get(i16);
                if (c78695o2.m247091c() == i15) {
                    if (c78695o != null) {
                        c78695o.m247095g(i14, c78695o2);
                        arrayList.remove(c78695o);
                    }
                    c78695o = c78695o2;
                } else {
                    i16++;
                }
            }
        } else if (i15 != -1) {
            return c78695o;
        }
        if (c78695o == null) {
            if ((c77131e instanceof C77136j) && (iM242164u1 = ((C77136j) c77131e).m242164u1(i14)) != -1) {
                int i17 = 0;
                while (true) {
                    if (i17 >= arrayList.size()) {
                        break;
                    }
                    C78695o c78695o3 = arrayList.get(i17);
                    if (c78695o3.m247091c() == iM242164u1) {
                        c78695o = c78695o3;
                        break;
                    }
                    i17++;
                }
            }
            if (c78695o == null) {
                c78695o = new C78695o(i14);
            }
            arrayList.add(c78695o);
        }
        if (c78695o.m247089a(c77131e)) {
            if (c77131e instanceof C77134h) {
                C77134h c77134h = (C77134h) c77131e;
                c77134h.m242153t1().m241924c(c77134h.m242154u1() == 0 ? 1 : 0, arrayList, c78695o);
            }
            if (i14 == 0) {
                c77131e.f313302I0 = c78695o.m247091c();
                c77131e.f313309O.m241924c(i14, arrayList, c78695o);
                c77131e.f313311Q.m241924c(i14, arrayList, c78695o);
            } else {
                c77131e.f313304J0 = c78695o.m247091c();
                c77131e.f313310P.m241924c(i14, arrayList, c78695o);
                c77131e.f313313S.m241924c(i14, arrayList, c78695o);
                c77131e.f313312R.m241924c(i14, arrayList, c78695o);
            }
            c77131e.f313316V.m241924c(i14, arrayList, c78695o);
        }
        return c78695o;
    }

    /* renamed from: b */
    public static C78695o m247077b(ArrayList<C78695o> arrayList, int i14) {
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            C78695o c78695o = arrayList.get(i15);
            if (i14 == c78695o.f322673b) {
                return c78695o;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0349  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m247078c(p660v2.C77132f r17, p690w2.C78682b.b r18) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p690w2.C78689i.m247078c(v2.f, w2.b$b):boolean");
    }

    /* renamed from: d */
    public static boolean m247079d(C77131e.b bVar, C77131e.b bVar2, C77131e.b bVar3, C77131e.b bVar4) {
        C77131e.b bVar5;
        C77131e.b bVar6;
        C77131e.b bVar7 = C77131e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = C77131e.b.WRAP_CONTENT) || (bVar3 == C77131e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = C77131e.b.WRAP_CONTENT) || (bVar4 == C77131e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
