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
import md0.C51324wk;
import md0.bw0;
import md0.ef1;
import md0.o50;
import md0.xn0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EstimateDisplaySectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Len/h0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__estimatePerCategory", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__moreInfo", "d", "__moreInfoTrigger", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en.h0 */
/* loaded from: classes14.dex */
public final class C25198h0 {

    /* renamed from: a */
    @NotNull
    public static final C25198h0 f90682a = new C25198h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __estimatePerCategory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __moreInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __moreInfoTrigger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CostEstimatePerCategory", C41062e.m123518e("CostEstimatePerCategory")).m146496c(C25194g.f90665a.m74863a()).m146494a());
        __estimatePerCategory = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSMoreInfoTrigger", C41062e.m123518e("EGDSMoreInfoTrigger")).m146496c(C25195g0.f90668a.m74864a()).m146494a());
        __moreInfo = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("moreInfo", xn0.INSTANCE.m162387a()).m146486e(listM123530q2).m146484c();
        C51324wk.Companion companion2 = C51324wk.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, new C46499t.a("moreInfoAnalytics", companion2.m161773a()).m146484c(), new C46499t.a("moreInfoTriggerActionAnalytics", companion2.m161773a()).m146484c());
        __moreInfoTrigger = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("analyticsPayload", companion2.m161773a()).m146484c(), new C46499t.a("totalTripEstimate", companion.m149368a()).m146484c(), new C46499t.a("perTravelerEstimate", companion.m149368a()).m146484c(), new C46499t.a("estimatePerCategory", C46503v.m146497a(C46503v.m146498b(o50.INSTANCE.m154854a()))).m146486e(listM123530q).m146484c(), new C46499t.a("moreInfoTrigger", bw0.INSTANCE.m148016a()).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m74867a() {
        return __root;
    }
}
