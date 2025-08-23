package p750xr;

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
import md0.a10;
import md0.d31;
import md0.ef1;
import md0.f31;
import md0.j31;
import mq.C52954j2;
import mq.C52976p0;
import org.jetbrains.annotations.NotNull;
import p405le.C43672r0;

/* compiled from: FlightsDetailsAndFaresContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lxr/p0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__nestedDialogs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__priceMatchPromiseNestedDialogs", "d", "__sections", "e", "__displayAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.p0 */
/* loaded from: classes14.dex */
public final class C83673p0 {

    /* renamed from: a */
    @NotNull
    public static final C83673p0 f345079a = new C83673p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nestedDialogs;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceMatchPromiseNestedDialogs;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sections;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(C52976p0.f212316a.m166461a()).m146494a());
        __nestedDialogs = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(C52954j2.f212214a.m166439a()).m146494a());
        __priceMatchPromiseNestedDialogs = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailsAndFaresSection", C41063f.m123530q("FlightsFaresInformation", "FlightsHygieneAmenitiesSection", "FlightsJourneyDetailsInformation", "FlightsJourneyHeaderInformation", "FlightsJourneyWithDetails", "FlightsMessagingCard", "FlightsSustainabilityCard", "FlightsSustainabilityMessaging", "TextWrapper", "TextWrapperFlightsPhrase")).m146496c(C83685s0.f345167a.m263623a()).m146494a());
        __sections = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43672r0.f174872a.m137108a()).m146494a());
        __displayAnalytics = listM123530q4;
        C46499t c46499tM146484c = new C46499t.a("dialogId", C46503v.m146498b(j31.INSTANCE.m151938a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("dynamicDialogId", companion.m149368a()).m146484c();
        f31.Companion companion2 = f31.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("nestedDialogs", C46503v.m146497a(C46503v.m146498b(companion2.m149753a()))).m146486e(listM123530q).m146484c(), new C46499t.a("priceMatchPromiseNestedDialogs", C46503v.m146497a(C46503v.m146498b(companion2.m149753a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("sections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(d31.INSTANCE.m148661a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("displayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263611a() {
        return __root;
    }
}
