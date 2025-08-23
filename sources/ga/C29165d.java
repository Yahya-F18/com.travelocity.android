package ga;

import ca.C7780a;
import ca.C7781b;
import ca.C7782c;
import ca.C7783d;
import ca.C7785f;
import ca.C7786g;
import ca.C7787h;
import ca.C7789j;
import com.airbnb.lottie.C8619h;
import java.io.IOException;
import java.util.List;
import p284ha.AbstractC31649c;
import p315ia.C33944h;
import p341ja.C36308a;

/* compiled from: AnimatableValueParser.java */
/* renamed from: ga.d */
/* loaded from: classes12.dex */
public class C29165d {
    /* renamed from: a */
    public static <T> List<C36308a<T>> m86829a(AbstractC31649c abstractC31649c, float f14, C8619h c8619h, InterfaceC29186n0<T> interfaceC29186n0) throws IOException {
        return C29193u.m86889a(abstractC31649c, c8619h, f14, interfaceC29186n0, false);
    }

    /* renamed from: b */
    public static <T> List<C36308a<T>> m86830b(AbstractC31649c abstractC31649c, C8619h c8619h, InterfaceC29186n0<T> interfaceC29186n0) throws IOException {
        return C29193u.m86889a(abstractC31649c, c8619h, 1.0f, interfaceC29186n0, false);
    }

    /* renamed from: c */
    public static C7780a m86831c(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        return new C7780a(m86830b(abstractC31649c, c8619h, C29171g.f108298a));
    }

    /* renamed from: d */
    public static C7789j m86832d(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        return new C7789j(m86829a(abstractC31649c, C33944h.m101008e(), c8619h, C29175i.f108303a));
    }

    /* renamed from: e */
    public static C7781b m86833e(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        return m86834f(abstractC31649c, c8619h, true);
    }

    /* renamed from: f */
    public static C7781b m86834f(AbstractC31649c abstractC31649c, C8619h c8619h, boolean z14) throws IOException {
        return new C7781b(m86829a(abstractC31649c, z14 ? C33944h.m101008e() : 1.0f, c8619h, C29181l.f108320a));
    }

    /* renamed from: g */
    public static C7782c m86835g(AbstractC31649c abstractC31649c, C8619h c8619h, int i14) throws IOException {
        return new C7782c(m86830b(abstractC31649c, c8619h, new C29187o(i14)));
    }

    /* renamed from: h */
    public static C7783d m86836h(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        return new C7783d(m86830b(abstractC31649c, c8619h, C29190r.f108333a));
    }

    /* renamed from: i */
    public static C7785f m86837i(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        return new C7785f(C29193u.m86889a(abstractC31649c, c8619h, C33944h.m101008e(), C29162b0.f108288a, true));
    }

    /* renamed from: j */
    public static C7786g m86838j(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        return new C7786g(m86830b(abstractC31649c, c8619h, C29172g0.f108299a));
    }

    /* renamed from: k */
    public static C7787h m86839k(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        return new C7787h(m86829a(abstractC31649c, C33944h.m101008e(), c8619h, C29174h0.f108301a));
    }
}
