package ga;

import ca.C7781b;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import p174da.C21401m;
import p284ha.AbstractC31649c;

/* compiled from: RoundedCornersParser.java */
/* renamed from: ga.f0 */
/* loaded from: classes12.dex */
public class C29170f0 {

    /* renamed from: a */
    public static final AbstractC31649c.a f108297a = AbstractC31649c.a.m94031a("nm", "r", "hd");

    /* renamed from: a */
    public static C21401m m86845a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        boolean zNextBoolean = false;
        String strNextString = null;
        C7781b c7781bM86834f = null;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108297a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                c7781bM86834f = C29165d.m86834f(abstractC31649c, c8619h, true);
            } else if (iMo94028l != 2) {
                abstractC31649c.skipValue();
            } else {
                zNextBoolean = abstractC31649c.nextBoolean();
            }
        }
        if (zNextBoolean) {
            return null;
        }
        return new C21401m(strNextString, c7781bM86834f);
    }
}
