package c30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50217r5;
import md0.ef1;
import md0.up0;
import md0.xl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiListingAdHeadSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lc30/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__logo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__badge", "d", "__adTransparencyTrigger", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c30.i */
/* loaded from: classes15.dex */
public final class C7457i {

    /* renamed from: a */
    @NotNull
    public static final C7457i f38540a = new C7457i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __logo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adTransparencyTrigger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SponsoredContentLogo", C41062e.m123518e("SponsoredContentLogo")).m146496c(C7462n.f38565a.m31335a()).m146494a());
        __logo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C7458j.f38545a.m31331a()).m146494a());
        __badge = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AdTransparencyTrigger", C41062e.m123518e("AdTransparencyTrigger")).m146496c(C7450b.f38468a.m31323a()).m146494a());
        __adTransparencyTrigger = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("paragraph", companion.m149368a()).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("logo", xl3.INSTANCE.m162367a()).m146486e(listM123530q).m146484c(), new C46499t.a("badge", up0.INSTANCE.m159273a()).m146486e(listM123530q2).m146484c(), new C46499t.a("adTransparencyTrigger", C50217r5.INSTANCE.m156594a()).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m31330a() {
        return __root;
    }
}
