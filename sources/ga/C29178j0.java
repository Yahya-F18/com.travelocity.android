package ga;

import com.airbnb.lottie.C8619h;
import java.io.IOException;
import java.util.ArrayList;
import p174da.C21404p;
import p174da.InterfaceC21391c;
import p284ha.AbstractC31649c;

/* compiled from: ShapeGroupParser.java */
/* renamed from: ga.j0 */
/* loaded from: classes12.dex */
public class C29178j0 {

    /* renamed from: a */
    public static final AbstractC31649c.a f108311a = AbstractC31649c.a.m94031a("nm", "hd", "it");

    /* renamed from: a */
    public static C21404p m86857a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        boolean zNextBoolean = false;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108311a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                zNextBoolean = abstractC31649c.nextBoolean();
            } else if (iMo94028l != 2) {
                abstractC31649c.skipValue();
            } else {
                abstractC31649c.mo94022b();
                while (abstractC31649c.hasNext()) {
                    InterfaceC21391c interfaceC21391cM86848a = C29173h.m86848a(abstractC31649c, c8619h);
                    if (interfaceC21391cM86848a != null) {
                        arrayList.add(interfaceC21391cM86848a);
                    }
                }
                abstractC31649c.mo94024d();
            }
        }
        return new C21404p(strNextString, arrayList, zNextBoolean);
    }
}
