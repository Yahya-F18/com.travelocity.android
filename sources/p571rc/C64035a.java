package p571rc;

import com.expedia.cars.utils.ReqResponseLog;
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
import md0.C49039lh;
import md0.C49454nh;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p534qc.C62189b;

/* compiled from: AffiliatesToolboxMenuQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lrc/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__affiliatesToolboxMenu", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__affiliatesToolbox", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rc.a */
/* loaded from: classes12.dex */
public final class C64035a {

    /* renamed from: a */
    @NotNull
    public static final C64035a f255364a = new C64035a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliatesToolboxMenu;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliatesToolbox;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f255368e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("AffiliatesToolboxMenuResponse", C41063f.m123530q("AffiliatesToolboxMenuFailureResponse", "AffiliatesToolboxMenuSuccessResponse")).m146496c(C62189b.f247522a.m193763a()).m146494a());
        __affiliatesToolboxMenu = listM123530q;
        C46499t.a aVar = new C46499t.a("affiliatesToolboxMenu", C46503v.m146498b(C49039lh.INSTANCE.m153271a()));
        C49454nh.Companion companion = C49454nh.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion.m154411b()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q).m146484c());
        __affiliatesToolbox = listM123518e;
        C46499t.a aVar2 = new C46499t.a("affiliatesToolbox", C46503v.m146498b(companion.m154410a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160634b0()).m146463b(new C46464b0("clientContext")).m146462a(), new C46491p.a(companion2.m160648c0()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f255368e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m199164a() {
        return __root;
    }
}
