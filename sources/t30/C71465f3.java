package t30;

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
import md0.jv3;
import md0.qr4;
import md0.u00;
import md0.vp4;
import md0.yu3;
import md0.zs0;
import md0.zy4;
import org.jetbrains.annotations.NotNull;
import p405le.C43641c;

/* compiled from: TripsNavigateToViewActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lt30/f3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__essentialInfoItem", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__viewFilter", "d", "__clickstreamAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.f3 */
/* loaded from: classes16.dex */
public final class C71465f3 {

    /* renamed from: a */
    @NotNull
    public static final C71465f3 f286401a = new C71465f3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __essentialInfoItem;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewFilter;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickstreamAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("itemId", C46503v.m146498b(companion.m149368a())).m146484c());
        __essentialInfoItem = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("filter", C46503v.m146498b(companion.m149368a())).m146484c());
        __viewFilter = listM123518e2;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClickstreamAnalytics", C41062e.m123518e("ClickstreamAnalytics")).m146496c(C43641c.f174759a.m137077a()).m146494a());
        __clickstreamAnalytics = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("essentialInfoItem", zs0.INSTANCE.m163562a()).m146486e(listM123518e).m146484c(), new C46499t.a("inviteId", companion.m149368a()).m146484c(), new C46499t.a("tripItemId", companion.m149368a()).m146484c(), new C46499t.a("tripViewId", companion.m149368a()).m146484c(), new C46499t.a("viewFilter", jv3.INSTANCE.m152366a()).m146486e(listM123518e2).m146484c(), new C46499t.a("viewType", C46503v.m146498b(vp4.INSTANCE.m161325a())).m146484c(), new C46499t.a("viewUrl", qr4.INSTANCE.m156363a()).m146484c(), new C46499t.a("updateHistory", zy4.INSTANCE.m163677a()).m146484c(), new C46499t.a("displayMode", C46503v.m146498b(yu3.INSTANCE.m163065a())).m146484c(), new C46499t.a("clickstreamAnalytics", u00.INSTANCE.m158870a()).m146486e(listM123530q).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223350a() {
        return __root;
    }
}
