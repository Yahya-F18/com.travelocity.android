package v90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.he4;
import md0.yg4;
import org.jetbrains.annotations.NotNull;
import y50.C84854c;

/* compiled from: TripsUIItineraryCardMenuSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lv90/c0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__items", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__menu", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v90.c0 */
/* loaded from: classes16.dex */
public final class C77440c0 {

    /* renamed from: a */
    @NotNull
    public static final C77440c0 f314927a = new C77440c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __menu;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f314931e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemCardMenuItemRefreshItineraryItem", C41062e.m123518e("TripsUIItemCardMenuItemRefreshItineraryItem")).m146496c(C77441d.f314932a.m242995a()).m146494a(), new C46501u.a("TripsUIItemCardMenuItemRemoveItemFromItinerary", C41062e.m123518e("TripsUIItemCardMenuItemRemoveItemFromItinerary")).m146496c(C77443e.f314941a.m242997a()).m146494a(), new C46501u.a("TripsUIItemCardMenuItemUnSaveItemFromItinerary", C41062e.m123518e("TripsUIItemCardMenuItemUnSaveItemFromItinerary")).m146496c(C77486z0.f315160a.m243040a()).m146494a(), new C46501u.a("TripsUIItemCardMenuItemEditNote", C41062e.m123518e("TripsUIItemCardMenuItemEditNote")).m146496c(C77461n.f315036a.m243015a()).m146494a(), new C46501u.a("TripsUIItemCardMenuItemDeleteNote", C41062e.m123518e("TripsUIItemCardMenuItemDeleteNote")).m146496c(C77435a.f314906a.m242989a()).m146494a());
        __items = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIMenu", C41062e.m123518e("TripsUIMenu")).m146496c(C84854c.f349460a.m267051a()).m146494a());
        __menu = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(he4.INSTANCE.m151029a())))).m146486e(listM123530q).m146484c(), new C46499t.a("menu", C46503v.m146498b(yg4.INSTANCE.m162832a())).m146486e(listM123530q2).m146484c());
        f314931e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m242994a() {
        return __root;
    }
}
