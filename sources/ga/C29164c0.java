package ga;

import android.graphics.PointF;
import ca.C7781b;
import ca.InterfaceC7792m;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import p174da.C21398j;
import p284ha.AbstractC31649c;

/* compiled from: PolystarShapeParser.java */
/* renamed from: ga.c0 */
/* loaded from: classes12.dex */
public class C29164c0 {

    /* renamed from: a */
    public static final AbstractC31649c.a f108291a = AbstractC31649c.a.m94031a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    /* renamed from: a */
    public static C21398j m86828a(AbstractC31649c abstractC31649c, C8619h c8619h, int i14) throws IOException {
        boolean zNextBoolean = false;
        boolean z14 = i14 == 3;
        String strNextString = null;
        C21398j.a aVarM62831b = null;
        C7781b c7781bM86834f = null;
        InterfaceC7792m<PointF, PointF> interfaceC7792mM86815b = null;
        C7781b c7781bM86834f2 = null;
        C7781b c7781bM86833e = null;
        C7781b c7781bM86833e2 = null;
        C7781b c7781bM86834f3 = null;
        C7781b c7781bM86834f4 = null;
        while (abstractC31649c.hasNext()) {
            switch (abstractC31649c.mo94028l(f108291a)) {
                case 0:
                    strNextString = abstractC31649c.nextString();
                    break;
                case 1:
                    aVarM62831b = C21398j.a.m62831b(abstractC31649c.nextInt());
                    break;
                case 2:
                    c7781bM86834f = C29165d.m86834f(abstractC31649c, c8619h, false);
                    break;
                case 3:
                    interfaceC7792mM86815b = C29159a.m86815b(abstractC31649c, c8619h);
                    break;
                case 4:
                    c7781bM86834f2 = C29165d.m86834f(abstractC31649c, c8619h, false);
                    break;
                case 5:
                    c7781bM86833e2 = C29165d.m86833e(abstractC31649c, c8619h);
                    break;
                case 6:
                    c7781bM86834f4 = C29165d.m86834f(abstractC31649c, c8619h, false);
                    break;
                case 7:
                    c7781bM86833e = C29165d.m86833e(abstractC31649c, c8619h);
                    break;
                case 8:
                    c7781bM86834f3 = C29165d.m86834f(abstractC31649c, c8619h, false);
                    break;
                case 9:
                    zNextBoolean = abstractC31649c.nextBoolean();
                    break;
                case 10:
                    if (abstractC31649c.nextInt() != 3) {
                        z14 = false;
                        break;
                    } else {
                        z14 = true;
                        break;
                    }
                default:
                    abstractC31649c.mo94029m();
                    abstractC31649c.skipValue();
                    break;
            }
        }
        return new C21398j(strNextString, aVarM62831b, c7781bM86834f, interfaceC7792mM86815b, c7781bM86834f2, c7781bM86833e, c7781bM86833e2, c7781bM86834f3, c7781bM86834f4, zNextBoolean, z14);
    }
}
