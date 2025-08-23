package p215en;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.aw0;
import md0.dt0;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: EstimatorCTASectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Len/i0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__getEstimateButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__viewHotelsSuggestion", "d", "__viewPackagesSuggestion", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en.i0 */
/* loaded from: classes14.dex */
public final class C25200i0 {

    /* renamed from: a */
    @NotNull
    public static final C25200i0 f90690a = new C25200i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __getEstimateButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewHotelsSuggestion;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewPackagesSuggestion;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ExploreEstimatorButton", C41062e.m123518e("ExploreEstimatorButton"));
        C25210n0 c25210n0 = C25210n0.f90736a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c25210n0.m74879a()).m146494a());
        __getEstimateButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ExploreEstimatorButton", C41062e.m123518e("ExploreEstimatorButton")).m146496c(c25210n0.m74879a()).m146494a());
        __viewHotelsSuggestion = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EstimatorPackagesButton", C41062e.m123518e("EstimatorPackagesButton")).m146496c(C25202j0.f90697a.m74871a()).m146494a());
        __viewPackagesSuggestion = listM123530q3;
        aw0.Companion companion2 = aw0.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("getEstimateButton", companion2.m147477a()).m146486e(listM123530q).m146484c(), new C46499t.a("viewHotelsSuggestion", companion2.m147477a()).m146486e(listM123530q2).m146484c(), new C46499t.a("viewPackagesSuggestion", dt0.INSTANCE.m149057a()).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m74869a() {
        return __root;
    }
}
