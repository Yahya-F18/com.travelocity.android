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
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p625ty.C74437i3;

/* compiled from: PropertyReportingQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Luy/m;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__propertyInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy.m */
/* loaded from: classes15.dex */
public final class C76801m {

    /* renamed from: a */
    @NotNull
    public static final C76801m f311608a = new C76801m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f311611d;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146482a("propertyId").m146484c(), new C46501u.a("PropertyInfo", C41062e.m123518e("PropertyInfo")).m146496c(C74437i3.f300798a.m234488a()).m146494a());
        __propertyInfo = listM123530q;
        C46499t.a aVar = new C46499t.a("propertyInfo", C46503v.m146498b(b13.INSTANCE.m147575a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160490Q7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160504R7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion2.m160532T7()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q).m146484c());
        f311611d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240599a() {
        return __root;
    }
}
