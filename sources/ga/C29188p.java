package ga;

import android.graphics.Path;
import ca.C7782c;
import ca.C7783d;
import ca.C7785f;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import java.util.Collections;
import p174da.C21393e;
import p174da.EnumC21395g;
import p284ha.AbstractC31649c;
import p341ja.C36308a;

/* compiled from: GradientFillParser.java */
/* renamed from: ga.p */
/* loaded from: classes12.dex */
public class C29188p {

    /* renamed from: a */
    public static final AbstractC31649c.a f108328a = AbstractC31649c.a.m94031a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* renamed from: b */
    public static final AbstractC31649c.a f108329b = AbstractC31649c.a.m94031a("p", "k");

    /* renamed from: a */
    public static C21393e m86871a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        C7783d c7783d = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        EnumC21395g enumC21395g = null;
        C7782c c7782cM86835g = null;
        C7785f c7785fM86837i = null;
        C7785f c7785fM86837i2 = null;
        boolean zNextBoolean = false;
        while (abstractC31649c.hasNext()) {
            switch (abstractC31649c.mo94028l(f108328a)) {
                case 0:
                    strNextString = abstractC31649c.nextString();
                    break;
                case 1:
                    abstractC31649c.mo94023c();
                    int iNextInt = -1;
                    while (abstractC31649c.hasNext()) {
                        int iMo94028l = abstractC31649c.mo94028l(f108329b);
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
                    break;
                case 2:
                    c7783d = C29165d.m86836h(abstractC31649c, c8619h);
                    break;
                case 3:
                    enumC21395g = abstractC31649c.nextInt() == 1 ? EnumC21395g.LINEAR : EnumC21395g.RADIAL;
                    break;
                case 4:
                    c7785fM86837i = C29165d.m86837i(abstractC31649c, c8619h);
                    break;
                case 5:
                    c7785fM86837i2 = C29165d.m86837i(abstractC31649c, c8619h);
                    break;
                case 6:
                    fillType = abstractC31649c.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zNextBoolean = abstractC31649c.nextBoolean();
                    break;
                default:
                    abstractC31649c.mo94029m();
                    abstractC31649c.skipValue();
                    break;
            }
        }
        if (c7783d == null) {
            c7783d = new C7783d(Collections.singletonList(new C36308a(100)));
        }
        return new C21393e(strNextString, enumC21395g, fillType, c7782cM86835g, c7783d, c7785fM86837i, c7785fM86837i2, null, null, zNextBoolean);
    }
}
