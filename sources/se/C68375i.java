package se;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C49707op;
import md0.EnumC50532sp;
import md0.ef1;
import md0.vy0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingChangeFlightInputTypeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightSearchCriteria", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__selectedChanges", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.i */
/* loaded from: classes13.dex */
public final class C68375i {

    /* renamed from: a */
    @NotNull
    public static final C68375i f273798a = new C68375i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightSearchCriteria;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedChanges;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f273802e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightSearchCriteriaInputType", C41062e.m123518e("FlightSearchCriteriaInputType")).m146496c(C68370h7.f273769a.m214278a()).m146494a());
        __flightSearchCriteria = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("name", companion.m149368a()).m146484c(), new C46499t.a("value", companion.m149368a()).m146484c());
        __selectedChanges = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a(CancelUrlParams.airRecordLocatorParam, companion.m149368a()).m146484c(), new C46499t.a("client", EnumC50532sp.INSTANCE.m158125a()).m146484c(), new C46499t.a(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, companion.m149368a()).m146484c(), new C46499t.a("flightSearchCriteria", vy0.INSTANCE.m161459a()).m146486e(listM123530q).m146484c(), new C46499t.a("opaqueId", companion.m149368a()).m146484c(), new C46499t.a("selectedChanges", C46503v.m146497a(C46503v.m146498b(C49707op.INSTANCE.m155145a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("tripId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tripItemId", companion.m149368a()).m146484c(), new C46499t.a("tripViewId", companion.m149368a()).m146484c());
        f273802e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214283a() {
        return __root;
    }
}
