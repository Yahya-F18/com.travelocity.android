package ga;

import android.graphics.PointF;
import ca.C7781b;
import ca.C7785f;
import ca.InterfaceC7792m;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import p174da.C21399k;
import p284ha.AbstractC31649c;

/* compiled from: RectangleShapeParser.java */
/* renamed from: ga.d0 */
/* loaded from: classes12.dex */
public class C29166d0 {

    /* renamed from: a */
    public static final AbstractC31649c.a f108292a = AbstractC31649c.a.m94031a("nm", "p", "s", "r", "hd");

    /* renamed from: a */
    public static C21399k m86840a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        String strNextString = null;
        InterfaceC7792m<PointF, PointF> interfaceC7792mM86815b = null;
        C7785f c7785fM86837i = null;
        C7781b c7781bM86833e = null;
        boolean zNextBoolean = false;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108292a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                interfaceC7792mM86815b = C29159a.m86815b(abstractC31649c, c8619h);
            } else if (iMo94028l == 2) {
                c7785fM86837i = C29165d.m86837i(abstractC31649c, c8619h);
            } else if (iMo94028l == 3) {
                c7781bM86833e = C29165d.m86833e(abstractC31649c, c8619h);
            } else if (iMo94028l != 4) {
                abstractC31649c.skipValue();
            } else {
                zNextBoolean = abstractC31649c.nextBoolean();
            }
        }
        return new C21399k(strNextString, interfaceC7792mM86815b, c7785fM86837i, c7781bM86833e, zNextBoolean);
    }
}
