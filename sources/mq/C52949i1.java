package mq;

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
import md0.c71;
import md0.ef1;
import md0.j81;
import md0.k81;
import md0.l81;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySummarySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmq/i1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__basicFlightDetails", "d", "__differentDayArrival", "e", "__items", PhoneLaunchActivity.TAG, "__formattedPrice", "g", "__onFlightsBargainJourneySummary", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.i1 */
/* loaded from: classes14.dex */
public final class C52949i1 {

    /* renamed from: a */
    @NotNull
    public static final C52949i1 f212195a = new C52949i1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __basicFlightDetails;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __differentDayArrival;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __formattedPrice;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsBargainJourneySummary;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsMessageAndAccessibility", C41062e.m123518e("FlightsMessageAndAccessibility"));
        C52953j1 c52953j1 = C52953j1.f212212a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52953j1.m166438a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsMessageAndAccessibility", C41062e.m123518e("FlightsMessageAndAccessibility")).m146496c(c52953j1.m166438a()).m146494a());
        __basicFlightDetails = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsMessageAndAccessibility", C41062e.m123518e("FlightsMessageAndAccessibility")).m146496c(c52953j1.m166438a()).m146494a());
        __differentDayArrival = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("styles", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(l81.INSTANCE.m153152a())))).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __items = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(k81.INSTANCE.m152589a())))).m146486e(listM123530q4).m146484c());
        __formattedPrice = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("arrivalDayInformation", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("formattedPrice", j81.INSTANCE.m152026a()).m146486e(listM123530q5).m146484c(), new C46499t.a("totalPrice", companion.m149368a()).m146484c(), new C46499t.a("tripTypePerTraveler", companion.m149368a()).m146484c());
        __onFlightsBargainJourneySummary = listM123530q6;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        c71.Companion companion2 = c71.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("heading", C46503v.m146498b(companion2.m148166a())).m146486e(listM123530q).m146484c(), new C46499t.a("basicFlightDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m148166a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("differentDayArrival", companion2.m148166a()).m146486e(listM123530q3).m146484c(), new C46501u.a("FlightsBargainJourneySummary", C41062e.m123518e("FlightsBargainJourneySummary")).m146496c(listM123530q6).m146494a());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166434a() {
        return __root;
    }
}
