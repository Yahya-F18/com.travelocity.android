package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a53;
import md0.ef1;
import md0.jz2;
import md0.l50;
import org.jetbrains.annotations.NotNull;
import p016ak.C1176c;

/* compiled from: PropertyLocationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lty/b3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__address", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__parentRegion", "d", "__coordinates", "e", "__multiCityRegion", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.b3 */
/* loaded from: classes15.dex */
public final class C74395b3 {

    /* renamed from: a */
    @NotNull
    public static final C74395b3 f300519a = new C74395b3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __address;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __parentRegion;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __coordinates;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiCityRegion;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f300525g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("addressLine", companion.m149368a()).m146484c(), new C46499t.a("city", companion.m149368a()).m146484c(), new C46499t.a("province", companion.m149368a()).m146484c(), new C46499t.a("countryCode", companion.m149368a()).m146484c(), new C46499t.a("firstAddressLine", companion.m149368a()).m146484c(), new C46499t.a("secondAddressLine", companion.m149368a()).m146484c());
        __address = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c());
        __parentRegion = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Coordinates", C41062e.m123518e("Coordinates")).m146496c(C1176c.f6008a.m3721a()).m146494a());
        __coordinates = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __multiCityRegion = listM123518e2;
        C46499t c46499tM146484c = new C46499t.a(PlaceTypes.ADDRESS, jz2.INSTANCE.m152424a()).m146486e(listM123530q).m146484c();
        a53.Companion companion2 = a53.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("parentRegion", companion2.m147092a()).m146486e(listM123518e).m146484c(), new C46499t.a("coordinates", l50.INSTANCE.m153105a()).m146486e(listM123530q2).m146484c(), new C46499t.a("multiCityRegion", companion2.m147092a()).m146486e(listM123518e2).m146484c());
        f300525g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234446a() {
        return __root;
    }
}
