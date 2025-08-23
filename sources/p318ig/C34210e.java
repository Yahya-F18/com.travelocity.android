package p318ig;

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
import md0.ef1;
import md0.fd2;
import md0.kb2;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p290hg.C32065a;

/* compiled from: PackagesPriceDetailsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lig/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__priceDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__packageDetails", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig.e */
/* loaded from: classes13.dex */
public final class C34210e {

    /* renamed from: a */
    @NotNull
    public static final C34210e f130017a = new C34210e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packageDetails;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("MishopUIPriceDetailView", C41063f.m123530q("MishopUIPriceDetailViewFailure", "MishopUIPriceDetailViewSuccess")).m146496c(C32065a.f120511a.m94948a()).m146494a());
        __priceDetails = listM123530q;
        C46499t.a aVar = new C46499t.a("priceDetails", C46503v.m146498b(kb2.INSTANCE.m152635a()));
        fd2.Companion companion = fd2.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m149923g()).m146463b(new C46464b0("multiItemPriceToken")).m146462a(), new C46491p.a(companion.m149925i()).m146463b(new C46464b0("multiItemSessionId")).m146462a(), new C46491p.a(companion.m149926j()).m146463b(new C46464b0("shoppedProducts")).m146462a())).m146486e(listM123530q).m146484c());
        __packageDetails = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("packageDetails", C46503v.m146498b(companion.m149917a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160433M6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m101928a() {
        return __root;
    }
}
