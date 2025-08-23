package p318ig;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.cb3;
import md0.ef1;
import md0.od2;
import md0.pa2;
import md0.pd2;
import md0.qd2;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p016ak.C1192h0;
import p790yw.C86228j;

/* compiled from: MultiItemShoppingMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lig/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__shoppingContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__onMultiItemSearchContextCreatedResponse", "e", "__content", PhoneLaunchActivity.TAG, "__onMultiItemSearchContextErrorResponse", "g", "__initiate", "h", "__multiItemShopping", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig.c */
/* loaded from: classes13.dex */
public final class C34208c {

    /* renamed from: a */
    @NotNull
    public static final C34208c f129996a = new C34208c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemSearchContextCreatedResponse;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemSearchContextErrorResponse;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __initiate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItemShopping;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(C1192h0.f6081a.m3737a()).m146494a());
        __shoppingContext = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, C46503v.m146498b(cb3.INSTANCE.m148242a())).m146486e(listM123530q).m146484c());
        __action = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("action", C46503v.m146498b(qd2.INSTANCE.m156152a())).m146486e(listM123518e).m146484c());
        __onMultiItemSearchContextCreatedResponse = listM123518e2;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIEmptyStateError", C41062e.m123518e("MishopUIEmptyStateError")).m146496c(C86228j.f355920a.m270703a()).m146494a());
        __content = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("content", pa2.INSTANCE.m155500a()).m146486e(listM123530q2).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c());
        __onMultiItemSearchContextErrorResponse = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MultiItemSearchContextCreatedResponse", C41062e.m123518e("MultiItemSearchContextCreatedResponse")).m146496c(listM123518e2).m146494a(), new C46501u.a("MultiItemSearchContextErrorResponse", C41062e.m123518e("MultiItemSearchContextErrorResponse")).m146496c(listM123530q3).m146494a());
        __initiate = listM123530q4;
        C46499t.a aVar = new C46499t.a("initiate", C46503v.m146498b(od2.INSTANCE.m154985a()));
        pd2.Companion companion2 = pd2.INSTANCE;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m155581l()).m146463b(new C46464b0("searchContext")).m146462a())).m146486e(listM123530q4).m146484c());
        __multiItemShopping = listM123518e3;
        __root = C41062e.m123518e(new C46499t.a("multiItemShopping", C46503v.m146498b(companion2.m155570a())).m146483b(C41062e.m123518e(new C46491p.a(sd2.INSTANCE.m157633F2()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m101926a() {
        return __root;
    }
}
