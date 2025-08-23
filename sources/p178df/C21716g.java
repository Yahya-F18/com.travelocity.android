package p178df;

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
import md0.wr1;
import md0.wt1;
import md0.zu1;
import org.jetbrains.annotations.NotNull;
import p493ou.C58367d;

/* compiled from: InsurtechPostBookModuleSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ldf/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__sections", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__views", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: df.g */
/* loaded from: classes13.dex */
public final class C21716g {

    /* renamed from: a */
    @NotNull
    public static final C21716g f75165a = new C21716g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sections;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __views;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f75170f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechSectionDetail", C41062e.m123518e("InsurtechSectionDetail")).m146496c(C21720k.f75192a.m63803a()).m146494a());
        __sections = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechClickstreamAnalyticsData", C41062e.m123518e("InsurtechClickstreamAnalyticsData")).m146496c(C58367d.f232234a.m182635a()).m146494a());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("id", companion.m149368a()).m146484c(), new C46499t.a("type", companion.m149368a()).m146484c(), new C46499t.a("sections", C46503v.m146497a(C46503v.m146498b(zu1.INSTANCE.m163604a()))).m146486e(listM123530q).m146484c(), new C46499t.a("analytics", C46503v.m146497a(C46503v.m146498b(wr1.INSTANCE.m161881a()))).m146486e(listM123530q2).m146484c());
        __views = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("id", companion.m149368a()).m146484c(), new C46499t.a("views", C46503v.m146497a(C46503v.m146498b(wt1.INSTANCE.m161909a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("selectedView", companion.m149368a()).m146484c());
        f75170f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m63799a() {
        return __root;
    }
}
