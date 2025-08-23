package p651ur;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.h61;
import md0.l61;
import md0.yz0;
import md0.zq0;
import mq.C52920b0;
import mq.C53005x0;
import org.jetbrains.annotations.NotNull;
import p750xr.C83654k1;
import p750xr.C83679q2;

/* compiled from: LoadedListingResultFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lur/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onViewedAnalyticsList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__bestSortDisplayedAnalytics", "d", "__flightsListingsAnalytics", "e", "__listings", PhoneLaunchActivity.TAG, "__toasts", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ur.b */
/* loaded from: classes14.dex */
public final class C76248b {

    /* renamed from: a */
    @NotNull
    public static final C76248b f309305a = new C76248b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalyticsList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bestSortDisplayedAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsListingsAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listings;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toasts;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f309312h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics"));
        C52920b0 c52920b0 = C52920b0.f212046a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52920b0.m166405a()).m146494a());
        __onViewedAnalyticsList = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __bestSortDisplayedAnalytics = listM123530q2;
        yz0.Companion companion2 = yz0.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("onViewedAnalyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163129a())))).m146486e(listM123530q).m146484c(), new C46499t.a("bestSortDisplayedAnalytics", companion2.m163129a()).m146486e(listM123530q2).m146484c());
        __flightsListingsAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsStandardOffer", C41062e.m123518e("FlightsStandardOffer")).m146496c(C83679q2.f345115a.m263617a()).m146494a(), new C46501u.a("FlightsListingMessagingCard", C41062e.m123518e("FlightsListingMessagingCard")).m146496c(C83654k1.f344988a.m263592a()).m146494a(), new C46501u.a("FlightsHeaderListing", C41062e.m123518e("FlightsHeaderListing")).m146496c(C53005x0.f212489a.m166490a()).m146494a());
        __listings = listM123530q4;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __toasts = listM123518e;
        __root = C41063f.m123530q(new C46499t.a("accessibilityMessage", companion.m149368a()).m146484c(), new C46499t.a("flightsListingsAnalytics", C46503v.m146498b(l61.INSTANCE.m153121a())).m146486e(listM123530q3).m146484c(), new C46499t.a("listings", C46503v.m146497a(C46503v.m146498b(h61.INSTANCE.m150924a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("toasts", C46503v.m146497a(C46503v.m146498b(zq0.INSTANCE.m163532a()))).m146486e(listM123518e).m146484c());
        f309312h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238860a() {
        return __root;
    }
}
