package o10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.e83;
import md0.ef1;
import md0.f83;
import md0.yq4;
import org.jetbrains.annotations.NotNull;
import p405le.C43654i0;
import r10.C63552n;

/* compiled from: SearchLocationContentFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lo10/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__categories", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clearInput", "d", "__analytics", "e", "__close", PhoneLaunchActivity.TAG, "__currentLocation", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o10.e */
/* loaded from: classes15.dex */
public final class C56814e {

    /* renamed from: a */
    @NotNull
    public static final C56814e f225030a = new C56814e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __categories;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clearInput;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __close;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __currentLocation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(PlaceTypes.ADDRESS, companion.m149368a()).m146484c(), new C46499t.a(PlaceTypes.AIRPORT, companion.m149368a()).m146484c(), new C46499t.a("alternate", companion.m149368a()).m146484c(), new C46499t.a("attraction", companion.m149368a()).m146484c(), new C46499t.a("city", companion.m149368a()).m146484c(), new C46499t.a("history", companion.m149368a()).m146484c(), new C46499t.a(Constants.PRODUCT_HOTEL, companion.m149368a()).m146484c(), new C46499t.a("metroStation", companion.m149368a()).m146484c(), new C46499t.a("nearby", companion.m149368a()).m146484c(), new C46499t.a("popular", companion.m149368a()).m146484c(), new C46499t.a("trainStation", companion.m149368a()).m146484c(), new C46499t.a("trending", companion.m149368a()).m146484c(), new C46499t.a("trendingSearch", companion.m149368a()).m146484c());
        __categories = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIPrimaryFloatingActionButton", C41062e.m123518e("UIPrimaryFloatingActionButton")).m146496c(C43654i0.f174793a.m137090a()).m146494a());
        __clearInput = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C63552n.f253475a.m197902a()).m146494a());
        __analytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q3).m146484c(), new C46499t.a("egdsElementId", companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __close = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("disabledAccessibility", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("disabledText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("locationText", C46503v.m146498b(companion.m149368a())).m146484c());
        __currentLocation = listM123530q5;
        C46499t c46499tM146484c = new C46499t.a(Constants.DEEPLINK_CATEGORIES_KEY, e83.INSTANCE.m149280a()).m146486e(listM123530q).m146484c();
        yq4.Companion companion2 = yq4.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("clearInput", C46503v.m146498b(companion2.m162964a())).m146486e(listM123530q2).m146484c(), new C46499t.a("close", C46503v.m146498b(companion2.m162964a())).m146486e(listM123530q4).m146484c(), new C46499t.a("currentLocation", f83.INSTANCE.m149837a()).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m177189a() {
        return __root;
    }
}
