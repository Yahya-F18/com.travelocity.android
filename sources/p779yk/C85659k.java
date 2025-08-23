package p779yk;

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
import md0.C51211w1;
import md0.C51635y2;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p743xk.C83087g1;

/* compiled from: OfferDetailsLazyQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lyk/k;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__offerComponent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__activityInfo", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk.k */
/* loaded from: classes13.dex */
public final class C85659k {

    /* renamed from: a */
    @NotNull
    public static final C85659k f353386a = new C85659k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offerComponent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("ActivityOfferDetailsCard", C41062e.m123518e("ActivityOfferDetailsCard")).m146496c(C83087g1.f342919a.m262296a()).m146494a());
        __offerComponent = listM123530q;
        C46499t.a aVar = new C46499t.a("offerComponent", C46503v.m146498b(C51635y2.INSTANCE.m162618a()));
        C51211w1.Companion companion = C51211w1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m161506b()).m146463b(new C46464b0("offerId")).m146462a(), new C46491p.a(companion.m161507c()).m146463b(new C46464b0("selectedDate")).m146462a())).m146486e(listM123530q).m146484c());
        __activityInfo = listM123518e;
        C46499t.a aVar2 = new C46499t.a("activityInfo", C46503v.m146498b(companion.m161505a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160885t()).m146463b(new C46464b0("activityId")).m146462a(), new C46491p.a(companion2.m160899u()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160913v()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion2.m160927w()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion2.m160941x()).m146463b(new C46464b0("detailsViewOptions")).m146462a(), new C46491p.a(companion2.m160955y()).m146463b(new C46464b0("offerFilters")).m146462a(), new C46491p.a(companion2.m160258A()).m146463b(new C46464b0("selectedOffers")).m146462a(), new C46491p.a(companion2.m160272B()).m146463b(new C46464b0("shoppingPath")).m146462a())).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m269082a() {
        return __root;
    }
}
