package cl;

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
import md0.c12;
import md0.ef1;
import md0.ig2;
import md0.nf3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p555qx.C63337a;

/* compiled from: PriceAffirmMessagingQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcl/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__installmentPlan", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__singleUnitOffer", "d", "__propertyOffers", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cl.a */
/* loaded from: classes13.dex */
public final class C8351a {

    /* renamed from: a */
    @NotNull
    public static final C8351a f42694a = new C8351a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __installmentPlan;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __singleUnitOffer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyOffers;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f42699f;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("LodgingInstallmentPlan", C41062e.m123518e("LodgingInstallmentPlan")).m146496c(C63337a.f252485a.m197000a()).m146494a());
        __installmentPlan = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("installmentPlan", c12.INSTANCE.m148088a()).m146486e(listM123530q).m146484c());
        __singleUnitOffer = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("singleUnitOffer", nf3.INSTANCE.m154393a()).m146486e(listM123518e).m146484c());
        __propertyOffers = listM123518e2;
        C46499t.a aVar = new C46499t.a("propertyOffers", ig2.INSTANCE.m151610a());
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160546U7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160588X7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion.m160614Z7()).m146463b(new C46464b0("propertySearchCriteriaInput")).m146462a())).m146486e(listM123518e2).m146484c());
        f42699f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m34215a() {
        return __root;
    }
}
