package tv;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kz.C42525a;
import m10.C45889b0;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.ef1;
import md0.f33;
import md0.fe3;
import md0.kw2;
import md0.v23;
import md0.v33;
import md0.ye3;
import org.jetbrains.annotations.NotNull;
import p016ak.C1181d1;
import p016ak.C1187f1;
import p016ak.C1202k1;

/* compiled from: PropertySearchUniversalFiltersQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ltv/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__universalSortAndFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__primary", "d", "__secondary", "e", "__criteria", PhoneLaunchActivity.TAG, "__propertySearch", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv.c */
/* loaded from: classes15.dex */
public final class C74194c {

    /* renamed from: a */
    @NotNull
    public static final C74194c f299849a = new C74194c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __universalSortAndFilter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondary;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __criteria;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertySearch;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilters", C41062e.m123518e("ShoppingSortAndFilters")).m146496c(C1202k1.f6123a.m3747a()).m146494a(), new C46501u.a("ShoppingSortAndFilters", C41062e.m123518e("ShoppingSortAndFilters")).m146495b(C41062e.m123518e(new CompiledCondition("dynamicFooterEnabled", false))).m146496c(C1187f1.f6068a.m3732a()).m146494a(), new C46501u.a("ShoppingSortAndFilters", C41062e.m123518e("ShoppingSortAndFilters")).m146496c(C1181d1.f6027a.m3726a()).m146494a());
        __universalSortAndFilter = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PrimaryPropertyCriteria", C41062e.m123518e("PrimaryPropertyCriteria")).m146496c(C42525a.f168951a.m133886a()).m146494a());
        __primary = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSearchCriteria", C41062e.m123518e("ShoppingSearchCriteria")).m146496c(C45889b0.f184299a.m144595a()).m146494a());
        __secondary = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(kw2.INSTANCE.m152951a())).m146486e(listM123530q2).m146484c(), new C46499t.a("secondary", fe3.INSTANCE.m149943a()).m146486e(listM123530q3).m146484c());
        __criteria = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("universalSortAndFilter", C46503v.m146498b(ye3.INSTANCE.m162798a())).m146486e(listM123530q).m146484c(), new C46499t.a("criteria", C46503v.m146498b(v23.INSTANCE.m159520a())).m146485d(C41062e.m123518e(new CompiledCondition("includeCriteria", false))).m146486e(listM123530q4).m146484c());
        __propertySearch = listM123530q5;
        C46499t.a aVar = new C46499t.a(PropertySearchQuery.OPERATION_NAME, C46503v.m146498b(f33.INSTANCE.m149757a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160796m8()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160810n8()).m146463b(new C46464b0("criteria")).m146462a(), new C46491p.a(companion2.m160838p8()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion2.m160866r8()).m146463b(new C46464b0("marketing")).m146462a(), new C46491p.a(companion2.m160880s8()).m146463b(new C46464b0("productShoppingCriteriaInput")).m146462a(), new C46491p.a(companion2.m160894t8()).m146463b(new C46464b0("propertyShopOptions")).m146462a(), new C46491p.a(companion2.m160908u8()).m146463b(new C46464b0("returnPropertyType")).m146462a(), new C46491p.a(companion2.m160964y8()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m233873a() {
        return __root;
    }
}
