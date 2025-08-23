package p215en;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.bf1;
import md0.ef1;
import md0.ff0;
import md0.vc2;
import md0.wc2;
import md0.wp0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BestTimeToGoMonthlyHistoricalForecastSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Len/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__monthsTabs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__monthlyHotelCards", "d", "__monthsForecast", "e", "__actions", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en.c */
/* loaded from: classes14.dex */
public final class C25182c {

    /* renamed from: a */
    @NotNull
    public static final C25182c f90601a = new C25182c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __monthsTabs;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __monthlyHotelCards;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __monthsForecast;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f90607g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MonthsForecastTab", C41062e.m123518e("MonthsForecastTab")).m146496c(C25179b.f90586a.m74848a()).m146494a());
        __monthsTabs = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationPriceInsightModule", C41062e.m123518e("DestinationPriceInsightModule")).m146496c(C25185d.f90613a.m74854a()).m146494a());
        __monthlyHotelCards = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, new C46499t.a("overallMaxTemperature", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("overallMinTemperature", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("monthsTabs", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(vc2.INSTANCE.m161108a())))).m146486e(listM123530q).m146484c(), new C46499t.a("monthlyHotelCards", C46503v.m146497a(C46503v.m146498b(ff0.INSTANCE.m149949a()))).m146486e(listM123530q2).m146484c());
        __monthsForecast = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C25176a.f90562a.m74845a()).m146494a());
        __actions = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("monthsForecast", C46503v.m146498b(wc2.INSTANCE.m161674a())).m146486e(listM123530q3).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("actions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wp0.INSTANCE.m161845a())))).m146486e(listM123530q4).m146484c());
        f90607g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m74851a() {
        return __root;
    }
}
