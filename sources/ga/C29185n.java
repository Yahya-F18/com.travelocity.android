package ga;

import ba.C6260c;
import java.io.IOException;
import p284ha.AbstractC31649c;

/* compiled from: FontParser.java */
/* renamed from: ga.n */
/* loaded from: classes12.dex */
public class C29185n {

    /* renamed from: a */
    public static final AbstractC31649c.a f108326a = AbstractC31649c.a.m94031a("fFamily", "fName", "fStyle", "ascent");

    /* renamed from: a */
    public static C6260c m86865a(AbstractC31649c abstractC31649c) throws IOException {
        abstractC31649c.mo94023c();
        String strNextString = null;
        String strNextString2 = null;
        float fNextDouble = 0.0f;
        String strNextString3 = null;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108326a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                strNextString3 = abstractC31649c.nextString();
            } else if (iMo94028l == 2) {
                strNextString2 = abstractC31649c.nextString();
            } else if (iMo94028l != 3) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                fNextDouble = (float) abstractC31649c.nextDouble();
            }
        }
        abstractC31649c.mo94025e();
        return new C6260c(strNextString, strNextString3, strNextString2, fNextDouble);
    }
}
