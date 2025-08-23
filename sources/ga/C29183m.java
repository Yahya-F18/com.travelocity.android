package ga;

import ba.C6261d;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import java.util.ArrayList;
import p174da.C21404p;
import p284ha.AbstractC31649c;

/* compiled from: FontCharacterParser.java */
/* renamed from: ga.m */
/* loaded from: classes12.dex */
public class C29183m {

    /* renamed from: a */
    public static final AbstractC31649c.a f108323a = AbstractC31649c.a.m94031a("ch", "size", "w", "style", "fFamily", "data");

    /* renamed from: b */
    public static final AbstractC31649c.a f108324b = AbstractC31649c.a.m94031a("shapes");

    /* renamed from: a */
    public static C6261d m86863a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        ArrayList arrayList = new ArrayList();
        abstractC31649c.mo94023c();
        double dNextDouble = 0.0d;
        String strNextString = null;
        String strNextString2 = null;
        char cCharAt = 0;
        double dNextDouble2 = 0.0d;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108323a);
            if (iMo94028l == 0) {
                cCharAt = abstractC31649c.nextString().charAt(0);
            } else if (iMo94028l == 1) {
                dNextDouble2 = abstractC31649c.nextDouble();
            } else if (iMo94028l == 2) {
                dNextDouble = abstractC31649c.nextDouble();
            } else if (iMo94028l == 3) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 4) {
                strNextString2 = abstractC31649c.nextString();
            } else if (iMo94028l != 5) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                abstractC31649c.mo94023c();
                while (abstractC31649c.hasNext()) {
                    if (abstractC31649c.mo94028l(f108324b) != 0) {
                        abstractC31649c.mo94029m();
                        abstractC31649c.skipValue();
                    } else {
                        abstractC31649c.mo94022b();
                        while (abstractC31649c.hasNext()) {
                            arrayList.add((C21404p) C29173h.m86848a(abstractC31649c, c8619h));
                        }
                        abstractC31649c.mo94024d();
                    }
                }
                abstractC31649c.mo94025e();
            }
        }
        abstractC31649c.mo94025e();
        return new C6261d(arrayList, cCharAt, dNextDouble2, dNextDouble, strNextString, strNextString2);
    }
}
