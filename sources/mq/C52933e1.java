package mq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51443x5;
import md0.c51;
import md0.c71;
import md0.e61;
import md0.ef1;
import md0.ix1;
import md0.j21;
import md0.k21;
import md0.k50;
import md0.th1;
import md0.uh1;
import org.jetbrains.annotations.NotNull;
import p750xr.C83650j1;

/* compiled from: FlightsJourneyDetailsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lmq/e1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__connectionAdditionalInformation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flightInfoLinks", "d", "__journeyAmenities", "e", "__flightInfoLinks1", PhoneLaunchActivity.TAG, "__icon", "g", "__titleAndAccessibilityMessage", "h", "__connectionDeparture", "i", "__icon1", "j", "__titleAndAccessibilityMessage1", "k", "__connectionArrival", "l", "__flightsConnection", "m", "__flightsConnectionInformation", "n", "__journeyParts", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.e1 */
/* loaded from: classes14.dex */
public final class C52933e1 {

    /* renamed from: a */
    @NotNull
    public static final C52933e1 f212111a = new C52933e1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __connectionAdditionalInformation;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightInfoLinks;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyAmenities;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightInfoLinks1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __titleAndAccessibilityMessage;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __connectionDeparture;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __titleAndAccessibilityMessage1;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __connectionArrival;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsConnection;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsConnectionInformation;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyParts;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("durationAndStop", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("nextFlightOriginAirport", companion.m149368a()).m146484c());
        __connectionAdditionalInformation = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsLabelAndLink", C41062e.m123518e("FlightsLabelAndLink"));
        C83650j1 c83650j1 = C83650j1.f344975a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c83650j1.m263588a()).m146494a());
        __flightInfoLinks = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyAmenities", C41062e.m123518e("FlightsJourneyAmenities")).m146496c(C52917a1.f212034a.m166402a()).m146494a());
        __journeyAmenities = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsLabelAndLink", C41062e.m123518e("FlightsLabelAndLink")).m146496c(c83650j1.m263588a()).m146494a());
        __flightInfoLinks1 = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c();
        uh1.Companion companion2 = uh1.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("size", companion2.m159157a()).m146484c());
        __icon = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("accessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c());
        __titleAndAccessibilityMessage = listM123530q6;
        th1.Companion companion3 = th1.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(companion3.m158586a())).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("overnightMessage", companion.m149368a()).m146484c();
        c71.Companion companion4 = c71.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, new C46499t.a("titleAndAccessibilityMessage", C46503v.m146498b(companion4.m148166a())).m146486e(listM123530q6).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, C46503v.m146498b(companion.m149368a())).m146484c());
        __connectionDeparture = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("size", companion2.m159157a()).m146484c());
        __icon1 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("accessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c());
        __titleAndAccessibilityMessage1 = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(companion3.m158586a())).m146486e(listM123530q8).m146484c(), new C46499t.a("overnightMessage", companion.m149368a()).m146484c(), new C46499t.a("titleAndAccessibilityMessage", C46503v.m146498b(companion4.m148166a())).m146486e(listM123530q9).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, C46503v.m146498b(companion.m149368a())).m146484c());
        __connectionArrival = listM123530q10;
        C46499t c46499tM146484c6 = new C46499t.a("airlineInfo", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("aircraftModel", companion.m149368a()).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("cabinClassAndBookingCode", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, C46503v.m146498b(companion.m149368a())).m146484c();
        e61.Companion companion5 = e61.INSTANCE;
        C46499t c46499tM146484c10 = new C46499t.a("flightInfoLinks", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion5.m149253a())))).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("journeyAmenities", c51.INSTANCE.m148142a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("flightInfoLinks", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion5.m149253a())))).m146486e(listM123530q4).m146484c();
        k50.Companion companion6 = k50.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, new C46499t.a("connectionDeparture", C46503v.m146498b(companion6.m152550a())).m146486e(listM123530q7).m146484c(), new C46499t.a("connectionArrival", C46503v.m146498b(companion6.m152550a())).m146486e(listM123530q10).m146484c());
        __flightsConnection = listM123530q11;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("flightsConnection", C46503v.m146498b(j21.INSTANCE.m151921a())).m146486e(listM123530q11).m146484c());
        __flightsConnectionInformation = listM123518e;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("connectionAdditionalInformation", C51443x5.INSTANCE.m162120a()).m146486e(listM123530q).m146484c(), new C46499t.a("flightsConnectionInformation", C46503v.m146498b(k21.INSTANCE.m152498a())).m146486e(listM123518e).m146484c());
        __journeyParts = listM123530q12;
        __root = C41062e.m123518e(new C46499t.a("journeyParts", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ix1.INSTANCE.m151838a())))).m146486e(listM123530q12).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166418a() {
        return __root;
    }
}
