package ga;

import android.graphics.PointF;
import ca.C7781b;
import ca.C7784e;
import ca.C7788i;
import ca.InterfaceC7792m;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import java.util.ArrayList;
import p284ha.AbstractC31649c;
import p315ia.C33944h;
import p341ja.C36308a;

/* compiled from: AnimatablePathValueParser.java */
/* renamed from: ga.a */
/* loaded from: classes12.dex */
public class C29159a {

    /* renamed from: a */
    public static final AbstractC31649c.a f108284a = AbstractC31649c.a.m94031a("k", "x", "y");

    /* renamed from: a */
    public static C7784e m86814a(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (abstractC31649c.mo94026g() == AbstractC31649c.b.BEGIN_ARRAY) {
            abstractC31649c.mo94022b();
            while (abstractC31649c.hasNext()) {
                arrayList.add(C29198z.m86901a(abstractC31649c, c8619h));
            }
            abstractC31649c.mo94024d();
            C29193u.m86890b(arrayList);
        } else {
            arrayList.add(new C36308a(C29191s.m86878e(abstractC31649c, C33944h.m101008e())));
        }
        return new C7784e(arrayList);
    }

    /* renamed from: b */
    public static InterfaceC7792m<PointF, PointF> m86815b(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        abstractC31649c.mo94023c();
        C7784e c7784eM86814a = null;
        C7781b c7781bM86833e = null;
        boolean z14 = false;
        C7781b c7781bM86833e2 = null;
        while (abstractC31649c.mo94026g() != AbstractC31649c.b.END_OBJECT) {
            int iMo94028l = abstractC31649c.mo94028l(f108284a);
            if (iMo94028l == 0) {
                c7784eM86814a = m86814a(abstractC31649c, c8619h);
            } else if (iMo94028l != 1) {
                if (iMo94028l != 2) {
                    abstractC31649c.mo94029m();
                    abstractC31649c.skipValue();
                } else if (abstractC31649c.mo94026g() == AbstractC31649c.b.STRING) {
                    abstractC31649c.skipValue();
                    z14 = true;
                } else {
                    c7781bM86833e = C29165d.m86833e(abstractC31649c, c8619h);
                }
            } else if (abstractC31649c.mo94026g() == AbstractC31649c.b.STRING) {
                abstractC31649c.skipValue();
                z14 = true;
            } else {
                c7781bM86833e2 = C29165d.m86833e(abstractC31649c, c8619h);
            }
        }
        abstractC31649c.mo94025e();
        if (z14) {
            c8619h.m34847a("Lottie doesn't support expressions.");
        }
        return c7784eM86814a != null ? c7784eM86814a : new C7788i(c7781bM86833e2, c7781bM86833e);
    }
}
