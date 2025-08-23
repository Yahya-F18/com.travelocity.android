package p454nt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.i40;
import md0.k40;
import md0.o40;
import md0.v33;
import mt.C53142m;
import mt.C53144o;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContactUsOptionSelectionQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lnt/f;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__options", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onContactOptionsSheet", "d", "__contactUsOptionsView", "e", "__contactUsOptions", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nt.f */
/* loaded from: classes14.dex */
public final class C56011f {

    /* renamed from: a */
    @NotNull
    public static final C56011f f222356a = new C56011f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onContactOptionsSheet;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contactUsOptionsView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contactUsOptions;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f222362g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ContactUsOption", C41062e.m123518e("ContactUsOption")).m146496c(C53144o.f213099a.m166783a()).m146494a());
        __options = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(i40.INSTANCE.m151430a())))).m146486e(listM123530q).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subheading", C46503v.m146498b(companion.m149368a())).m146484c());
        __onContactOptionsSheet = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ContactOptionsSheet", C41062e.m123518e("ContactOptionsSheet")).m146496c(listM123530q2).m146494a(), new C46501u.a("ContactUsErrorView", C41062e.m123518e("ContactUsErrorView")).m146496c(C53142m.f213087a.m166781a()).m146494a());
        __contactUsOptionsView = listM123530q3;
        C46499t.a aVar = new C46499t.a("contactUsOptionsView", C46503v.m146498b(k40.INSTANCE.m152536a()));
        o40.Companion companion2 = o40.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m154835b()).m146463b(C41077t.m123594n(TuplesKt.m122991a("category", new C46464b0("category")), TuplesKt.m122991a(CancelUrlParams.intent, new C46464b0(CancelUrlParams.intent)), TuplesKt.m122991a("itineraryNumber", new C46464b0("itineraryNumber")), TuplesKt.m122991a("phoneNumber", new C46464b0("phoneNumber")))).m146462a())).m146486e(listM123530q3).m146484c());
        __contactUsOptions = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("contactUsOptions", C46503v.m146498b(companion2.m154834a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160568W1()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f222362g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174801a() {
        return __root;
    }
}
