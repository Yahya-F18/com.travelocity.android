package c30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.cm3;
import md0.ec0;
import md0.ef1;
import md0.em3;
import md0.rl3;
import md0.vl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentPlacementSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lc30/o;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__dateStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__dateEnd", "d", "__targeting", "e", "__sponsoredContentContext", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c30.o */
/* loaded from: classes15.dex */
public final class C7463o {

    /* renamed from: a */
    @NotNull
    public static final C7463o f38571a = new C7463o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateStart;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateEnd;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __targeting;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sponsoredContentContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Date", C41062e.m123518e("Date"));
        C7460l c7460l = C7460l.f38549a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c7460l.m31333a()).m146494a());
        __dateStart = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(c7460l.m31333a()).m146494a());
        __dateEnd = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("locationResolver", vl3.INSTANCE.m161244a()).m146484c();
        bf1.Companion companion2 = bf1.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("adults", companion2.m147782a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("kids", companion2.m147782a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("destination", companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("origin", companion.m149368a()).m146484c();
        ec0.Companion companion3 = ec0.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("dateStart", companion3.m149322a()).m146486e(listM123530q).m146484c(), new C46499t.a("dateEnd", companion3.m149322a()).m146486e(listM123530q2).m146484c());
        __targeting = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("sponsoredContentId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("variant", companion.m149368a()).m146484c(), new C46499t.a("pageName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("targeting", em3.INSTANCE.m149498a()).m146486e(listM123530q3).m146484c());
        __sponsoredContentContext = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("productType", C46503v.m146498b(cm3.INSTANCE.m148401a())).m146484c(), new C46499t.a("sponsoredContentContext", C46503v.m146498b(rl3.INSTANCE.m156849a())).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m31336a() {
        return __root;
    }
}
