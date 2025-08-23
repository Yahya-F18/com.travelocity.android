package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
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
import md0.b13;
import md0.d03;
import md0.e03;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AmenitiesSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lty/n;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__amenities", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__propertyContentSectionGroups", "d", "__amenities1", "e", "__propertyContentSectionGroups1", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.n */
/* loaded from: classes15.dex */
public final class C74463n {

    /* renamed from: a */
    @NotNull
    public static final C74463n f300975a = new C74463n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenities;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyContentSectionGroups;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenities1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyContentSectionGroups1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f300981g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("PropertyContentSectionGroup", C41062e.m123518e("PropertyContentSectionGroup"));
        C74430h2 c74430h2 = C74430h2.f300743a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c74430h2.m234481a()).m146494a());
        __amenities = listM123530q;
        d03.Companion companion2 = d03.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(Constants.HOTEL_FILTER_AMENITIES_KEY, companion2.m148624a()).m146486e(listM123530q).m146484c());
        __propertyContentSectionGroups = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyContentSectionGroup", C41062e.m123518e("PropertyContentSectionGroup")).m146496c(c74430h2.m234481a()).m146494a());
        __amenities1 = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(Constants.HOTEL_FILTER_AMENITIES_KEY, companion2.m148624a()).m146486e(listM123530q2).m146484c());
        __propertyContentSectionGroups1 = listM123518e2;
        e03.Companion companion3 = e03.INSTANCE;
        C46499t.a aVarM146482a = new C46499t.a("propertyContentSectionGroups", C46503v.m146498b(companion3.m149163a())).m146482a("amenitiesSummary");
        b13.Companion companion4 = b13.INSTANCE;
        __root = C41063f.m123530q(aVarM146482a.m146483b(C41063f.m123530q(new C46491p.a(companion4.m147578d()).m146463b("SUMMARY").m146462a(), new C46491p.a(companion4.m147581g()).m146463b(new C46464b0("searchCriteria")).m146462a())).m146486e(listM123518e).m146484c(), new C46499t.a("propertyContentSectionGroups", C46503v.m146498b(companion3.m149163a())).m146482a("detailedAmenitiesContent").m146483b(C41063f.m123530q(new C46491p.a(companion4.m147578d()).m146463b("DETAILED").m146462a(), new C46491p.a(companion4.m147581g()).m146463b(new C46464b0("searchCriteria")).m146462a())).m146486e(listM123518e2).m146484c());
        f300981g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234514a() {
        return __root;
    }
}
