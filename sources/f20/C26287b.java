package f20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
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
import md0.qk0;
import md0.qq4;
import md0.tl2;
import md0.ul2;
import org.jetbrains.annotations.NotNull;
import p405le.C43657k;
import p405le.C43662m0;

/* compiled from: PackagesSearchFormSelectionFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lf20/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__car", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flight", "d", "__stay", "e", "__noSelectionMessage", PhoneLaunchActivity.TAG, "__items", "g", "__options", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f20.b */
/* loaded from: classes15.dex */
public final class C26287b {

    /* renamed from: a */
    @NotNull
    public static final C26287b f95321a = new C26287b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __car;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flight;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stay;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __noSelectionMessage;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f95329i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSBasicPill", C41062e.m123518e("EGDSBasicPill"));
        C43657k c43657k = C43657k.f174804a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43657k.m137093a()).m146494a());
        __car = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicPill", C41062e.m123518e("EGDSBasicPill")).m146496c(c43657k.m137093a()).m146494a());
        __flight = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicPill", C41062e.m123518e("EGDSBasicPill")).m146496c(c43657k.m137093a()).m146494a());
        __stay = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIEmptyState", C41062e.m123518e("UIEmptyState")).m146496c(C43662m0.f174822a.m137098a()).m146494a());
        __noSelectionMessage = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackagesSearchFormSelectionItem", C41062e.m123518e("PackagesSearchFormSelectionItem")).m146496c(C26288c.f95330a.m78030a()).m146494a());
        __items = listM123530q5;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(tl2.INSTANCE.m158651a())))).m146486e(listM123530q5).m146484c());
        __options = listM123518e;
        qk0.Companion companion2 = qk0.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("car", companion2.m156239a()).m146486e(listM123530q).m146484c(), new C46499t.a(Constants.PRODUCT_FLIGHT, companion2.m156239a()).m146486e(listM123530q2).m146484c(), new C46499t.a("stay", companion2.m156239a()).m146486e(listM123530q3).m146484c(), new C46499t.a("noSelectionMessage", C46503v.m146498b(qq4.INSTANCE.m156347a())).m146486e(listM123530q4).m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, ul2.INSTANCE.m159212a()).m146486e(listM123518e).m146484c());
        f95329i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m78029a() {
        return __root;
    }
}
