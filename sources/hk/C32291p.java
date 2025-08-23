package hk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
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
import md0.C50912uk;
import md0.ef1;
import md0.rg3;
import md0.th1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;

/* compiled from: SmartFormPrefillSelectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lhk/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__leftIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__rightIcon", "d", "__noPrefillOption", "e", "__options", PhoneLaunchActivity.TAG, "__analyticsData", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk.p */
/* loaded from: classes13.dex */
public final class C32291p {

    /* renamed from: a */
    @NotNull
    public static final C32291p f121382a = new C32291p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leftIcon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __noPrefillOption;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsData;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f121389h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __leftIcon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __rightIcon = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("SmartFormPrefillOption", C41062e.m123518e("SmartFormPrefillOption"));
        C32290o c32290o = C32290o.f121377a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c32290o.m95619a()).m146494a());
        __noPrefillOption = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SmartFormPrefillOption", C41062e.m123518e("SmartFormPrefillOption")).m146496c(c32290o.m95619a()).m146494a());
        __options = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("fieldName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __analyticsData = listM123530q5;
        C46499t c46499tM146484c3 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c();
        th1.Companion companion2 = th1.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("leftIcon", companion2.m158586a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("listenerInputIds", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("required", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("rightIcon", companion2.m158586a()).m146486e(listM123530q2).m146484c();
        rg3.Companion companion3 = rg3.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("noPrefillOption", companion3.m156772a()).m146486e(listM123530q3).m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m156772a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("analyticsData", C50912uk.INSTANCE.m159194a()).m146486e(listM123530q5).m146484c());
        f121389h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m95620a() {
        return __root;
    }
}
