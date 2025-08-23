package p750xr;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import md0.l81;
import md0.qr4;
import md0.yz0;
import mq.C52920b0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsPhraseLinkNodeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lxr/s1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__displayAnalytics", "d", "__scrollAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.s1 */
/* loaded from: classes14.dex */
public final class C83686s1 {

    /* renamed from: a */
    @NotNull
    public static final C83686s1 f345169a = new C83686s1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __scrollAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f345174f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics"));
        C52920b0 c52920b0 = C52920b0.f212046a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52920b0.m166405a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __displayAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __scrollAnalytics = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        yz0.Companion companion2 = yz0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("analytics", C46503v.m146498b(companion2.m163129a())).m146486e(listM123530q).m146484c(), new C46499t.a("displayAnalytics", companion2.m163129a()).m146486e(listM123530q2).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion.m149368a()).m146484c(), new C46499t.a("link", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c(), new C46499t.a("scrollAnalytics", companion2.m163129a()).m146486e(listM123530q3).m146484c(), new C46499t.a("styles", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(l81.INSTANCE.m153152a())))).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        f345174f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263624a() {
        return __root;
    }
}
