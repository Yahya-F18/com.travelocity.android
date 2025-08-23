package se;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48887kr;
import md0.C49730ot;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingHeadsUpViewSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/j1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__criteriaInput", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__strategy", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.j1 */
/* loaded from: classes13.dex */
public final class C68390j1 {

    /* renamed from: a */
    @NotNull
    public static final C68390j1 f273886a = new C68390j1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __criteriaInput;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __strategy;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f273890e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingHeadsUpCriteriaInputType", C41062e.m123518e("BookingServicingHeadsUpCriteriaInputType")).m146496c(C68351g1.f273680a.m214259a()).m146494a());
        __criteriaInput = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingStrategyType", C41062e.m123518e("BookingServicingStrategyType")).m146496c(C68544v2.f274678a.m214452a()).m146494a());
        __strategy = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("criteriaInput", C46503v.m146498b(C48887kr.INSTANCE.m152858a())).m146486e(listM123530q).m146484c(), new C46499t.a("strategy", C46503v.m146498b(C49730ot.INSTANCE.m155202a())).m146486e(listM123530q2).m146484c());
        f273890e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214298a() {
        return __root;
    }
}
