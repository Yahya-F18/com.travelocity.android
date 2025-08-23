package p323ip;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.c51;
import md0.e61;
import md0.ef1;
import md0.ex1;
import md0.f61;
import md0.j21;
import md0.k50;
import md0.t61;
import org.jetbrains.annotations.NotNull;
import p750xr.C83650j1;
import p750xr.C83669o0;

/* compiled from: FlightsDetailConnectionInformationFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lip/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__airlineDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__connectionDeparture", "d", "__flightInfoLinks", "e", "__connectionArrival", PhoneLaunchActivity.TAG, "__detailList", "g", "__badge", "h", "__journeyAmenities", "i", "__flightsConnection", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ip.g */
/* loaded from: classes14.dex */
public final class C35271g {

    /* renamed from: a */
    @NotNull
    public static final C35271g f134704a = new C35271g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __airlineDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __connectionDeparture;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightInfoLinks;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __connectionArrival;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailList;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyAmenities;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsConnection;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f134714k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsMarkPhrases", C41062e.m123518e("FlightsMarkPhrases")).m146496c(C35290z.f134813a.m105510a()).m146494a());
        __airlineDetails = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("CoordinateInformation", C41062e.m123518e("CoordinateInformation"));
        C35272h c35272h = C35272h.f134715a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c35272h.m105492a()).m146494a());
        __connectionDeparture = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsLabelAndLink", C41062e.m123518e("FlightsLabelAndLink")).m146496c(C83650j1.f344975a.m263588a()).m146494a());
        __flightInfoLinks = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CoordinateInformation", C41062e.m123518e("CoordinateInformation")).m146496c(c35272h.m105492a()).m146494a());
        __connectionArrival = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsLabelAndValue", C41062e.m123518e("FlightsLabelAndValue")).m146496c(C35288x.f134805a.m105508a()).m146494a());
        __detailList = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("JourneyDetailsBadge", C41062e.m123518e("JourneyDetailsBadge")).m146496c(C35283s.f134771a.m105503a()).m146494a());
        __badge = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyAmenities", C41062e.m123518e("FlightsJourneyAmenities")).m146496c(C83669o0.f345065a.m263607a()).m146494a());
        __journeyAmenities = listM123530q7;
        C46499t c46499tM146484c2 = new C46499t.a("airlineDetails", t61.INSTANCE.m158420a()).m146486e(listM123530q).m146484c();
        k50.Companion companion2 = k50.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("connectionDeparture", C46503v.m146498b(companion2.m152550a())).m146486e(listM123530q2).m146484c(), new C46499t.a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("durationAccessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("airlineInfo", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("flightInfoLinks", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e61.INSTANCE.m149253a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("connectionArrival", C46503v.m146498b(companion2.m152550a())).m146486e(listM123530q4).m146484c(), new C46499t.a("detailList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f61.INSTANCE.m149807a())))).m146486e(listM123530q5).m146484c(), new C46499t.a("badge", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ex1.INSTANCE.m149652a())))).m146486e(listM123530q6).m146484c(), new C46499t.a("journeyAmenities", c51.INSTANCE.m148142a()).m146486e(listM123530q7).m146484c());
        __flightsConnection = listM123530q8;
        __root = C41062e.m123518e(new C46499t.a("flightsConnection", C46503v.m146498b(j21.INSTANCE.m151921a())).m146486e(listM123530q8).m146484c());
        f134714k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m105491a() {
        return __root;
    }
}
