package p645ul;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47871fv;
import md0.C48507ix;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PickupRequirementSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lul/s0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cardRequirement", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__licenseRequirement", "d", "__pickUpRequirementAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul.s0 */
/* loaded from: classes14.dex */
public final class C75922s0 {

    /* renamed from: a */
    @NotNull
    public static final C75922s0 f307621a = new C75922s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardRequirement;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __licenseRequirement;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pickUpRequirementAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f307626f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("CarPickupRequirementInfo", C41062e.m123518e("CarPickupRequirementInfo"));
        C75900h0 c75900h0 = C75900h0.f307462a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c75900h0.m237890a()).m146494a());
        __cardRequirement = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPickupRequirementInfo", C41062e.m123518e("CarPickupRequirementInfo")).m146496c(c75900h0.m237890a()).m146494a());
        __licenseRequirement = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAnalytics", C41062e.m123518e("CarAnalytics")).m146496c(C75889c.f307401a.m237879a()).m146494a());
        __pickUpRequirementAnalytics = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c();
        C48507ix.Companion companion2 = C48507ix.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("cardRequirement", C46503v.m146498b(companion2.m151834a())).m146486e(listM123530q).m146484c(), new C46499t.a("licenseRequirement", C46503v.m146498b(companion2.m151834a())).m146486e(listM123530q2).m146484c(), new C46499t.a("pickUpRequirementAnalytics", C46503v.m146498b(C47871fv.INSTANCE.m150174a())).m146486e(listM123530q3).m146484c());
        f307626f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m237912a() {
        return __root;
    }
}
