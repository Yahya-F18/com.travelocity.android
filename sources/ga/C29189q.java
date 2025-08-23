package ga;

import ca.C7781b;
import ca.C7782c;
import ca.C7783d;
import ca.C7785f;
import com.airbnb.lottie.C8619h;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p174da.C21394f;
import p174da.C21406r;
import p174da.EnumC21395g;
import p284ha.AbstractC31649c;
import p341ja.C36308a;

/* compiled from: GradientStrokeParser.java */
/* renamed from: ga.q */
/* loaded from: classes12.dex */
public class C29189q {

    /* renamed from: a */
    public static final AbstractC31649c.a f108330a = AbstractC31649c.a.m94031a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b */
    public static final AbstractC31649c.a f108331b = AbstractC31649c.a.m94031a("p", "k");

    /* renamed from: c */
    public static final AbstractC31649c.a f108332c = AbstractC31649c.a.m94031a("n", Defaults.ABLY_VERSION_PARAM);

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    /* renamed from: a */
    public static C21394f m86872a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        C7783d c7783d;
        ArrayList arrayList = new ArrayList();
        EnumC21395g enumC21395g = null;
        String strNextString = null;
        C7782c c7782cM86835g = null;
        C7785f c7785fM86837i = null;
        C7785f c7785fM86837i2 = null;
        C7781b c7781bM86833e = null;
        C21406r.b bVar = null;
        C21406r.c cVar = null;
        C7781b c7781b = null;
        float fNextDouble = 0.0f;
        boolean zNextBoolean = false;
        C7783d c7783dM86836h = null;
        while (abstractC31649c.hasNext()) {
            EnumC21395g enumC21395g2 = enumC21395g;
            switch (abstractC31649c.mo94028l(f108330a)) {
                case 0:
                    strNextString = abstractC31649c.nextString();
                    enumC21395g = enumC21395g2;
                    break;
                case 1:
                    c7783d = c7783dM86836h;
                    abstractC31649c.mo94023c();
                    int iNextInt = -1;
                    while (abstractC31649c.hasNext()) {
                        int iMo94028l = abstractC31649c.mo94028l(f108331b);
                        if (iMo94028l == 0) {
                            iNextInt = abstractC31649c.nextInt();
                        } else if (iMo94028l != 1) {
                            abstractC31649c.mo94029m();
                            abstractC31649c.skipValue();
                        } else {
                            c7782cM86835g = C29165d.m86835g(abstractC31649c, c8619h, iNextInt);
                        }
                    }
                    abstractC31649c.mo94025e();
                    enumC21395g = enumC21395g2;
                    c7783dM86836h = c7783d;
                    break;
                case 2:
                    c7783dM86836h = C29165d.m86836h(abstractC31649c, c8619h);
                    enumC21395g = enumC21395g2;
                    break;
                case 3:
                    c7783d = c7783dM86836h;
                    enumC21395g = abstractC31649c.nextInt() == 1 ? EnumC21395g.LINEAR : EnumC21395g.RADIAL;
                    c7783dM86836h = c7783d;
                    break;
                case 4:
                    c7785fM86837i = C29165d.m86837i(abstractC31649c, c8619h);
                    enumC21395g = enumC21395g2;
                    break;
                case 5:
                    c7785fM86837i2 = C29165d.m86837i(abstractC31649c, c8619h);
                    enumC21395g = enumC21395g2;
                    break;
                case 6:
                    c7781bM86833e = C29165d.m86833e(abstractC31649c, c8619h);
                    enumC21395g = enumC21395g2;
                    break;
                case 7:
                    c7783d = c7783dM86836h;
                    bVar = C21406r.b.values()[abstractC31649c.nextInt() - 1];
                    enumC21395g = enumC21395g2;
                    c7783dM86836h = c7783d;
                    break;
                case 8:
                    c7783d = c7783dM86836h;
                    cVar = C21406r.c.values()[abstractC31649c.nextInt() - 1];
                    enumC21395g = enumC21395g2;
                    c7783dM86836h = c7783d;
                    break;
                case 9:
                    c7783d = c7783dM86836h;
                    fNextDouble = (float) abstractC31649c.nextDouble();
                    enumC21395g = enumC21395g2;
                    c7783dM86836h = c7783d;
                    break;
                case 10:
                    zNextBoolean = abstractC31649c.nextBoolean();
                    enumC21395g = enumC21395g2;
                    break;
                case 11:
                    abstractC31649c.mo94022b();
                    while (abstractC31649c.hasNext()) {
                        abstractC31649c.mo94023c();
                        String strNextString2 = null;
                        C7781b c7781bM86833e2 = null;
                        while (abstractC31649c.hasNext()) {
                            int iMo94028l2 = abstractC31649c.mo94028l(f108332c);
                            if (iMo94028l2 != 0) {
                                C7783d c7783d2 = c7783dM86836h;
                                if (iMo94028l2 != 1) {
                                    abstractC31649c.mo94029m();
                                    abstractC31649c.skipValue();
                                } else {
                                    c7781bM86833e2 = C29165d.m86833e(abstractC31649c, c8619h);
                                }
                                c7783dM86836h = c7783d2;
                            } else {
                                strNextString2 = abstractC31649c.nextString();
                            }
                        }
                        C7783d c7783d3 = c7783dM86836h;
                        abstractC31649c.mo94025e();
                        if (strNextString2.equals("o")) {
                            c7781b = c7781bM86833e2;
                        } else {
                            if (strNextString2.equals("d") || strNextString2.equals("g")) {
                                c8619h.m34868v(true);
                                arrayList.add(c7781bM86833e2);
                            }
                            c7783dM86836h = c7783d3;
                        }
                        c7783dM86836h = c7783d3;
                    }
                    c7783d = c7783dM86836h;
                    abstractC31649c.mo94024d();
                    if (arrayList.size() == 1) {
                        arrayList.add((C7781b) arrayList.get(0));
                    }
                    enumC21395g = enumC21395g2;
                    c7783dM86836h = c7783d;
                    break;
                default:
                    abstractC31649c.mo94029m();
                    abstractC31649c.skipValue();
                    enumC21395g = enumC21395g2;
                    break;
            }
        }
        C7783d c7783d4 = c7783dM86836h;
        return new C21394f(strNextString, enumC21395g, c7782cM86835g, c7783d4 == null ? new C7783d(Collections.singletonList(new C36308a(100))) : c7783d4, c7785fM86837i, c7785fM86837i2, c7781bM86833e, bVar, cVar, fNextDouble, arrayList, c7781b, zNextBoolean);
    }
}
