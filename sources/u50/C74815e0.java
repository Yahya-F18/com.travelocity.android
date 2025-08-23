package u50;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l50.C42997b;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a54;
import md0.ef1;
import md0.th1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;

/* compiled from: TripsUIPillFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lu50/e0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__deselectAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__icon", "d", "__selectAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u50.e0 */
/* loaded from: classes16.dex */
public final class C74815e0 {

    /* renamed from: a */
    @NotNull
    public static final C74815e0 f302472a = new C74815e0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __deselectAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f302477f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics"));
        C42997b c42997b = C42997b.f171405a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c42997b.m135618a()).m146494a());
        __deselectAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(c42997b.m135618a()).m146494a());
        __selectAnalytics = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        a54.Companion companion2 = a54.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("deselectAnalytics", companion2.m147094a()).m146486e(listM123530q).m146484c();
        ye1.Companion companion3 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("disabled", C46503v.m146498b(companion3.m162790a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q2).m146484c(), new C46499t.a(ConditionArgument.JSON_PROPERTY_IDENTIFIER, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("selectAnalytics", companion2.m147094a()).m146486e(listM123530q3).m146484c(), new C46499t.a("selected", C46503v.m146498b(companion3.m162790a())).m146484c(), new C46499t.a("value", companion.m149368a()).m146484c());
        f302477f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m235090a() {
        return __root;
    }
}
