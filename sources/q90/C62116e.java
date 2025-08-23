package q90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ad4;
import md0.cd4;
import md0.ef1;
import md0.id4;
import md0.mo0;
import org.jetbrains.annotations.NotNull;
import p288he.C31897h1;

/* compiled from: TripsItemEnrichedPriceSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lq90/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__leadPrice", "d", "__strikethrough", "e", "__onEGDSPlainText", PhoneLaunchActivity.TAG, "__availability", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q90.e */
/* loaded from: classes16.dex */
public final class C62116e {

    /* renamed from: a */
    @NotNull
    public static final C62116e f246976a = new C62116e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leadPrice;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __strikethrough;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSPlainText;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __availability;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f246983h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemPriceAction", C41063f.m123530q("TripsUIGoToLodgingCheckoutAction", "TripsUIGoToLodgingCheckoutWithInfoButton")).m146496c(C62124m.f247021a.m193534a()).m146494a());
        __action = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemLeadPrice", C41062e.m123518e("TripsUIItemLeadPrice")).m146496c(C62117f.f246984a.m193527a()).m146494a());
        __leadPrice = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemStrikethroughPrice", C41062e.m123518e("TripsUIItemStrikethroughPrice")).m146496c(C62120i.f246999a.m193530a()).m146494a());
        __strikethrough = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(C31897h1.f119900a.m94584a()).m146494a(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __onEGDSPlainText = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(listM123530q4).m146494a());
        __availability = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("action", cd4.INSTANCE.m148276a()).m146486e(listM123530q).m146484c(), new C46499t.a("lead", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("leadPrice", C46503v.m146498b(ad4.INSTANCE.m147196a())).m146486e(listM123530q2).m146484c(), new C46499t.a("strikethrough", id4.INSTANCE.m151570a()).m146486e(listM123530q3).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("availability", mo0.INSTANCE.m153949a()).m146486e(listM123530q5).m146484c());
        f246983h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m193526a() {
        return __root;
    }
}
