package ga;

import ca.C7781b;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import p174da.C21407s;
import p284ha.AbstractC31649c;

/* compiled from: ShapeTrimPathParser.java */
/* renamed from: ga.m0 */
/* loaded from: classes12.dex */
public class C29184m0 {

    /* renamed from: a */
    public static final AbstractC31649c.a f108325a = AbstractC31649c.a.m94031a("s", "e", "o", "nm", "m", "hd");

    /* renamed from: a */
    public static C21407s m86864a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        String strNextString = null;
        C21407s.a aVarM62882b = null;
        C7781b c7781bM86834f = null;
        C7781b c7781bM86834f2 = null;
        C7781b c7781bM86834f3 = null;
        boolean zNextBoolean = false;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108325a);
            if (iMo94028l == 0) {
                c7781bM86834f = C29165d.m86834f(abstractC31649c, c8619h, false);
            } else if (iMo94028l == 1) {
                c7781bM86834f2 = C29165d.m86834f(abstractC31649c, c8619h, false);
            } else if (iMo94028l == 2) {
                c7781bM86834f3 = C29165d.m86834f(abstractC31649c, c8619h, false);
            } else if (iMo94028l == 3) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 4) {
                aVarM62882b = C21407s.a.m62882b(abstractC31649c.nextInt());
            } else if (iMo94028l != 5) {
                abstractC31649c.skipValue();
            } else {
                zNextBoolean = abstractC31649c.nextBoolean();
            }
        }
        return new C21407s(strNextString, aVarM62882b, c7781bM86834f, c7781bM86834f2, c7781bM86834f3, zNextBoolean);
    }
}
