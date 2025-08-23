package t30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import m10.C45889b0;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.cw2;
import md0.ef1;
import md0.fe3;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchCriteriaSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lt30/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__primary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__secondary", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.i */
/* loaded from: classes16.dex */
public final class C71482i {

    /* renamed from: a */
    @NotNull
    public static final C71482i f286474a = new C71482i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PrimaryFlightCriteria", C41062e.m123518e("PrimaryFlightCriteria")).m146496c(C71510m.f286597a.m223395a()).m146494a());
        __primary = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSearchCriteria", C41062e.m123518e("ShoppingSearchCriteria")).m146496c(C45889b0.f184299a.m144595a()).m146494a());
        __secondary = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(cw2.INSTANCE.m148541a())).m146486e(listM123530q).m146484c(), new C46499t.a("secondary", fe3.INSTANCE.m149943a()).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223367a() {
        return __root;
    }
}
