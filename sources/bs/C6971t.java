package bs;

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
import md0.ac1;
import md0.bb1;
import md0.db1;
import md0.ef1;
import md0.f21;
import md0.fb1;
import md0.nk0;
import md0.za1;
import np.C55824z;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: FlightsJourneySeatContentFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lbs/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__seatMapGridDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__continueSeatSelectionMessage", "d", "__selectSeatForNextFlightMessage", "e", "__cabinToastMessages", PhoneLaunchActivity.TAG, "__seatSelected", "g", "__seatUnselected", "h", "__seatsSelectedForFlight", "i", "__seatsSelectedForTrip", "j", "__seatSelectionMessages", "k", "__displayAnalytics", "l", "__seatsConfirmedDetails", "m", "__egcsDisplayAnalytics", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bs.t */
/* loaded from: classes14.dex */
public final class C6971t {

    /* renamed from: a */
    @NotNull
    public static final C6971t f36412a = new C6971t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatMapGridDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __continueSeatSelectionMessage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectSeatForNextFlightMessage;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cabinToastMessages;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatSelected;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatUnselected;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatsSelectedForFlight;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatsSelectedForTrip;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatSelectionMessages;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatsConfirmedDetails;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsDisplayAnalytics;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: o */
    public static final int f36426o;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatMapGridDetails", C41062e.m123518e("FlightsSeatMapGridDetails")).m146496c(C6952j0.f36325a.m29770a()).m146494a());
        __seatMapGridDetails = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText"));
        C6935b c6935b = C6935b.f36249a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c6935b.m29753a()).m146494a());
        __continueSeatSelectionMessage = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(c6935b.m29753a()).m146494a());
        __selectSeatForNextFlightMessage = listM123530q3;
        nk0.Companion companion2 = nk0.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("continueSeatSelectionMessage", C46503v.m146498b(companion2.m154451a())).m146486e(listM123530q2).m146484c(), new C46499t.a("selectSeatForNextFlightMessage", C46503v.m146498b(companion2.m154451a())).m146486e(listM123530q3).m146484c());
        __cabinToastMessages = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("FlightsSimpleLocalizationTemplate", C41062e.m123518e("FlightsSimpleLocalizationTemplate"));
        C6956l0 c6956l0 = C6956l0.f36344a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c6956l0.m29774a()).m146494a());
        __seatSelected = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSimpleLocalizationTemplate", C41062e.m123518e("FlightsSimpleLocalizationTemplate")).m146496c(c6956l0.m29774a()).m146494a());
        __seatUnselected = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSimpleLocalizationTemplate", C41062e.m123518e("FlightsSimpleLocalizationTemplate")).m146496c(c6956l0.m29774a()).m146494a());
        __seatsSelectedForFlight = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSimpleLocalizationTemplate", C41062e.m123518e("FlightsSimpleLocalizationTemplate")).m146496c(c6956l0.m29774a()).m146494a());
        __seatsSelectedForTrip = listM123530q8;
        ac1.Companion companion3 = ac1.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("seatSelected", C46503v.m146498b(companion3.m147178a())).m146486e(listM123530q5).m146484c(), new C46499t.a("seatUnselected", companion3.m147178a()).m146486e(listM123530q6).m146484c(), new C46499t.a("seatsSelectedForFlight", C46503v.m146498b(companion3.m147178a())).m146486e(listM123530q7).m146484c(), new C46499t.a("seatsSelectedForTrip", C46503v.m146498b(companion3.m147178a())).m146486e(listM123530q8).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __seatSelectionMessages = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __displayAnalytics = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatsConfirmedDetails", C41062e.m123518e("FlightsSeatsConfirmedDetails")).m146496c(C6934a0.f36246a.m29752a()).m146494a());
        __seatsConfirmedDetails = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics")).m146496c(C55824z.f221392a.m174096a()).m146494a());
        __egcsDisplayAnalytics = listM123530q12;
        __root = C41063f.m123530q(new C46499t.a("seatMapGridDetails", C46503v.m146498b(za1.INSTANCE.m163298a())).m146486e(listM123530q).m146484c(), new C46499t.a("cabinToastMessages", bb1.INSTANCE.m147730a()).m146486e(listM123530q4).m146484c(), new C46499t.a("seatSelectionMessages", C46503v.m146498b(db1.INSTANCE.m148772a())).m146486e(listM123530q9).m146484c(), new C46499t.a("displayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q10).m146484c(), new C46499t.a("seatsConfirmedDetails", C46503v.m146497a(C46503v.m146498b(fb1.INSTANCE.m149872a()))).m146486e(listM123530q11).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("egcsDisplayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f21.INSTANCE.m149733a())))).m146486e(listM123530q12).m146484c());
        f36426o = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m29789a() {
        return __root;
    }
}
