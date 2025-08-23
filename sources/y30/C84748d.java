package y30;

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
import md0.da3;
import md0.dk0;
import md0.ef1;
import md0.lr4;
import md0.mp1;
import md0.vc0;
import md0.xc0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43637a;

/* compiled from: InsightsStandardToggleSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ly30/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onDealsToggleActionData", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__actionData", "d", "__actionTrigger", "e", "__toggle", PhoneLaunchActivity.TAG, "__displayAnalytics", "g", "__actionAnalytics", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y30.d */
/* loaded from: classes16.dex */
public final class C84748d {

    /* renamed from: a */
    @NotNull
    public static final C84748d f349050a = new C84748d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onDealsToggleActionData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionData;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionTrigger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toggle;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subscriptionId", C46503v.m146498b(companion.m149368a())).m146484c());
        __onDealsToggleActionData = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DealsToggleActionData", C41062e.m123518e("DealsToggleActionData")).m146496c(listM123530q).m146494a());
        __actionData = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("actionId", C46503v.m146498b(companion.m149368a())).m146484c());
        __actionTrigger = listM123530q3;
        ye1.Companion companion2 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("checked", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("checkedAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("checkedDescription", companion.m149368a()).m146484c(), new C46499t.a("checkedLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("enabled", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("uncheckedAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("uncheckedDescription", companion.m149368a()).m146484c(), new C46499t.a("uncheckedLabel", C46503v.m146498b(companion.m149368a())).m146484c());
        __toggle = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent")).m146496c(C43637a.f174749a.m137073a()).m146494a());
        __displayAnalytics = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DealsClickstreamAnalytics", C41062e.m123518e("DealsClickstreamAnalytics")).m146496c(C84745a.f349036a.m266771a()).m146494a());
        __actionAnalytics = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("actionData", mp1.INSTANCE.m153967a()).m146486e(listM123530q2).m146484c(), new C46499t.a("actionTrigger", C46503v.m146498b(da3.INSTANCE.m148765a())).m146486e(listM123530q3).m146484c(), new C46499t.a("toggle", C46503v.m146498b(lr4.INSTANCE.m153432a())).m146486e(listM123530q4).m146484c(), new C46499t.a("displayAnalytics", C46503v.m146497a(C46503v.m146498b(dk0.INSTANCE.m148885a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("actionAnalytics", C46503v.m146498b(vc0.INSTANCE.m161105a())).m146486e(listM123530q6).m146484c(), new C46499t.a("errorStateId", xc0.INSTANCE.m162231a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m266774a() {
        return __root;
    }
}
