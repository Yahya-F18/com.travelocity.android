package l50;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.dk0;
import md0.ef1;
import md0.g84;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIClickstreamAnalyticsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ll50/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__event", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clickstreamEvent", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l50.b */
/* loaded from: classes16.dex */
public final class C42997b {

    /* renamed from: a */
    @NotNull
    public static final C42997b f171405a = new C42997b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __event;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickstreamEvent;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f171409e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent")).m146496c(C42996a.f171402a.m135617a()).m146494a());
        __event = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIEGClickstreamEvent", C41062e.m123518e("TripsUIEGClickstreamEvent")).m146496c(C42998c.f171410a.m135619a()).m146494a());
        __clickstreamEvent = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(dk0.INSTANCE.m148885a())).m146482a("deprecatedEvent").m146486e(listM123530q).m146484c(), new C46499t.a("clickstreamEvent", C46503v.m146498b(g84.INSTANCE.m150400a())).m146486e(listM123530q2).m146484c(), new C46499t.a("payload", C51324wk.INSTANCE.m161773a()).m146484c());
        f171409e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m135618a() {
        return __root;
    }
}
