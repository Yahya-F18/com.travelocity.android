package p218eq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.sp0;
import md0.u81;
import org.jetbrains.annotations.NotNull;
import p602sp.C69515d;
import p750xr.C83656l;

/* compiled from: FlightsStackedFooterItemFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Leq/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__selectedAncillaryCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__totalPrice", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eq.h */
/* loaded from: classes14.dex */
public final class C25422h {

    /* renamed from: a */
    @NotNull
    public static final C25422h f91668a = new C25422h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedAncillaryCount;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalPrice;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f91672e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(C83656l.f345000a.m263594a()).m146494a());
        __selectedAncillaryCount = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPriceInfoSummary", C41062e.m123518e("FlightsPriceInfoSummary")).m146496c(C69515d.f278620a.m217133a()).m146494a());
        __totalPrice = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("accessibilityMessage", companion.m149368a()).m146484c(), new C46499t.a("selectedAncillaryCount", sp0.INSTANCE.m158128a()).m146486e(listM123530q).m146484c(), new C46499t.a("totalPrice", u81.INSTANCE.m159027a()).m146486e(listM123530q2).m146484c());
        f91672e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m75379a() {
        return __root;
    }
}
