package mq;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.h31;
import md0.lz0;
import md0.yz0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChangeFlightDialogSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lmq/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__displayedAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__actions", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.b */
/* loaded from: classes14.dex */
public final class C52919b {

    /* renamed from: a */
    @NotNull
    public static final C52919b f212041a = new C52919b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayedAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f212045e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(C52920b0.f212046a.m166405a()).m146494a());
        __displayedAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(C53007y.f212499a.m166492a()).m146494a());
        __actions = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c(), new C46499t.a(DialogElement.JSON_PROPERTY_ANIMATION, C46503v.m146498b(h31.INSTANCE.m150877a())).m146484c(), new C46499t.a("displayedAnalytics", yz0.INSTANCE.m163129a()).m146486e(listM123530q).m146484c(), new C46499t.a("actions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(lz0.INSTANCE.m153558a())))).m146486e(listM123530q2).m146484c());
        f212045e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166404a() {
        return __root;
    }
}
