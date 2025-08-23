package p548qq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.c71;
import md0.ef1;
import md0.sn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneySummaryDetailSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lqq/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__basicFlightDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__differentDayArrival", "d", "__heading", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qq.j */
/* loaded from: classes14.dex */
public final class C62903j {

    /* renamed from: a */
    @NotNull
    public static final C62903j f250924a = new C62903j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __basicFlightDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __differentDayArrival;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f250929f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("accessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __basicFlightDetails = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __differentDayArrival = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", sn3.INSTANCE.m158101a()).m146484c(), new C46499t.a("accessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c());
        __heading = listM123530q2;
        c71.Companion companion2 = c71.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("basicFlightDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m148166a())))).m146486e(listM123530q).m146484c(), new C46499t.a("differentDayArrival", companion2.m148166a()).m146486e(listM123518e).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion2.m148166a())).m146486e(listM123530q2).m146484c(), new C46499t.a("arrivalDayInformation", C46503v.m146498b(companion.m149368a())).m146484c());
        f250929f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m195829a() {
        return __root;
    }
}
