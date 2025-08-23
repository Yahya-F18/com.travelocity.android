package vb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jb0.C36365a;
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
import md0.i10;
import md0.j44;
import md0.ll4;
import org.jetbrains.annotations.NotNull;
import p405le.C43645e;
import u50.C74819g0;

/* compiled from: TripsUIBulkFlexibleChangeDatesButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lvb0/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__impressionAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__impressionClickstreamAnalytics", "d", "__button", "e", "__dateSelector", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb0.d */
/* loaded from: classes16.dex */
public final class C77528d {

    /* renamed from: a */
    @NotNull
    public static final C77528d f316115a = new C77528d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionClickstreamAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateSelector;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f316121g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __impressionAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(C42997b.f171405a.m135618a()).m146494a());
        __impressionClickstreamAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUISecondaryButton", C41062e.m123518e("TripsUISecondaryButton")).m146496c(C74819g0.f302488a.m235094a()).m146494a());
        __button = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIBulkFlexibleChangeDateSelector", C41062e.m123518e("TripsUIBulkFlexibleChangeDateSelector")).m146496c(C36365a.f139628a.m108744a()).m146494a());
        __dateSelector = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("impressionAnalytics", C46503v.m146498b(i10.INSTANCE.m151380a())).m146486e(listM123530q).m146484c(), new C46499t.a("impressionClickstreamAnalytics", C46503v.m146498b(a54.INSTANCE.m147094a())).m146486e(listM123530q2).m146484c(), new C46499t.a("button", C46503v.m146498b(ll4.INSTANCE.m153331a())).m146486e(listM123530q3).m146484c(), new C46499t.a("dateSelector", C46503v.m146498b(j44.INSTANCE.m151973a())).m146486e(listM123530q4).m146484c());
        f316121g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m243266a() {
        return __root;
    }
}
