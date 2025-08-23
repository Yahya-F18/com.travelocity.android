package ga;

import ca.C7781b;
import ca.C7791l;
import com.airbnb.lottie.C8619h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import p174da.C21400l;
import p284ha.AbstractC31649c;

/* compiled from: RepeaterParser.java */
/* renamed from: ga.e0 */
/* loaded from: classes12.dex */
public class C29168e0 {

    /* renamed from: a */
    public static final AbstractC31649c.a f108295a = AbstractC31649c.a.m94031a("nm", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "o", "tr", "hd");

    /* renamed from: a */
    public static C21400l m86843a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        String strNextString = null;
        C7781b c7781bM86834f = null;
        C7781b c7781bM86834f2 = null;
        C7791l c7791lM86827g = null;
        boolean zNextBoolean = false;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108295a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                c7781bM86834f = C29165d.m86834f(abstractC31649c, c8619h, false);
            } else if (iMo94028l == 2) {
                c7781bM86834f2 = C29165d.m86834f(abstractC31649c, c8619h, false);
            } else if (iMo94028l == 3) {
                c7791lM86827g = C29163c.m86827g(abstractC31649c, c8619h);
            } else if (iMo94028l != 4) {
                abstractC31649c.skipValue();
            } else {
                zNextBoolean = abstractC31649c.nextBoolean();
            }
        }
        return new C21400l(strNextString, c7781bM86834f, c7781bM86834f2, c7791lM86827g, zNextBoolean);
    }
}
