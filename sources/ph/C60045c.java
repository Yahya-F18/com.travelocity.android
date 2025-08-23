package ph;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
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
import md0.f33;
import md0.v33;
import md0.y23;
import org.jetbrains.annotations.NotNull;
import py.C61585f0;

/* compiled from: PropertyLodgingCardQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lph/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__propertySearchListings", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__propertySearch", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ph.c */
/* loaded from: classes13.dex */
public final class C60045c {

    /* renamed from: a */
    @NotNull
    public static final C60045c f238742a = new C60045c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertySearchListings;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertySearch;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f238746e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("LodgingCard", C41062e.m123518e("LodgingCard")).m146496c(C61585f0.f244887a.m192298a()).m146494a());
        __propertySearchListings = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("propertySearchListings", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(y23.INSTANCE.m162626a())))).m146486e(listM123530q).m146484c());
        __propertySearch = listM123518e;
        C46499t.a aVar = new C46499t.a(PropertySearchQuery.OPERATION_NAME, C46503v.m146498b(f33.INSTANCE.m149757a()));
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160796m8()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160810n8()).m146463b(new C46464b0("criteria")).m146462a(), new C46491p.a(companion.m160824o8()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion.m160838p8()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion.m160852q8()).m146463b(new C46464b0("filters")).m146462a(), new C46491p.a(companion.m160866r8()).m146463b(new C46464b0("marketing")).m146462a(), new C46491p.a(companion.m160880s8()).m146463b(new C46464b0("productShoppingCriteriaInput")).m146462a(), new C46491p.a(companion.m160894t8()).m146463b(new C46464b0("propertyShopOptions")).m146462a(), new C46491p.a(companion.m160908u8()).m146463b(new C46464b0("returnPropertyType")).m146462a(), new C46491p.a(companion.m160922v8()).m146463b(new C46464b0(ShareLogConstants.ROOMS)).m146462a(), new C46491p.a(companion.m160950x8()).m146463b(new C46464b0("searchPagination")).m146462a(), new C46491p.a(companion.m160964y8()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion.m160978z8()).m146463b(new C46464b0(Constants.HOTEL_FILTER_SORT_KEY)).m146462a())).m146486e(listM123518e).m146484c());
        f238746e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m187529a() {
        return __root;
    }
}
