package d30;

import c30.C7455g;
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
import md0.yl3;
import md0.zl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: MarqueesSponsoredQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ld30/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__primary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__marquees", "d", "__sponsoredContent", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d30.e */
/* loaded from: classes15.dex */
public final class C21216e {

    /* renamed from: a */
    @NotNull
    public static final C21216e f73122a = new C21216e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __marquees;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sponsoredContent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f73127f;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("SponsoredContentMarquee", C41062e.m123518e("SponsoredContentMarquee")).m146496c(C7455g.f38522a.m31328a()).m146494a());
        __primary = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(yl3.INSTANCE.m162896a())))).m146486e(listM123530q).m146484c());
        __marquees = listM123518e;
        C46499t.a aVar = new C46499t.a("marquees", zl3.INSTANCE.m163466a());
        dm3.Companion companion = dm3.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m148958o()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m148959p()).m146463b(new C46464b0("sponsoredContentContext")).m146462a())).m146486e(listM123518e).m146484c());
        __sponsoredContent = listM123518e2;
        __root = C41062e.m123518e(new C46499t.a("sponsoredContent", C46503v.m146498b(companion.m148944a())).m146486e(listM123518e2).m146484c());
        f73127f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m62355a() {
        return __root;
    }
}
