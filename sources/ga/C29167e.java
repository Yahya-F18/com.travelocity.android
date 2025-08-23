package ga;

import com.airbnb.lottie.C8619h;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import p174da.C21389a;
import p284ha.AbstractC31649c;

/* compiled from: BlurEffectParser.java */
/* renamed from: ga.e */
/* loaded from: classes12.dex */
public class C29167e {

    /* renamed from: a */
    public static final AbstractC31649c.a f108293a = AbstractC31649c.a.m94031a("ef");

    /* renamed from: b */
    public static final AbstractC31649c.a f108294b = AbstractC31649c.a.m94031a("ty", Defaults.ABLY_VERSION_PARAM);

    /* renamed from: a */
    public static C21389a m86841a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        abstractC31649c.mo94023c();
        C21389a c21389a = null;
        while (true) {
            boolean z14 = false;
            while (abstractC31649c.hasNext()) {
                int iMo94028l = abstractC31649c.mo94028l(f108294b);
                if (iMo94028l != 0) {
                    if (iMo94028l != 1) {
                        abstractC31649c.mo94029m();
                        abstractC31649c.skipValue();
                    } else if (z14) {
                        c21389a = new C21389a(C29165d.m86833e(abstractC31649c, c8619h));
                    } else {
                        abstractC31649c.skipValue();
                    }
                } else if (abstractC31649c.nextInt() == 0) {
                    z14 = true;
                }
            }
            abstractC31649c.mo94025e();
            return c21389a;
        }
    }

    /* renamed from: b */
    public static C21389a m86842b(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        C21389a c21389a = null;
        while (abstractC31649c.hasNext()) {
            if (abstractC31649c.mo94028l(f108293a) != 0) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                abstractC31649c.mo94022b();
                while (abstractC31649c.hasNext()) {
                    C21389a c21389aM86841a = m86841a(abstractC31649c, c8619h);
                    if (c21389aM86841a != null) {
                        c21389a = c21389aM86841a;
                    }
                }
                abstractC31649c.mo94024d();
            }
        }
        return c21389a;
    }
}
