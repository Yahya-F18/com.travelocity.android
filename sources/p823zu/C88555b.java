package p823zu;

import com.appsflyer.AdRevenueScheme;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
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
import md0.cs1;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p493ou.C58362a;

/* compiled from: InsurtechConfirmationPageQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lzu/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onInsurtechBasicConfirmationModule", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__insurtechConfirmationPage", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zu.b */
/* loaded from: classes15.dex */
public final class C88555b {

    /* renamed from: a */
    @NotNull
    public static final C88555b f366469a = new C88555b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onInsurtechBasicConfirmationModule;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __insurtechConfirmationPage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f366473e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechBasicConfirmationModule", C41062e.m123518e("InsurtechBasicConfirmationModule")).m146496c(C58362a.f232209a.m182630a()).m146494a());
        __onInsurtechBasicConfirmationModule = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechBasicConfirmationModule", C41062e.m123518e("InsurtechBasicConfirmationModule")).m146496c(listM123530q).m146494a());
        __insurtechConfirmationPage = listM123530q2;
        C46499t.a aVar = new C46499t.a("insurtechConfirmationPage", C46503v.m146498b(cs1.INSTANCE.m148490a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160417L4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160431M4()).m146463b(new C46464b0(Key.METADATA)).m146462a(), new C46491p.a(companion2.m160445N4()).m146463b(new C46464b0(AdRevenueScheme.PLACEMENT)).m146462a(), new C46491p.a(companion2.m160459O4()).m146463b(new C46464b0("transactionCriteria")).m146462a())).m146486e(listM123530q2).m146484c());
        f366473e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m278447a() {
        return __root;
    }
}
