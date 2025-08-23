package p266gc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C49250mi;
import md0.ef1;
import md0.k04;
import org.jetbrains.annotations.NotNull;
import t30.C71480h4;

/* compiled from: AffiliatesTripsSaveItemFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lgc/b0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__tripsSaveItem", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__saveTripItemAction", "d", "__removeTripItemAction", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc.b0 */
/* loaded from: classes12.dex */
public final class C29283b0 {

    /* renamed from: a */
    @NotNull
    public static final C29283b0 f109148a = new C29283b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsSaveItem;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveTripItemAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __removeTripItemAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f109153f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSaveItem", C41062e.m123518e("TripsSaveItem")).m146496c(C71480h4.f286462a.m223365a()).m146494a());
        __tripsSaveItem = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesSaveTripItemAction", C41062e.m123518e("AffiliatesSaveTripItemAction")).m146496c(C29312q.f109287a.m87210a()).m146494a());
        __saveTripItemAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesRemoveTripItemAction", C41062e.m123518e("AffiliatesRemoveTripItemAction")).m146496c(C29310p.f109277a.m87208a()).m146494a());
        __removeTripItemAction = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("tripsSaveItem", C46503v.m146498b(k04.INSTANCE.m152472a())).m146486e(listM123530q).m146484c();
        C49250mi.Companion companion2 = C49250mi.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("saveTripItemAction", C46503v.m146498b(companion2.m153862a())).m146486e(listM123530q2).m146484c(), new C46499t.a("removeTripItemAction", C46503v.m146498b(companion2.m153862a())).m146486e(listM123530q3).m146484c());
        f109153f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m87181a() {
        return __root;
    }
}
