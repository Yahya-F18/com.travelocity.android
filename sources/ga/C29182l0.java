package ga;

import ca.C7780a;
import ca.C7781b;
import ca.C7783d;
import com.airbnb.lottie.C8619h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p174da.C21406r;
import p284ha.AbstractC31649c;
import p341ja.C36308a;

/* compiled from: ShapeStrokeParser.java */
/* renamed from: ga.l0 */
/* loaded from: classes12.dex */
public class C29182l0 {

    /* renamed from: a */
    public static final AbstractC31649c.a f108321a = AbstractC31649c.a.m94031a("nm", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "w", "o", "lc", "lj", "ml", "hd", "d");

    /* renamed from: b */
    public static final AbstractC31649c.a f108322b = AbstractC31649c.a.m94031a("n", Defaults.ABLY_VERSION_PARAM);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [ca.b] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* renamed from: a */
    public static C21406r m86862a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        ?? M86833e;
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        C7781b c7781b = null;
        C7780a c7780aM86831c = null;
        C7781b c7781bM86833e = null;
        C21406r.b bVar = null;
        C21406r.c cVar = null;
        String str = null;
        float fNextDouble = 0.0f;
        boolean zNextBoolean = false;
        C7783d c7783d = null;
        while (abstractC31649c.hasNext()) {
            switch (abstractC31649c.mo94028l(f108321a)) {
                case 0:
                    strNextString = abstractC31649c.nextString();
                    break;
                case 1:
                    c7780aM86831c = C29165d.m86831c(abstractC31649c, c8619h);
                    break;
                case 2:
                    c7781bM86833e = C29165d.m86833e(abstractC31649c, c8619h);
                    break;
                case 3:
                    c7783d = C29165d.m86836h(abstractC31649c, c8619h);
                    break;
                case 4:
                    bVar = C21406r.b.values()[abstractC31649c.nextInt() - 1];
                    break;
                case 5:
                    cVar = C21406r.c.values()[abstractC31649c.nextInt() - 1];
                    break;
                case 6:
                    fNextDouble = (float) abstractC31649c.nextDouble();
                    break;
                case 7:
                    zNextBoolean = abstractC31649c.nextBoolean();
                    break;
                case 8:
                    abstractC31649c.mo94022b();
                    while (abstractC31649c.hasNext()) {
                        abstractC31649c.mo94023c();
                        String strNextString2 = str;
                        M86833e = strNextString2;
                        while (abstractC31649c.hasNext()) {
                            int iMo94028l = abstractC31649c.mo94028l(f108322b);
                            if (iMo94028l == 0) {
                                strNextString2 = abstractC31649c.nextString();
                            } else if (iMo94028l != 1) {
                                abstractC31649c.mo94029m();
                                abstractC31649c.skipValue();
                            } else {
                                M86833e = C29165d.m86833e(abstractC31649c, c8619h);
                            }
                            M86833e = M86833e;
                        }
                        abstractC31649c.mo94025e();
                        strNextString2.getClass();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                c8619h.m34868v(true);
                                arrayList.add(M86833e);
                                break;
                            case "o":
                                c7781b = M86833e;
                                break;
                        }
                        str = null;
                    }
                    abstractC31649c.mo94024d();
                    if (arrayList.size() == 1) {
                        arrayList.add((C7781b) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    abstractC31649c.skipValue();
                    continue;
            }
            str = null;
        }
        if (c7783d == null) {
            c7783d = new C7783d(Collections.singletonList(new C36308a(100)));
        }
        return new C21406r(strNextString, c7781b, arrayList, c7780aM86831c, c7783d, c7781bM86833e, bVar, cVar, fNextDouble, zNextBoolean);
    }
}
