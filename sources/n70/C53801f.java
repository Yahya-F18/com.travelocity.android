package n70;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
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
import md0.C47251cu;
import md0.b44;
import md0.c44;
import md0.dn4;
import md0.ef1;
import md0.mo0;
import md0.x34;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIBookingSummaryContentFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ln70/f;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__secondaries", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__additionalInformation", "d", "__bookingSummaryInformation", "e", "__bookedByInfo", PhoneLaunchActivity.TAG, "__actionCards", "g", "__bookingElements", "h", "__bookingSummaryCTAs", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n70.f */
/* loaded from: classes16.dex */
public final class C53801f {

    /* renamed from: a */
    @NotNull
    public static final C53801f f215664a = new C53801f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __additionalInformation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingSummaryInformation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookedByInfo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionCards;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingElements;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingSummaryCTAs;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: j */
    public static final int f215673j;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __secondaries = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __additionalInformation = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingSummaryInformation", C41062e.m123518e("BookingSummaryInformation")).m146496c(C53796a.f215642a.m168654a()).m146494a());
        __bookingSummaryInformation = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIBookedByInfo", C41062e.m123518e("TripsUIBookedByInfo")).m146496c(C53798c.f215650a.m168656a()).m146494a());
        __bookedByInfo = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIBookingSummaryActionCard", C41062e.m123518e("TripsUIBookingSummaryActionCard")).m146496c(C53799d.f215654a.m168657a()).m146494a());
        __actionCards = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUITravelDetail", C41062e.m123518e("TripsUITravelDetail")).m146496c(C53806k.f215698a.m168664a()).m146494a());
        __bookingElements = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIBookingSummaryCTA", C41062e.m123518e("TripsUIBookingSummaryCTA")).m146496c(C53800e.f215659a.m168658a()).m146494a());
        __bookingSummaryCTAs = listM123530q7;
        C46499t c46499tM146484c = new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c();
        mo0.Companion companion2 = mo0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("secondaries", C46503v.m146497a(C46503v.m146498b(companion2.m153949a()))).m146486e(listM123530q).m146484c(), new C46499t.a("additionalInformation", C46503v.m146497a(C46503v.m146498b(companion2.m153949a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("bookingSummaryInformation", C46503v.m146497a(C46503v.m146498b(C47251cu.INSTANCE.m148511a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("bookedByInfo", x34.INSTANCE.m162097a()).m146486e(listM123530q4).m146484c(), new C46499t.a("actionCards", C46503v.m146497a(C46503v.m146498b(b44.INSTANCE.m147642a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("bookingElements", C46503v.m146498b(dn4.INSTANCE.m148982a())).m146486e(listM123530q6).m146484c(), new C46499t.a("bookingSummaryCTAs", C46503v.m146497a(C46503v.m146498b(c44.INSTANCE.m148134a()))).m146486e(listM123530q7).m146484c());
        f215673j = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m168659a() {
        return __root;
    }
}
