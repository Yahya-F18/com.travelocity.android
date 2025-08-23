package ga;

import java.io.IOException;
import p174da.C21397i;
import p284ha.AbstractC31649c;

/* compiled from: MergePathsParser.java */
/* renamed from: ga.y */
/* loaded from: classes12.dex */
public class C29197y {

    /* renamed from: a */
    public static final AbstractC31649c.a f108349a = AbstractC31649c.a.m94031a("nm", "mm", "hd");

    /* renamed from: a */
    public static C21397i m86900a(AbstractC31649c abstractC31649c) throws IOException {
        String strNextString = null;
        boolean zNextBoolean = false;
        C21397i.a aVarM62818b = null;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108349a);
            if (iMo94028l == 0) {
                strNextString = abstractC31649c.nextString();
            } else if (iMo94028l == 1) {
                aVarM62818b = C21397i.a.m62818b(abstractC31649c.nextInt());
            } else if (iMo94028l != 2) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                zNextBoolean = abstractC31649c.nextBoolean();
            }
        }
        return new C21397i(strNextString, aVarM62818b, zNextBoolean);
    }
}
