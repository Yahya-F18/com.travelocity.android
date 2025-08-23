package p670vf;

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
import md0.r81;
import md0.sd2;
import md0.ye1;
import md0.zq0;
import org.jetbrains.annotations.NotNull;
import p288he.C31910k2;

/* compiled from: AndroidPriceAlertsOptInMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lvf/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__toast", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__setFlightPriceAlertOptIn", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vf.d */
/* loaded from: classes13.dex */
public final class C77736d {

    /* renamed from: a */
    @NotNull
    public static final C77736d f317175a = new C77736d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toast;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __setFlightPriceAlertOptIn;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("EGDSToast", C41062e.m123518e("EGDSToast")).m146496c(C31910k2.f119938a.m94597a()).m146494a());
        __toast = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("optInStatus", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("toast", C46503v.m146498b(zq0.INSTANCE.m163532a())).m146486e(listM123530q).m146484c());
        __setFlightPriceAlertOptIn = listM123530q2;
        C46499t.a aVar = new C46499t.a("setFlightPriceAlertOptIn", r81.INSTANCE.m156637a());
        sd2.Companion companion = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m157822i4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m157829j4()).m146463b(new C46464b0("journeyCriteria")).m146462a(), new C46491p.a(companion.m157836k4()).m146463b(new C46464b0("lowestPrice")).m146462a(), new C46491p.a(companion.m157843l4()).m146463b(new C46464b0("optInStatus")).m146462a(), new C46491p.a(companion.m157850m4()).m146463b(new C46464b0("searchPreferences")).m146462a(), new C46491p.a(companion.m157857n4()).m146463b(new C46464b0("travelerDetails")).m146462a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m243846a() {
        return __root;
    }
}
