package p016ak;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.a10;
import md0.bf1;
import md0.bl3;
import md0.ef1;
import md0.vk0;
import md0.zk3;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: ShoppingStepInputFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lak/l1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__decreaseAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__increaseAnalytics", "d", "__stepInput", "e", "__receivers", PhoneLaunchActivity.TAG, "__emitters", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.l1 */
/* loaded from: classes13.dex */
public final class C1205l1 {

    /* renamed from: a */
    @NotNull
    public static final C1205l1 f6144a = new C1205l1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __decreaseAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __increaseAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stepInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __receivers;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __emitters;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __decreaseAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __increaseAnalytics = listM123530q2;
        a10.Companion companion2 = a10.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("decreaseAnalytics", companion2.m147017a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("decreaseText", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("increaseAnalytics", companion2.m147017a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("increaseText", companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c();
        bf1.Companion companion3 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("max", companion3.m147782a()).m146484c(), new C46499t.a("min", companion3.m147782a()).m146484c(), new C46499t.a("subLabel", companion.m149368a()).m146484c(), new C46499t.a("value", C46503v.m146498b(companion3.m147782a())).m146484c());
        __stepInput = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SortAndFilterSignalReceiver", C41062e.m123518e("SortAndFilterSignalReceiver")).m146496c(C1217p1.f6203a.m3762a()).m146494a());
        __receivers = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SortAndFilterSignalEmitter", C41062e.m123518e("SortAndFilterSignalEmitter")).m146496c(C1214o1.f6187a.m3759a()).m146494a());
        __emitters = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilterField", C41063f.m123530q("ShoppingDateField", "ShoppingDropdownField", "ShoppingMultiSelectionField", "ShoppingMultiSelectionStackedTileField", "ShoppingMultiSelectionTileField", "ShoppingMutexField", "ShoppingPillSelectionField", "ShoppingRangeField", "ShoppingRangeTextInputField", "ShoppingSelectedFiltersField", "ShoppingSelectionField", "ShoppingStepInputField", "ShoppingTabSelectionField", "ShoppingTextInputField")).m146496c(C1178c1.f6016a.m3723a()).m146494a(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("id", companion.m149368a()).m146482a("stepInputId").m146484c(), new C46499t.a("stepInput", C46503v.m146498b(vk0.INSTANCE.m161215a())).m146486e(listM123530q3).m146484c(), new C46499t.a("receivers", C46503v.m146497a(C46503v.m146498b(bl3.INSTANCE.m147859a()))).m146485d(C41062e.m123518e(new CompiledCondition("includeSortAndFilterSignals", false))).m146486e(listM123530q4).m146484c(), new C46499t.a("emitters", C46503v.m146497a(C46503v.m146498b(zk3.INSTANCE.m163445a()))).m146485d(C41062e.m123518e(new CompiledCondition("includeSortAndFilterSignals", false))).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3750a() {
        return __root;
    }
}
