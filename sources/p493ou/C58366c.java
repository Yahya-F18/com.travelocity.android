package p493ou;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50317rn;
import md0.ef1;
import md0.jt1;
import md0.lr1;
import md0.yr1;
import md0.zq1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechBookingResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lou/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__bookingDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onInsurtechBookingError", "d", "__errors", "e", "__onInsurtechAnalyticsData", PhoneLaunchActivity.TAG, "__analytics", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ou.c */
/* loaded from: classes15.dex */
public final class C58366c {

    /* renamed from: a */
    @NotNull
    public static final C58366c f232226a = new C58366c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onInsurtechBookingError;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errors;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onInsurtechAnalyticsData;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f232233h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("tripId", companion.m149368a()).m146484c());
        __bookingDetails = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c(), new C46499t.a("type", yr1.INSTANCE.m162973a()).m146484c());
        __onInsurtechBookingError = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechBookingError", C41062e.m123518e("InsurtechBookingError")).m146496c(listM123530q).m146494a());
        __errors = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechClickstreamAnalytics", C41062e.m123518e("InsurtechClickstreamAnalytics")).m146496c(C58368e.f232236a.m182636a()).m146494a());
        __onInsurtechAnalyticsData = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechAnalyticsData", C41062e.m123518e("InsurtechClickstreamAnalytics")).m146496c(listM123530q3).m146494a());
        __analytics = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("bookingDetails", C50317rn.INSTANCE.m156865a()).m146486e(listM123518e).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c(), new C46499t.a("status", jt1.INSTANCE.m152333a()).m146484c(), new C46499t.a("errors", C46503v.m146497a(C46503v.m146498b(lr1.INSTANCE.m153424a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("analytics", zq1.INSTANCE.m163534a()).m146486e(listM123530q4).m146484c());
        f232233h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m182634a() {
        return __root;
    }
}
