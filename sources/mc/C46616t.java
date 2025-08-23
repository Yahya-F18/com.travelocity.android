package mc;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lc.C43556t2;
import lc.C43564u2;
import lc.C43572v2;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47140ca;
import md0.C47567ed;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;

/* compiled from: InitiateAddOrRemoveCollectionItemQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lmc/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__initiateAddOrRemoveCollectionItem", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__affiliatesCreatorTooling", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mc.t */
/* loaded from: classes12.dex */
public final class C46616t {

    /* renamed from: a */
    @NotNull
    public static final C46616t f187347a = new C46616t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __initiateAddOrRemoveCollectionItem;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliatesCreatorTooling;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f187351e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("AffiliatesInitiateAddItemToNewCollectionResponse", C41062e.m123518e("AffiliatesInitiateAddItemToNewCollectionResponse")).m146496c(C43556t2.f174358a.m136960a()).m146494a(), new C46501u.a("AffiliatesInitiateAddOrRemoveCollectionItemFailureResponse", C41062e.m123518e("AffiliatesInitiateAddOrRemoveCollectionItemFailureResponse")).m146496c(C43564u2.f174393a.m136968a()).m146494a(), new C46501u.a("AffiliatesInitiateAddOrRemoveItemByCollectionsResponse", C41062e.m123518e("AffiliatesInitiateAddOrRemoveItemByCollectionsResponse")).m146496c(C43572v2.f174447a.m136976a()).m146494a());
        __initiateAddOrRemoveCollectionItem = listM123530q;
        C46499t.a aVar = new C46499t.a("initiateAddOrRemoveCollectionItem", C46503v.m146498b(C47567ed.INSTANCE.m149338a()));
        C47140ca.Companion companion = C47140ca.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m148215e()).m146463b(new C46464b0("clientContext")).m146462a(), new C46491p.a(companion.m148216f()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q).m146484c());
        __affiliatesCreatorTooling = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("affiliatesCreatorTooling", C46503v.m146498b(companion.m148211a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160496R()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f187351e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m146851a() {
        return __root;
    }
}
