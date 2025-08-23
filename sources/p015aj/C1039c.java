package p015aj;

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
import org.jetbrains.annotations.NotNull;
import p288he.C31937r1;
import p288he.C31952v0;

/* compiled from: ProductBadgeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Laj/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onEGDSLoyaltyBadge", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onEGDSStandardBadge", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aj.c */
/* loaded from: classes13.dex */
public final class C1039c {

    /* renamed from: a */
    @NotNull
    public static final C1039c f5567a = new C1039c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSLoyaltyBadge;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSStandardBadge;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f5571e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSLoyaltyBadge", C41062e.m123518e("EGDSLoyaltyBadge")).m146496c(C31952v0.f120101a.m94639a()).m146494a());
        __onEGDSLoyaltyBadge = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __onEGDSStandardBadge = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSLoyaltyBadge", C41062e.m123518e("EGDSLoyaltyBadge")).m146496c(listM123530q).m146494a(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(listM123530q2).m146494a());
        f5571e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3401a() {
        return __root;
    }
}
