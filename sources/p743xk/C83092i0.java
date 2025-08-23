package p743xk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47509e3;
import md0.C50411s3;
import md0.bf1;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityOfferTicketTypeSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lxk/i0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__perTravelerPrice", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__totalPrice", "d", "__prices", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk.i0 */
/* loaded from: classes13.dex */
public final class C83092i0 {

    /* renamed from: a */
    @NotNull
    public static final C83092i0 f342967a = new C83092i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __perTravelerPrice;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalPrice;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __prices;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ActivityPrice", C41062e.m123518e("ActivityPrice"));
        C83100m0 c83100m0 = C83100m0.f343009a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c83100m0.m262309a()).m146494a());
        __perTravelerPrice = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityPrice", C41062e.m123518e("ActivityPrice")).m146496c(c83100m0.m262309a()).m146494a());
        __totalPrice = listM123530q2;
        bf1.Companion companion2 = bf1.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("selectedCount", C46503v.m146498b(companion2.m147782a())).m146484c();
        C50411s3.Companion companion3 = C50411s3.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("perTravelerPrice", C46503v.m146498b(companion3.m157105a())).m146486e(listM123530q).m146484c(), new C46499t.a("totalPrice", C46503v.m146498b(companion3.m157105a())).m146486e(listM123530q2).m146484c());
        __prices = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("minSelectableCount", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("maxSelectableCount", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("defaultSelectedCount", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("step", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("promoId", companion.m149368a()).m146484c(), new C46499t.a("restrictionText", companion.m149368a()).m146484c(), new C46499t.a("ticketKey", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("ticketSingular", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("ticketPlural", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("prices", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47509e3.INSTANCE.m149209a())))).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m262301a() {
        return __root;
    }
}
