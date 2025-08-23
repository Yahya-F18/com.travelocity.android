package n30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import m30.C46125n;
import m30.C46127p;
import m30.C46130s;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.mp3;
import md0.sp3;
import md0.tp3;
import md0.v33;
import md0.vq0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravellerSearchQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ln30/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__review", "d", "__callToAction", "e", "__theme", PhoneLaunchActivity.TAG, "__travellerSearch", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n30.b */
/* loaded from: classes15.dex */
public final class C53650b {

    /* renamed from: a */
    @NotNull
    public static final C53650b f214917a = new C53650b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __review;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __callToAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __theme;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travellerSearch;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f214924h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TravellerSearchSummary", C41062e.m123518e("TravellerSearchSummary"));
        C46130s c46130s = C46130s.f185206a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c46130s.m145494a()).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TravellerSearchSummary", C41062e.m123518e("TravellerSearchSummary")).m146496c(c46130s.m145494a()).m146494a());
        __review = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TravellerSearchDialogCTA", C41062e.m123518e("TravellerSearchDialogCTA")).m146496c(C46127p.f185183a.m145491a()).m146494a());
        __callToAction = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSThemeProvider", C41062e.m123518e("EGDSThemeProvider")).m146496c(C46125n.f185162a.m145489a()).m146494a());
        __theme = listM123530q4;
        tp3.Companion companion2 = tp3.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("content", companion2.m158716a()).m146486e(listM123530q).m146484c(), new C46499t.a(Navigation.NAV_CUSTOMER_RECOMMENDATION, companion2.m158716a()).m146486e(listM123530q2).m146484c(), new C46499t.a("callToAction", mp3.INSTANCE.m153975a()).m146486e(listM123530q3).m146484c(), new C46499t.a("theme", vq0.INSTANCE.m161330a()).m146486e(listM123530q4).m146484c(), new C46499t.a("noResultsMessage", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("disclaimerText", companion.m149368a()).m146484c());
        __travellerSearch = listM123530q5;
        C46499t.a aVar2 = new C46499t.a("travellerSearch", sp3.INSTANCE.m158134a());
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160756ja()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160770ka()).m146463b(new C46464b0("productIdentifier")).m146462a(), new C46491p.a(companion3.m160784la()).m146463b(new C46464b0("searchTerm")).m146462a())).m146486e(listM123530q5).m146484c());
        f214924h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m168262a() {
        return __root;
    }
}
