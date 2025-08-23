package ga;

import ca.C7787h;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import p174da.C21405q;
import p284ha.AbstractC31649c;

/* compiled from: ShapePathParser.java */
/* renamed from: ga.k0 */
/* loaded from: classes12.dex */
public class C29180k0 {

    /* renamed from: a */
    public static AbstractC31649c.a f108319a = AbstractC31649c.a.m94031a("nm", "ind", "ks", "hd");

    /* renamed from: a */
    public static C21405q m86860a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        String strNextString = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        C7787h c7787hM86839k = null;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108319a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                iNextInt = abstractC31649c.nextInt();
            } else if (iMo94028l == 2) {
                c7787hM86839k = C29165d.m86839k(abstractC31649c, c8619h);
            } else if (iMo94028l != 3) {
                abstractC31649c.skipValue();
            } else {
                zNextBoolean = abstractC31649c.nextBoolean();
            }
        }
        return new C21405q(strNextString, iNextInt, c7787hM86839k, zNextBoolean);
    }
}
