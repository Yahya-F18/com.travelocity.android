package u00;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.i83;
import md0.j83;
import md0.o83;
import md0.p83;
import md0.q83;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import t00.C71260h;
import t00.C71264l;

/* compiled from: SearchLocationQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lu00/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__items", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__itemsGroups", "d", "__analyticsInfo", "e", "__searchLocation", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u00.c */
/* loaded from: classes15.dex */
public final class C74605c {

    /* renamed from: a */
    @NotNull
    public static final C74605c f301662a = new C74605c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __itemsGroups;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsInfo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchLocation;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f301668g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SearchLocationItem", C41063f.m123530q("SearchLocationBasicItem", "SearchLocationItemWithLink", "SearchLocationItemWithSubItems", "SearchLocationRecentSearch")).m146496c(C71260h.f285502a.m222918a()).m146494a());
        __items = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(j83.INSTANCE.m152030a())))).m146486e(listM123530q).m146484c());
        __itemsGroups = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SearchLocationResultsAnalytics", C41062e.m123518e("SearchLocationResultsAnalytics")).m146496c(C71264l.f285527a.m222922a()).m146494a());
        __analyticsInfo = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("poweredBy", C46503v.m146498b(q83.INSTANCE.m156070a())).m146484c(), new C46499t.a("itemsGroups", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(i83.INSTANCE.m151493a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("analyticsInfo", C46503v.m146498b(p83.INSTANCE.m155462a())).m146486e(listM123530q3).m146484c());
        __searchLocation = listM123530q4;
        C46499t.a aVar = new C46499t.a("searchLocation", o83.INSTANCE.m154913a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160825o9()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160839p9()).m146463b(new C46464b0("searchLocationCriteria")).m146462a())).m146486e(listM123530q4).m146484c());
        f301668g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234696a() {
        return __root;
    }
}
