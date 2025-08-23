package p016ak;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import je.C36540a;
import je.C36553n;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.C49480nm;
import md0.a10;
import md0.bl3;
import md0.df3;
import md0.ef1;
import md0.hq4;
import md0.ne3;
import md0.th1;
import md0.zk3;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43680x;

/* compiled from: ShoppingTextInputFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lak/m1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__typeaheadInfo", "d", "__icon", "e", "__analytics", PhoneLaunchActivity.TAG, "__multiSelections", "g", "__autoSuggest", "h", "__receivers", "i", "__emitters", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.m1 */
/* loaded from: classes13.dex */
public final class C1208m1 {

    /* renamed from: a */
    @NotNull
    public static final C1208m1 f6158a = new C1208m1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __typeaheadInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiSelections;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __autoSuggest;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __receivers;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __emitters;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilterAction", C41062e.m123518e("ShoppingSortAndFilterAction")).m146496c(C1172a1.f5975a.m3717a()).m146494a());
        __action = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TypeaheadInfo", C41062e.m123518e("TypeaheadInfo")).m146496c(C36553n.f140197a.m109188a()).m146494a());
        __typeaheadInfo = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", companion.m149368a()).m146484c());
        __multiSelections = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AutoSuggestInfo", C41062e.m123518e("AutoSuggestInfo")).m146496c(C36540a.f140150a.m109175a()).m146494a());
        __autoSuggest = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SortAndFilterSignalReceiver", C41062e.m123518e("SortAndFilterSignalReceiver")).m146496c(C1217p1.f6203a.m3762a()).m146494a());
        __receivers = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SortAndFilterSignalEmitter", C41062e.m123518e("SortAndFilterSignalEmitter")).m146496c(C1214o1.f6187a.m3759a()).m146494a());
        __emitters = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilterField", C41063f.m123530q("ShoppingDateField", "ShoppingDropdownField", "ShoppingMultiSelectionField", "ShoppingMultiSelectionStackedTileField", "ShoppingMultiSelectionTileField", "ShoppingMutexField", "ShoppingPillSelectionField", "ShoppingRangeField", "ShoppingRangeTextInputField", "ShoppingSelectedFiltersField", "ShoppingSelectionField", "ShoppingStepInputField", "ShoppingTabSelectionField", "ShoppingTextInputField")).m146496c(C1178c1.f6016a.m3723a()).m146494a(), new C46499t.a("action", ne3.INSTANCE.m154367a()).m146486e(listM123530q).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("placeholder", companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("secondary", companion.m149368a()).m146484c(), new C46499t.a("selected", companion.m149368a()).m146484c(), new C46499t.a("typeaheadInfo", hq4.INSTANCE.m151202a()).m146486e(listM123530q2).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q3).m146484c(), new C46499t.a("analytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q4).m146484c(), new C46499t.a("multiSelections", C46503v.m146497a(C46503v.m146498b(df3.INSTANCE.m148831a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("autoSuggest", C49480nm.INSTANCE.m154477a()).m146486e(listM123530q6).m146484c(), new C46499t.a("receivers", C46503v.m146497a(C46503v.m146498b(bl3.INSTANCE.m147859a()))).m146482a("textInputReceivers").m146485d(C41062e.m123518e(new CompiledCondition("includeSortAndFilterSignals", false))).m146486e(listM123530q7).m146484c(), new C46499t.a("emitters", C46503v.m146497a(C46503v.m146498b(zk3.INSTANCE.m163445a()))).m146482a("textInputEmitters").m146485d(C41062e.m123518e(new CompiledCondition("includeSortAndFilterSignals", false))).m146486e(listM123530q8).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3753a() {
        return __root;
    }
}
