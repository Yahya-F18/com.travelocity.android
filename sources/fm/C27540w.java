package fm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.af3;
import md0.bf3;
import md0.cf3;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingProductContentSheetTabsContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lfm/w;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__tabs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onShoppingTabs", "d", "__body", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fm.w */
/* loaded from: classes14.dex */
public final class C27540w {

    /* renamed from: a */
    @NotNull
    public static final C27540w f101324a = new C27540w();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tabs;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingTabs;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f101329f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingTab", C41062e.m123518e("ShoppingTab")).m146496c(C27520c.f101216a.m81861a()).m146494a());
        __tabs = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("navType", cf3.INSTANCE.m148301a()).m146484c(), new C46499t.a("selectedTabId", companion.m149368a()).m146484c(), new C46499t.a("tabs", C46503v.m146497a(C46503v.m146498b(af3.INSTANCE.m147229a()))).m146486e(listM123530q).m146484c());
        __onShoppingTabs = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingTabs", C41062e.m123518e("ShoppingTabs")).m146496c(listM123530q2).m146494a());
        __body = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("body", C46503v.m146498b(bf3.INSTANCE.m147786a())).m146486e(listM123530q3).m146484c());
        f101329f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m81881a() {
        return __root;
    }
}
