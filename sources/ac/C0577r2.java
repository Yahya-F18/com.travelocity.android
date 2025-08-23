package ac;

import ac.AffiliatesCuratedTripSuccessResponseFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCuratedTripSuccessResponseFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lac/r2;", "Lma/a;", "Lac/o2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lac/o2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lac/o2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.r2 */
/* loaded from: classes12.dex */
public final class C0577r2 implements InterfaceC46460a<AffiliatesCuratedTripSuccessResponseFragment> {

    /* renamed from: a */
    @NotNull
    public static final C0577r2 f2821a = new C0577r2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "map", "impressionAnalytics", OTUXParamsKeys.OT_UX_SUMMARY, "heroCarousel", "navigationBar", C20314k.a.f69535g, "title", "location", "itinerary", "shopDetails", "moreTripsCarousel", "saveItineraryButton", "saveItineraryDialog");

    /* renamed from: c */
    public static final int f2823c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCuratedTripSuccessResponseFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesCuratedTripSuccessResponseFragment.Map map = null;
        List listFromJson = null;
        AffiliatesCuratedTripSuccessResponseFragment.Summary summary = null;
        AffiliatesCuratedTripSuccessResponseFragment.HeroCarousel heroCarousel = null;
        AffiliatesCuratedTripSuccessResponseFragment.NavigationBar navigationBar = null;
        List listFromJson2 = null;
        List listFromJson3 = null;
        AffiliatesCuratedTripSuccessResponseFragment.Location location = null;
        AffiliatesCuratedTripSuccessResponseFragment.Itinerary itinerary = null;
        AffiliatesCuratedTripSuccessResponseFragment.ShopDetails shopDetails = null;
        AffiliatesCuratedTripSuccessResponseFragment.MoreTripsCarousel moreTripsCarousel = null;
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryButton saveItineraryButton = null;
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryDialog saveItineraryDialog = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    map = (AffiliatesCuratedTripSuccessResponseFragment.Map) C46463b.m146339c(C0459c3.f2304a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C0626y2.f3049a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    summary = (AffiliatesCuratedTripSuccessResponseFragment.Summary) C46463b.m146339c(C0547n3.f2617a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    heroCarousel = (AffiliatesCuratedTripSuccessResponseFragment.HeroCarousel) C46463b.m146339c(C0619x2.f3028a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    navigationBar = (AffiliatesCuratedTripSuccessResponseFragment.NavigationBar) C46463b.m146339c(C0507i3.f2485a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C0555o3.f2727a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C0563p3.f2762a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    location = (AffiliatesCuratedTripSuccessResponseFragment.Location) C46463b.m146339c(C0443a3.f2249a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    itinerary = (AffiliatesCuratedTripSuccessResponseFragment.Itinerary) C46463b.m146339c(C0633z2.f3094a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    shopDetails = (AffiliatesCuratedTripSuccessResponseFragment.ShopDetails) C46463b.m146339c(C0539m3.f2589a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    moreTripsCarousel = (AffiliatesCuratedTripSuccessResponseFragment.MoreTripsCarousel) C46463b.m146338b(C46463b.m146339c(C0499h3.f2455a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 12:
                    saveItineraryButton = (AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryButton) C46463b.m146338b(C46463b.m146339c(C0523k3.f2537a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 13:
                    saveItineraryDialog = (AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryDialog) C46463b.m146338b(C46463b.m146339c(C0531l3.f2565a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (map == null) {
                        C46471f.m146418a(reader, "map");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (summary == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
                        throw new KotlinNothingValueException();
                    }
                    if (heroCarousel == null) {
                        C46471f.m146418a(reader, "heroCarousel");
                        throw new KotlinNothingValueException();
                    }
                    if (navigationBar == null) {
                        C46471f.m146418a(reader, "navigationBar");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, C20314k.a.f69535g);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (location == null) {
                        C46471f.m146418a(reader, "location");
                        throw new KotlinNothingValueException();
                    }
                    if (itinerary == null) {
                        C46471f.m146418a(reader, "itinerary");
                        throw new KotlinNothingValueException();
                    }
                    if (shopDetails != null) {
                        return new AffiliatesCuratedTripSuccessResponseFragment(strFromJson, map, listFromJson, summary, heroCarousel, navigationBar, listFromJson2, listFromJson3, location, itinerary, shopDetails, moreTripsCarousel, saveItineraryButton, saveItineraryDialog);
                    }
                    C46471f.m146418a(reader, "shopDetails");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCuratedTripSuccessResponseFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("map");
        C46463b.m146339c(C0459c3.f2304a, true).toJson(writer, customScalarAdapters, value.getMap());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146340d(C0626y2.f3049a, false, 1, null)).toJson(writer, customScalarAdapters, value.m1647b());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146339c(C0547n3.f2617a, true).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("heroCarousel");
        C46463b.m146339c(C0619x2.f3028a, true).toJson(writer, customScalarAdapters, value.getHeroCarousel());
        writer.mo193593r0("navigationBar");
        C46463b.m146339c(C0507i3.f2485a, true).toJson(writer, customScalarAdapters, value.getNavigationBar());
        writer.mo193593r0(C20314k.a.f69535g);
        C46463b.m146337a(C46463b.m146339c(C0555o3.f2727a, true)).toJson(writer, customScalarAdapters, value.m1657l());
        writer.mo193593r0("title");
        C46463b.m146337a(C46463b.m146339c(C0563p3.f2762a, true)).toJson(writer, customScalarAdapters, value.m1658m());
        writer.mo193593r0("location");
        C46463b.m146339c(C0443a3.f2249a, true).toJson(writer, customScalarAdapters, value.getLocation());
        writer.mo193593r0("itinerary");
        C46463b.m146339c(C0633z2.f3094a, true).toJson(writer, customScalarAdapters, value.getItinerary());
        writer.mo193593r0("shopDetails");
        C46463b.m146339c(C0539m3.f2589a, true).toJson(writer, customScalarAdapters, value.getShopDetails());
        writer.mo193593r0("moreTripsCarousel");
        C46463b.m146338b(C46463b.m146339c(C0499h3.f2455a, true)).toJson(writer, customScalarAdapters, value.getMoreTripsCarousel());
        writer.mo193593r0("saveItineraryButton");
        C46463b.m146338b(C46463b.m146339c(C0523k3.f2537a, true)).toJson(writer, customScalarAdapters, value.getSaveItineraryButton());
        writer.mo193593r0("saveItineraryDialog");
        C46463b.m146338b(C46463b.m146339c(C0531l3.f2565a, true)).toJson(writer, customScalarAdapters, value.getSaveItineraryDialog());
    }
}
