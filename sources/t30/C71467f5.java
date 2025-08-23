package t30;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48524j;
import md0.cr3;
import md0.ef1;
import md0.fr3;
import md0.hv3;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUnsaveItemFromTripActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lt30/f5;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__tripItem", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__accessibility", "d", "__emitSignals", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.f5 */
/* loaded from: classes16.dex */
public final class C71467f5 {

    /* renamed from: a */
    @NotNull
    public static final C71467f5 f286408a = new C71467f5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripItem;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibility;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __emitSignals;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("tripItemId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tripViewId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("filter", companion.m149368a()).m146484c());
        __tripItem = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c());
        __accessibility = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsEmitSignal", C41062e.m123518e("TripsEmitSignal")).m146496c(C71569v1.f286819a.m223454a()).m146494a());
        __emitSignals = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a(CarConstants.KEY_LINE_OF_BUSINESS, C46503v.m146498b(xx1.INSTANCE.m162540a())).m146484c(), new C46499t.a("tripItem", C46503v.m146498b(fr3.INSTANCE.m150133a())).m146486e(listM123530q).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C48524j.INSTANCE.m151877a()).m146486e(listM123518e).m146484c(), new C46499t.a("emitSignals", C46503v.m146497a(C46503v.m146498b(hv3.INSTANCE.m151275a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("tripEntity", C46503v.m146498b(cr3.INSTANCE.m148476a())).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223352a() {
        return __root;
    }
}
