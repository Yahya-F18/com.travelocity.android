package t30;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.ef1;
import md0.fr3;
import md0.gt3;
import md0.it3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCancellationActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lt30/j0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cancellationAttributes", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__item", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.j0 */
/* loaded from: classes16.dex */
public final class C71490j0 {

    /* renamed from: a */
    @NotNull
    public static final C71490j0 f286519a = new C71490j0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancellationAttributes;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __item;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("orderLineNumbers", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146482a("nullableOrderLineNumbers").m146484c(), new C46499t.a(CancelUrlParams.orderNumber, companion.m149368a()).m146484c(), new C46499t.a("penaltyAmount", companion.m149368a()).m146484c(), new C46499t.a("refundAmount", companion.m149368a()).m146484c());
        __cancellationAttributes = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("tripItemId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tripViewId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("filter", companion.m149368a()).m146484c());
        __item = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("cancellationAttributes", gt3.INSTANCE.m150715a()).m146486e(listM123530q).m146484c(), new C46499t.a("item", fr3.INSTANCE.m150133a()).m146482a("itemToCancel").m146486e(listM123530q2).m146484c(), new C46499t.a("cancellationType", C46503v.m146498b(it3.INSTANCE.m151786a())).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223375a() {
        return __root;
    }
}
