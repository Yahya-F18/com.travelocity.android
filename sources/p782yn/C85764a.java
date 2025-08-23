package p782yn;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.jl0;
import md0.lo0;
import md0.sg0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31893g1;
import p288he.C31961y;

/* compiled from: DirectFeedbackMultiSelectGroupSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lyn/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__options", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__pillOptions", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yn.a */
/* loaded from: classes14.dex */
public final class C85764a {

    /* renamed from: a */
    @NotNull
    public static final C85764a f353750a = new C85764a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pillOptions;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f353754e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSCheckBox", C41063f.m123530q("DirectFeedbackCheckbox", "EGDSBasicCheckBox", "FlightsActionCheckbox")).m146496c(C31961y.f120130a.m94648a()).m146494a());
        __options = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPill", C41063f.m123530q("EGDSBasicPill", "EGDSBasicRemovablePill", "EGDSBasicTriggerPill")).m146496c(C31893g1.f119887a.m94580a()).m146494a());
        __pillOptions = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("groupName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(jl0.INSTANCE.m152214a())))).m146482a("multiSelectOptions").m146486e(listM123530q).m146484c(), new C46499t.a("pillOptions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(lo0.INSTANCE.m153374a())))).m146482a("multiSelectOptionsAsPills").m146486e(listM123530q2).m146484c(), new C46499t.a("style", C46503v.m146498b(sg0.INSTANCE.m157980a())).m146482a("multiSelectStyle").m146484c(), new C46499t.a("required", ye1.INSTANCE.m162790a()).m146484c(), new C46499t.a("selected", companion.m149368a()).m146484c());
        f353754e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m269308a() {
        return __root;
    }
}
