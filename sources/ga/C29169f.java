package ga;

import android.graphics.PointF;
import ca.C7785f;
import ca.InterfaceC7792m;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import p174da.C21390b;
import p284ha.AbstractC31649c;

/* compiled from: CircleShapeParser.java */
/* renamed from: ga.f */
/* loaded from: classes12.dex */
public class C29169f {

    /* renamed from: a */
    public static final AbstractC31649c.a f108296a = AbstractC31649c.a.m94031a("nm", "p", "s", "hd", "d");

    /* renamed from: a */
    public static C21390b m86844a(AbstractC31649c abstractC31649c, C8619h c8619h, int i14) throws IOException {
        boolean z14 = i14 == 3;
        boolean zNextBoolean = false;
        String strNextString = null;
        InterfaceC7792m<PointF, PointF> interfaceC7792mM86815b = null;
        C7785f c7785fM86837i = null;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108296a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                interfaceC7792mM86815b = C29159a.m86815b(abstractC31649c, c8619h);
            } else if (iMo94028l == 2) {
                c7785fM86837i = C29165d.m86837i(abstractC31649c, c8619h);
            } else if (iMo94028l == 3) {
                zNextBoolean = abstractC31649c.nextBoolean();
            } else if (iMo94028l != 4) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                z14 = abstractC31649c.nextInt() == 3;
            }
        }
        return new C21390b(strNextString, interfaceC7792mM86815b, c7785fM86837i, z14, zNextBoolean);
    }
}
