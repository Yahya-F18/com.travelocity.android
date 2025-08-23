package ga;

import android.graphics.Path;
import ca.C7780a;
import ca.C7783d;
import com.airbnb.lottie.C8619h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.Collections;
import p174da.C21403o;
import p284ha.AbstractC31649c;
import p341ja.C36308a;

/* compiled from: ShapeFillParser.java */
/* renamed from: ga.i0 */
/* loaded from: classes12.dex */
public class C29176i0 {

    /* renamed from: a */
    public static final AbstractC31649c.a f108305a = AbstractC31649c.a.m94031a("nm", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "o", "fillEnabled", "r", "hd");

    /* renamed from: a */
    public static C21403o m86851a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        C7783d c7783d = null;
        String strNextString = null;
        C7780a c7780aM86831c = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        int iNextInt = 1;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108305a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                c7780aM86831c = C29165d.m86831c(abstractC31649c, c8619h);
            } else if (iMo94028l == 2) {
                c7783d = C29165d.m86836h(abstractC31649c, c8619h);
            } else if (iMo94028l == 3) {
                zNextBoolean = abstractC31649c.nextBoolean();
            } else if (iMo94028l == 4) {
                iNextInt = abstractC31649c.nextInt();
            } else if (iMo94028l != 5) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                zNextBoolean2 = abstractC31649c.nextBoolean();
            }
        }
        if (c7783d == null) {
            c7783d = new C7783d(Collections.singletonList(new C36308a(100)));
        }
        return new C21403o(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c7780aM86831c, c7783d, zNextBoolean2);
    }
}
