package p03;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import x03.C81294g;
import x03.C81300h0;
import x03.C81320l0;
import x03.C81376w1;

/* compiled from: SessionActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lp03/a2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__session", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.a2 */
/* loaded from: classes3.dex */
public final class C59153a2 {

    /* renamed from: a */
    @NotNull
    public static final C59153a2 f235225a = new C59153a2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __session;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("name", C46503v.m146498b(companion.m257161a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("value", C46503v.m146498b(companion.m257161a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("domain", C46503v.m146498b(companion.m257161a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("expires", companion.m257161a()).m146484c();
        C81300h0.Companion companion2 = C81300h0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("httpOnly", C46503v.m146498b(companion2.m257083a())).m146484c(), new C46499t.a("maxAge", C46503v.m146498b(companion.m257161a())).m146484c(), new C46499t.a("path", C46503v.m146498b(companion.m257161a())).m146484c(), new C46499t.a("secure", C46503v.m146498b(companion2.m257083a())).m146484c());
        __session = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C59170f.f235285a.m185138a()).m146494a());
        __analytics = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("session", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C81376w1.INSTANCE.m257319a())))).m146486e(listM123530q).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m257161a()).m146484c(), new C46499t.a("analytics", C46503v.m146498b(C81294g.INSTANCE.m257063a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185121a() {
        return __root;
    }
}
