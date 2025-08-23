package p016ak;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bl3;
import md0.ef1;
import md0.le3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSelectedFiltersFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lak/x0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__receivers", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__shoppingSelectedFilters", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.x0 */
/* loaded from: classes13.dex */
public final class C1238x0 {

    /* renamed from: a */
    @NotNull
    public static final C1238x0 f6333a = new C1238x0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __receivers;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingSelectedFilters;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SortAndFilterSignalReceiver", C41062e.m123518e("SortAndFilterSignalReceiver")).m146496c(C1217p1.f6203a.m3762a()).m146494a());
        __receivers = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSelectedFilter", C41062e.m123518e("ShoppingSelectedFilter")).m146496c(C1236w0.f6312a.m3781a()).m146494a());
        __shoppingSelectedFilters = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilterField", C41063f.m123530q("ShoppingDateField", "ShoppingDropdownField", "ShoppingMultiSelectionField", "ShoppingMultiSelectionStackedTileField", "ShoppingMultiSelectionTileField", "ShoppingMutexField", "ShoppingPillSelectionField", "ShoppingRangeField", "ShoppingRangeTextInputField", "ShoppingSelectedFiltersField", "ShoppingSelectionField", "ShoppingStepInputField", "ShoppingTabSelectionField", "ShoppingTextInputField")).m146496c(C1178c1.f6016a.m3723a()).m146494a(), new C46499t.a("selectedFiltersOrdering", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("receivers", C46503v.m146497a(C46503v.m146498b(bl3.INSTANCE.m147859a()))).m146486e(listM123530q).m146484c(), new C46499t.a("shoppingSelectedFilters", C46503v.m146497a(C46503v.m146498b(le3.INSTANCE.m153233a()))).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3783a() {
        return __root;
    }
}
