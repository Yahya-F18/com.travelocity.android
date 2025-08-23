package ga;

import com.airbnb.lottie.C8619h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p284ha.AbstractC31649c;
import p341ja.C36308a;
import p769y9.C85101i;

/* compiled from: KeyframesParser.java */
/* renamed from: ga.u */
/* loaded from: classes12.dex */
public class C29193u {

    /* renamed from: a */
    public static AbstractC31649c.a f108340a = AbstractC31649c.a.m94031a("k");

    /* renamed from: a */
    public static <T> List<C36308a<T>> m86889a(AbstractC31649c abstractC31649c, C8619h c8619h, float f14, InterfaceC29186n0<T> interfaceC29186n0, boolean z14) throws IOException {
        AbstractC31649c abstractC31649c2;
        C8619h c8619h2;
        float f15;
        InterfaceC29186n0<T> interfaceC29186n02;
        boolean z15;
        ArrayList arrayList = new ArrayList();
        if (abstractC31649c.mo94026g() == AbstractC31649c.b.STRING) {
            c8619h.m34847a("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC31649c.mo94023c();
        while (abstractC31649c.hasNext()) {
            if (abstractC31649c.mo94028l(f108340a) != 0) {
                abstractC31649c.skipValue();
            } else if (abstractC31649c.mo94026g() == AbstractC31649c.b.BEGIN_ARRAY) {
                abstractC31649c.mo94022b();
                if (abstractC31649c.mo94026g() == AbstractC31649c.b.NUMBER) {
                    AbstractC31649c abstractC31649c3 = abstractC31649c;
                    C8619h c8619h3 = c8619h;
                    float f16 = f14;
                    InterfaceC29186n0<T> interfaceC29186n03 = interfaceC29186n0;
                    boolean z16 = z14;
                    C36308a c36308aM86883c = C29192t.m86883c(abstractC31649c3, c8619h3, f16, interfaceC29186n03, false, z16);
                    abstractC31649c2 = abstractC31649c3;
                    c8619h2 = c8619h3;
                    f15 = f16;
                    interfaceC29186n02 = interfaceC29186n03;
                    z15 = z16;
                    arrayList.add(c36308aM86883c);
                } else {
                    abstractC31649c2 = abstractC31649c;
                    c8619h2 = c8619h;
                    f15 = f14;
                    interfaceC29186n02 = interfaceC29186n0;
                    z15 = z14;
                    while (abstractC31649c2.hasNext()) {
                        arrayList.add(C29192t.m86883c(abstractC31649c2, c8619h2, f15, interfaceC29186n02, true, z15));
                    }
                }
                abstractC31649c2.mo94024d();
                abstractC31649c = abstractC31649c2;
                c8619h = c8619h2;
                f14 = f15;
                interfaceC29186n0 = interfaceC29186n02;
                z14 = z15;
            } else {
                AbstractC31649c abstractC31649c4 = abstractC31649c;
                arrayList.add(C29192t.m86883c(abstractC31649c4, c8619h, f14, interfaceC29186n0, false, z14));
                abstractC31649c = abstractC31649c4;
            }
        }
        abstractC31649c.mo94025e();
        m86890b(arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public static <T> void m86890b(List<? extends C36308a<T>> list) {
        int i14;
        T t14;
        int size = list.size();
        int i15 = 0;
        while (true) {
            i14 = size - 1;
            if (i15 >= i14) {
                break;
            }
            C36308a<T> c36308a = list.get(i15);
            i15++;
            C36308a<T> c36308a2 = list.get(i15);
            c36308a.f139362h = Float.valueOf(c36308a2.f139361g);
            if (c36308a.f139357c == null && (t14 = c36308a2.f139356b) != null) {
                c36308a.f139357c = t14;
                if (c36308a instanceof C85101i) {
                    ((C85101i) c36308a).m267585j();
                }
            }
        }
        C36308a<T> c36308a3 = list.get(i14);
        if ((c36308a3.f139356b == null || c36308a3.f139357c == null) && list.size() > 1) {
            list.remove(c36308a3);
        }
    }
}
