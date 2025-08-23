package vb0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f60.C26431c;
import f60.C26434f;
import f60.C26435g;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.nd4;
import md0.tw3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItemsSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lvb0/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cards", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__actionArea", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb0.b */
/* loaded from: classes16.dex */
public final class C77526b {

    /* renamed from: a */
    @NotNull
    public static final C77526b f316104a = new C77526b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionArea;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f316108e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsPlannedItemCard", C41062e.m123518e("TripsPlannedItemCard")).m146496c(C26431c.f96372a.m78621a()).m146494a(), new C46501u.a("TripsUIBookedItemCard", C41062e.m123518e("TripsUIBookedItemCard")).m146496c(C26434f.f96401a.m78624a()).m146494a(), new C46501u.a("TripsUICanceledItemCard", C41062e.m123518e("TripsUICanceledItemCard")).m146496c(C26435g.f96415a.m78625a()).m146494a());
        __cards = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemsSectionActionArea", C41062e.m123518e("TripsUIItemsSectionActionArea")).m146496c(C77532h.f316136a.m243270a()).m146494a());
        __actionArea = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(tw3.INSTANCE.m158816a())))).m146486e(listM123530q).m146484c(), new C46499t.a("actionArea", nd4.INSTANCE.m154357a()).m146486e(listM123530q2).m146484c());
        f316108e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m243264a() {
        return __root;
    }
}
