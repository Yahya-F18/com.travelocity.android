package tv;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import ma.CompiledCondition;
import md0.a10;
import md0.ef1;
import md0.f33;
import md0.fx0;
import md0.ok0;
import md0.sr0;
import md0.t82;
import md0.th1;
import md0.v33;
import md0.xq4;
import md0.y23;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43663n;
import p553qv.C63231l;
import py.C61585f0;

/* compiled from: PropertySearchMapQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Ltv/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__icon", "d", "__onUIPrimaryButton", "e", "__action", PhoneLaunchActivity.TAG, "__mapToolbar", "g", "__onEGDSBasicMap", "h", "__map", "i", "__dynamicMap", "j", "__onLodgingCard", "k", "__onPropertySearchListingsOverfilteredCard", "l", "__propertySearchListings", "m", "__onPropertySearchResults", "n", "__propertySearch", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv.a */
/* loaded from: classes15.dex */
public final class C74192a {

    /* renamed from: a */
    @NotNull
    public static final C74192a f299788a = new C74192a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUIPrimaryButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapToolbar;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSBasicMap;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dynamicMap;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLodgingCard;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPropertySearchListingsOverfilteredCard;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertySearchListings;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPropertySearchResults;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertySearch;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: p */
    public static final int f299803p;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123518e).m146484c());
        __onUIPrimaryButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(listM123530q2).m146494a());
        __action = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion.m149368a()).m146484c());
        __mapToolbar = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicMap", C41062e.m123518e("EGDSBasicMap")).m146496c(C43663n.f174827a.m137099a()).m146494a());
        __onEGDSBasicMap = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicMap", C41062e.m123518e("EGDSBasicMap")).m146496c(listM123530q5).m146494a());
        __map = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("action", xq4.INSTANCE.m162441a()).m146486e(listM123530q3).m146484c(), new C46499t.a("mapToolbar", t82.INSTANCE.m158464a()).m146485d(C41062e.m123518e(new CompiledCondition("includeListingCards", false))).m146486e(listM123530q4).m146484c(), new C46499t.a("map", ok0.INSTANCE.m155079a()).m146486e(listM123530q6).m146484c(), new C46499t.a("filterPlacement", fx0.INSTANCE.m150207a()).m146484c());
        __dynamicMap = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCard", C41062e.m123518e("LodgingCard")).m146496c(C61585f0.f244887a.m192298a()).m146494a());
        __onLodgingCard = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertySearchListingsOverfilteredCard", C41062e.m123518e("PropertySearchListingsOverfilteredCard")).m146496c(C63231l.f252138a.m196622a()).m146494a());
        __onPropertySearchListingsOverfilteredCard = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCard", C41062e.m123518e("LodgingCard")).m146496c(listM123530q8).m146494a(), new C46501u.a("PropertySearchListingsOverfilteredCard", C41062e.m123518e("PropertySearchListingsOverfilteredCard")).m146496c(listM123530q9).m146494a());
        __propertySearchListings = listM123530q10;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("propertySearchListings", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(y23.INSTANCE.m162626a())))).m146486e(listM123530q10).m146484c());
        __onPropertySearchResults = listM123518e2;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("dynamicMap", sr0.INSTANCE.m158157a()).m146486e(listM123530q7).m146484c(), new C46501u.a("PropertySearchResults", C41062e.m123518e("PropertySearchResults")).m146495b(C41062e.m123518e(new CompiledCondition("includeDeferredListings", false))).m146496c(listM123518e2).m146494a());
        __propertySearch = listM123530q11;
        C46499t.a aVar = new C46499t.a(PropertySearchQuery.OPERATION_NAME, C46503v.m146498b(f33.INSTANCE.m149757a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160796m8()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160810n8()).m146463b(new C46464b0("criteria")).m146462a(), new C46491p.a(companion2.m160824o8()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion2.m160838p8()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion2.m160852q8()).m146463b(new C46464b0("filters")).m146462a(), new C46491p.a(companion2.m160866r8()).m146463b(new C46464b0("marketing")).m146462a(), new C46491p.a(companion2.m160880s8()).m146463b(new C46464b0("productShoppingCriteriaInput")).m146462a(), new C46491p.a(companion2.m160894t8()).m146463b(new C46464b0("propertyShopOptions")).m146462a(), new C46491p.a(companion2.m160908u8()).m146463b(new C46464b0("returnPropertyType")).m146462a(), new C46491p.a(companion2.m160922v8()).m146463b(new C46464b0(ShareLogConstants.ROOMS)).m146462a(), new C46491p.a(companion2.m160950x8()).m146463b(new C46464b0("searchPagination")).m146462a(), new C46491p.a(companion2.m160964y8()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion2.m160978z8()).m146463b(new C46464b0(Constants.HOTEL_FILTER_SORT_KEY)).m146462a())).m146486e(listM123530q11).m146484c());
        f299803p = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m233871a() {
        return __root;
    }
}
