package ga;

import ca.C7780a;
import ca.C7781b;
import ca.C7790k;
import com.airbnb.lottie.C8619h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import p284ha.AbstractC31649c;

/* compiled from: AnimatableTextPropertiesParser.java */
/* renamed from: ga.b */
/* loaded from: classes12.dex */
public class C29161b {

    /* renamed from: a */
    public static final AbstractC31649c.a f108286a = AbstractC31649c.a.m94031a(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);

    /* renamed from: b */
    public static final AbstractC31649c.a f108287b = AbstractC31649c.a.m94031a("fc", "sc", "sw", "t");

    /* renamed from: a */
    public static C7790k m86818a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        abstractC31649c.mo94023c();
        C7790k c7790kM86819b = null;
        while (abstractC31649c.hasNext()) {
            if (abstractC31649c.mo94028l(f108286a) != 0) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                c7790kM86819b = m86819b(abstractC31649c, c8619h);
            }
        }
        abstractC31649c.mo94025e();
        return c7790kM86819b == null ? new C7790k(null, null, null, null) : c7790kM86819b;
    }

    /* renamed from: b */
    public static C7790k m86819b(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        abstractC31649c.mo94023c();
        C7780a c7780aM86831c = null;
        C7780a c7780aM86831c2 = null;
        C7781b c7781bM86833e = null;
        C7781b c7781bM86833e2 = null;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108287b);
            if (iMo94028l == 0) {
                c7780aM86831c = C29165d.m86831c(abstractC31649c, c8619h);
            } else if (iMo94028l == 1) {
                c7780aM86831c2 = C29165d.m86831c(abstractC31649c, c8619h);
            } else if (iMo94028l == 2) {
                c7781bM86833e = C29165d.m86833e(abstractC31649c, c8619h);
            } else if (iMo94028l != 3) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                c7781bM86833e2 = C29165d.m86833e(abstractC31649c, c8619h);
            }
        }
        abstractC31649c.mo94025e();
        return new C7790k(c7780aM86831c, c7780aM86831c2, c7781bM86833e, c7781bM86833e2);
    }
}
