package p384ko;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bj0;
import md0.ef1;
import md0.he0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DemandSurgeTripTrendsSectionFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lko/o;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__secondaries", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__tripTrendsCards", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko.o */
/* loaded from: classes14.dex */
public final class C40991o {

    /* renamed from: a */
    @NotNull
    public static final C40991o f159658a = new C40991o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTrendsCards;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryText", C41063f.m123530q("EGDSParagraph", "EGDSPlainText", "EGDSGraphicText", "EGDSSpannableText")).m146496c(C41012y0.f159767a.m122867a()).m146494a());
        __secondaries = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DemandSurgeTripTrendsCard", C41062e.m123518e("DemandSurgeTripTrendsCard")).m146496c(C40989n.f159649a.m122844a()).m146494a());
        __tripTrendsCards = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(bj0.INSTANCE.m147830a())))).m146486e(listM123530q).m146484c(), new C46499t.a("tripTrendsCards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(he0.INSTANCE.m151021a())))).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122846a() {
        return __root;
    }
}
