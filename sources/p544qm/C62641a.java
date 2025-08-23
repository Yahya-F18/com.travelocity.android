package p544qm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.EnumC50802u;
import md0.a10;
import md0.ef1;
import md0.f60;
import md0.tq4;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: CouponsAndCreditsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lqm/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__navLink", "d", "__couponsAndCredits", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qm.a */
/* loaded from: classes14.dex */
public final class C62641a {

    /* renamed from: a */
    @NotNull
    public static final C62641a f249457a = new C62641a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navLink;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __couponsAndCredits;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q).m146484c());
        __navLink = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("activeStatus", EnumC50802u.INSTANCE.m158865a()).m146484c(), new C46499t.a("navLink", tq4.INSTANCE.m158733a()).m146486e(listM123518e).m146484c());
        __couponsAndCredits = listM123530q2;
        __root = C41062e.m123518e(new C46499t.a("couponsAndCredits", C46503v.m146498b(f60.INSTANCE.m149805a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160622a2()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m194964a() {
        return __root;
    }
}
