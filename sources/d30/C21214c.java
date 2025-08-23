package d30;

import c30.C7453e;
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
import md0.dm3;
import md0.ef1;
import md0.pl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: BrandResultsListingFlightsAdQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ld30/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__brandResultListingFlights", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__sponsoredContent", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d30.c */
/* loaded from: classes15.dex */
public final class C21214c {

    /* renamed from: a */
    @NotNull
    public static final C21214c f73112a = new C21214c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __brandResultListingFlights;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sponsoredContent;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f73116e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SponsoredContentBrandResultListingFlights", C41062e.m123518e("SponsoredContentBrandResultListingFlights")).m146496c(C7453e.f38503a.m31326a()).m146494a());
        __brandResultListingFlights = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t.a aVar = new C46499t.a("brandResultListingFlights", pl3.INSTANCE.m155704a());
        dm3.Companion companion2 = dm3.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m148948e()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m148949f()).m146463b(new C46464b0("sponsoredContentContext")).m146462a())).m146486e(listM123530q).m146484c());
        __sponsoredContent = listM123530q2;
        __root = C41062e.m123518e(new C46499t.a("sponsoredContent", C46503v.m146498b(companion2.m148944a())).m146486e(listM123530q2).m146484c());
        f73116e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m62353a() {
        return __root;
    }
}
