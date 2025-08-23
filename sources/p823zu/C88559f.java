package p823zu;

import com.appsflyer.AdRevenueScheme;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lu.C45361n0;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.lv1;
import md0.ot1;
import md0.uv1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p493ou.C58388y;

/* compiled from: UpfunnelInsurtechShoppingQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lzu/f;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__module", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__pageLevelInfo", "d", "__insurtechShopping", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zu.f */
/* loaded from: classes15.dex */
public final class C88559f {

    /* renamed from: a */
    @NotNull
    public static final C88559f f366490a = new C88559f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __module;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pageLevelInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __insurtechShopping;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f366495f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechShoppingModule", C41062e.m123518e("InsurtechShoppingModule")).m146496c(C58388y.f232338a.m182656a()).m146494a());
        __module = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechPageLevelInfo", C41062e.m123518e("InsurtechPageLevelInfo")).m146496c(C45361n0.f182239a.m143138a()).m146494a());
        __pageLevelInfo = listM123530q2;
        C46499t.a aVar = new C46499t.a("module", lv1.INSTANCE.m153498a());
        uv1.Companion companion2 = uv1.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m159395b()).m146463b(new C46464b0("insurtechViewType")).m146462a())).m146486e(listM123530q).m146484c(), new C46499t.a("pageLevelInfo", ot1.INSTANCE.m155206a()).m146486e(listM123530q2).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __insurtechShopping = listM123530q3;
        C46499t.a aVar2 = new C46499t.a("insurtechShopping", C46503v.m146498b(companion2.m159394a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160639b5()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160681e5()).m146463b(new C46464b0(AdRevenueScheme.PLACEMENT)).m146462a(), new C46491p.a(companion3.m160695f5()).m146463b(new C46464b0("shoppingCriteria")).m146462a())).m146486e(listM123530q3).m146484c());
        f366495f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m278451a() {
        return __root;
    }
}
