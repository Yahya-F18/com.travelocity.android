package y60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h60.C31442u;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.mj4;
import md0.v94;
import org.jetbrains.annotations.NotNull;
import v90.C77457l;

/* compiled from: TripsUIUnsaveTriggerSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ly60/r;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__trigger", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__dialog", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y60.r */
/* loaded from: classes16.dex */
public final class C84891r {

    /* renamed from: a */
    @NotNull
    public static final C84891r f349639a = new C84891r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f349643e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIFavoriteToggle", C41062e.m123518e("TripsUIFavoriteToggle")).m146496c(C77457l.f315015a.m243011a()).m146494a());
        __trigger = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIRemoveItemFromTripDialog", C41062e.m123518e("TripsUIRemoveItemFromTripDialog")).m146496c(C31442u.f117889a.m93597a()).m146494a());
        __dialog = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("trigger", C46503v.m146498b(v94.INSTANCE.m161074a())).m146486e(listM123530q).m146484c(), new C46499t.a("dialog", C46503v.m146498b(mj4.INSTANCE.m153884a())).m146486e(listM123530q2).m146484c());
        f349643e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m267098a() {
        return __root;
    }
}
