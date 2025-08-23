package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.c13;
import md0.ef1;
import md0.hy1;
import md0.k33;
import md0.kz2;
import md0.pz2;
import org.jetbrains.annotations.NotNull;
import py.C61581e;
import py.C61589g1;
import py.C61605m;

/* compiled from: PropertySummaryAmenitiesSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lty/m3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__topAmenities", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__propertyContentPreferences", "d", "__amenitiesAdaptExSuccessEvents", "e", "__amenities", PhoneLaunchActivity.TAG, "__summary", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.m3 */
/* loaded from: classes15.dex */
public final class C74461m3 {

    /* renamed from: a */
    @NotNull
    public static final C74461m3 f300962a = new C74461m3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __topAmenities;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyContentPreferences;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenitiesAdaptExSuccessEvents;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenities;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f300969h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyInfoContent", C41062e.m123518e("PropertyInfoContent")).m146496c(C61589g1.f244926a.m192302a()).m146494a());
        __topAmenities = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT, C41062e.m123518e(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT)).m146496c(C74448k2.f300886a.m234499a()).m146494a());
        __propertyContentPreferences = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingAdaptExAnalyticsEvent", C41062e.m123518e("LodgingAdaptExAnalyticsEvent")).m146496c(C61605m.f245006a.m192318a()).m146494a());
        __amenitiesAdaptExSuccessEvents = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("topAmenities", c13.INSTANCE.m148090a()).m146486e(listM123530q).m146484c(), new C46499t.a("propertyContentPreferences", pz2.INSTANCE.m155903a()).m146486e(listM123530q2).m146484c(), new C46501u.a("PropertyAmenities", C41062e.m123518e("PropertyAmenities")).m146496c(C61581e.f244836a.m192294a()).m146494a(), new C46499t.a("amenitiesAdaptExSuccessEvents", C46503v.m146497a(C46503v.m146498b(hy1.INSTANCE.m151326a()))).m146486e(listM123530q3).m146484c());
        __amenities = listM123530q4;
        C46499t.a aVar = new C46499t.a(Constants.HOTEL_FILTER_AMENITIES_KEY, kz2.INSTANCE.m152999a());
        k33.Companion companion2 = k33.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m152523b()).m146463b(new C46464b0("searchCriteria")).m146462a())).m146486e(listM123530q4).m146484c());
        __summary = listM123518e;
        __root = C41062e.m123518e(new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, companion2.m152522a()).m146486e(listM123518e).m146484c());
        f300969h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234512a() {
        return __root;
    }
}
