package uy;

import com.expedia.flights.shared.FlightsConstants;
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
import md0.b13;
import md0.ef1;
import md0.py1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p625ty.C74386a0;
import p625ty.C74433i;
import p625ty.C74439j;
import p625ty.C74453l1;
import p625ty.C74463n;
import p625ty.C74468n4;
import p625ty.C74475p;

/* compiled from: PropertyContentQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Luy/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__propertyInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cancellationPolicyInfo", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy.i */
/* loaded from: classes15.dex */
public final class C76797i {

    /* renamed from: a */
    @NotNull
    public static final C76797i f311590a = new C76797i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancellationPolicyInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f311594e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyInfo", C41062e.m123518e("PropertyInfo")).m146496c(C74439j.f300817a.m234490a()).m146494a(), new C46501u.a("PropertyInfo", C41062e.m123518e("PropertyInfo")).m146496c(C74433i.f300781a.m234484a()).m146494a(), new C46501u.a("PropertyInfo", C41062e.m123518e("PropertyInfo")).m146496c(C74463n.f300975a.m234514a()).m146494a(), new C46501u.a("PropertyInfo", C41062e.m123518e("PropertyInfo")).m146496c(C74453l1.f300916a.m234504a()).m146494a(), new C46501u.a("PropertyInfo", C41062e.m123518e("PropertyInfo")).m146496c(C74386a0.f300476a.m234437a()).m146494a(), new C46501u.a("PropertyInfo", C41062e.m123518e("PropertyInfo")).m146496c(C74468n4.f301007a.m234519a()).m146494a());
        __propertyInfo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCancellationPolicyInfo", C41062e.m123518e("LodgingCancellationPolicyInfo")).m146496c(C74475p.f301042a.m234526a()).m146494a());
        __cancellationPolicyInfo = listM123530q2;
        C46499t.a aVar = new C46499t.a("propertyInfo", C46503v.m146498b(b13.INSTANCE.m147575a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41063f.m123530q(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160490Q7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160504R7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion2.m160518S7()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion2.m160532T7()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q).m146484c(), new C46499t.a("cancellationPolicyInfo", py1.INSTANCE.m155889a()).m146483b(C41063f.m123530q(new C46491p.a(companion2.m160385J0()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160399K0()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion2.m160413L0()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion2.m160427M0()).m146463b(new C46464b0("searchOffer")).m146462a(), new C46491p.a(companion2.m160441N0()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q2).m146484c());
        f311594e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240595a() {
        return __root;
    }
}
