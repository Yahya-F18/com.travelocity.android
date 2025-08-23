package hk;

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
import md0.eo0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormSelectInputSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lhk/v;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__options", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analyticsData", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk.v */
/* loaded from: classes13.dex */
public final class C32297v {

    /* renamed from: a */
    @NotNull
    public static final C32297v f121413a = new C32297v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsData;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f121417e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SmartFormSelectInputOption", C41062e.m123518e("SmartFormSelectInputOption")).m146496c(C32296u.f121410a.m95625a()).m146494a());
        __options = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("fieldName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __analyticsData = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("inputId", C46503v.m146498b(companion.m149368a())).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("disabled", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146482a("selectLabel").m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(eo0.INSTANCE.m149516a())))).m146486e(listM123530q).m146484c(), new C46499t.a("required", C46503v.m146498b(companion2.m162790a())).m146482a("selectRequired").m146484c(), new C46499t.a("analyticsData", C50912uk.INSTANCE.m159194a()).m146486e(listM123530q2).m146484c());
        f121417e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m95626a() {
        return __root;
    }
}
