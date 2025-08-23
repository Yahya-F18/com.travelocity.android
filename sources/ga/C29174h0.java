package ga;

import android.graphics.PointF;
import ba.C6258a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p174da.C21402n;
import p284ha.AbstractC31649c;
import p315ia.C33943g;

/* compiled from: ShapeDataParser.java */
/* renamed from: ga.h0 */
/* loaded from: classes12.dex */
public class C29174h0 implements InterfaceC29186n0<C21402n> {

    /* renamed from: a */
    public static final C29174h0 f108301a = new C29174h0();

    /* renamed from: b */
    public static final AbstractC31649c.a f108302b = AbstractC31649c.a.m94031a(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, Defaults.ABLY_VERSION_PARAM, "i", "o");

    @Override // ga.InterfaceC29186n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C21402n mo86816a(AbstractC31649c abstractC31649c, float f14) throws IOException {
        if (abstractC31649c.mo94026g() == AbstractC31649c.b.BEGIN_ARRAY) {
            abstractC31649c.mo94022b();
        }
        abstractC31649c.mo94023c();
        List<PointF> listM86879f = null;
        List<PointF> listM86879f2 = null;
        List<PointF> listM86879f3 = null;
        boolean zNextBoolean = false;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108302b);
            if (iMo94028l == 0) {
                zNextBoolean = abstractC31649c.nextBoolean();
            } else if (iMo94028l == 1) {
                listM86879f = C29191s.m86879f(abstractC31649c, f14);
            } else if (iMo94028l == 2) {
                listM86879f2 = C29191s.m86879f(abstractC31649c, f14);
            } else if (iMo94028l != 3) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                listM86879f3 = C29191s.m86879f(abstractC31649c, f14);
            }
        }
        abstractC31649c.mo94025e();
        if (abstractC31649c.mo94026g() == AbstractC31649c.b.END_ARRAY) {
            abstractC31649c.mo94024d();
        }
        if (listM86879f == null || listM86879f2 == null || listM86879f3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM86879f.isEmpty()) {
            return new C21402n(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listM86879f.size();
        PointF pointF = listM86879f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i14 = 1; i14 < size; i14++) {
            PointF pointF2 = listM86879f.get(i14);
            int i15 = i14 - 1;
            arrayList.add(new C6258a(C33943g.m100993a(listM86879f.get(i15), listM86879f3.get(i15)), C33943g.m100993a(pointF2, listM86879f2.get(i14)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listM86879f.get(0);
            int i16 = size - 1;
            arrayList.add(new C6258a(C33943g.m100993a(listM86879f.get(i16), listM86879f3.get(i16)), C33943g.m100993a(pointF3, listM86879f2.get(0)), pointF3));
        }
        return new C21402n(pointF, zNextBoolean, arrayList);
    }
}
