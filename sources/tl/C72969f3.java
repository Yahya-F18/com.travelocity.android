package tl;

import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarOfferCard;

/* compiled from: CarOfferCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/f3;", "Lma/a;", "Ltl/c3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/c3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/c3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.f3 */
/* loaded from: classes14.dex */
public final class C72969f3 implements InterfaceC46460a<CarOfferCard> {

    /* renamed from: a */
    @NotNull
    public static final C72969f3 f294548a = new C72969f3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "accessibilityString", "action", "vehicle", "actionableConfidenceMessages", "offerBadges", "tripsSaveItemWrapper", "priceBadges", "priceSummary", Navigation.NAV_CUSTOMER_RECOMMENDATION, OTUXParamsKeys.OT_UX_VENDOR, "tripLocations", "infositeURL", "detailsContext", "offerHeading", "multiItemPriceToken");

    /* renamed from: c */
    public static final int f294550c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0029. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarOfferCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        CarOfferCard.Action action = null;
        CarOfferCard.Vehicle vehicle = null;
        List listFromJson = null;
        List listFromJson2 = null;
        CarOfferCard.TripsSaveItemWrapper tripsSaveItemWrapper = null;
        List listFromJson3 = null;
        CarOfferCard.PriceSummary priceSummary = null;
        CarOfferCard.Review review = null;
        CarOfferCard.Vendor vendor = null;
        CarOfferCard.TripLocations tripLocations = null;
        CarOfferCard.InfositeURL infositeURL = null;
        CarOfferCard.DetailsContext detailsContext = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = strFromJson2;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                case 2:
                    str = strFromJson2;
                    action = (CarOfferCard.Action) C46463b.m146339c(C72945d3.f294467a, true).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 3:
                    str = strFromJson2;
                    vehicle = (CarOfferCard.Vehicle) C46463b.m146339c(C73136t3.f295223a, true).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 4:
                    str = strFromJson2;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C72957e3.f294512a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 5:
                    str = strFromJson2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C73029k3.f294778a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 6:
                    str2 = strFromJson;
                    str = strFromJson2;
                    tripsSaveItemWrapper = (CarOfferCard.TripsSaveItemWrapper) C46463b.m146338b(C46463b.m146340d(C73125s3.f295190a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 7:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C73053m3.f294882a, true)).fromJson(reader, customScalarAdapters);
                case 8:
                    priceSummary = (CarOfferCard.PriceSummary) C46463b.m146339c(C73065n3.f294952a, true).fromJson(reader, customScalarAdapters);
                case 9:
                    str2 = strFromJson;
                    str = strFromJson2;
                    review = (CarOfferCard.Review) C46463b.m146338b(C46463b.m146340d(C73077o3.f295024a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 10:
                    str2 = strFromJson;
                    str = strFromJson2;
                    vendor = (CarOfferCard.Vendor) C46463b.m146340d(C73147u3.f295312a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 11:
                    str2 = strFromJson;
                    str = strFromJson2;
                    tripLocations = (CarOfferCard.TripLocations) C46463b.m146340d(C73101q3.f295119a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 12:
                    str2 = strFromJson;
                    str = strFromJson2;
                    infositeURL = (CarOfferCard.InfositeURL) C46463b.m146340d(C73017j3.f294737a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 13:
                    str2 = strFromJson;
                    str = strFromJson2;
                    detailsContext = (CarOfferCard.DetailsContext) C46463b.m146340d(C72981g3.f294613a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 14:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                case 15:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "__typename");
                throw new KotlinNothingValueException();
            }
            if (action == null) {
                C46471f.m146418a(reader, "action");
                throw new KotlinNothingValueException();
            }
            if (vehicle == null) {
                C46471f.m146418a(reader, "vehicle");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "actionableConfidenceMessages");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 == null) {
                C46471f.m146418a(reader, "offerBadges");
                throw new KotlinNothingValueException();
            }
            if (listFromJson3 == null) {
                C46471f.m146418a(reader, "priceBadges");
                throw new KotlinNothingValueException();
            }
            if (priceSummary == null) {
                C46471f.m146418a(reader, "priceSummary");
                throw new KotlinNothingValueException();
            }
            if (vendor == null) {
                C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_VENDOR);
                throw new KotlinNothingValueException();
            }
            if (tripLocations == null) {
                C46471f.m146418a(reader, "tripLocations");
                throw new KotlinNothingValueException();
            }
            if (infositeURL == null) {
                C46471f.m146418a(reader, "infositeURL");
                throw new KotlinNothingValueException();
            }
            if (detailsContext != null) {
                return new CarOfferCard(strFromJson, strFromJson2, action, vehicle, listFromJson, listFromJson2, tripsSaveItemWrapper, listFromJson3, priceSummary, review, vendor, tripLocations, infositeURL, detailsContext, strFromJson3, strFromJson4);
            }
            C46471f.m146418a(reader, "detailsContext");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarOfferCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("accessibilityString");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityString());
        writer.mo193593r0("action");
        C46463b.m146339c(C72945d3.f294467a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("vehicle");
        C46463b.m146339c(C73136t3.f295223a, true).toJson(writer, customScalarAdapters, value.getVehicle());
        writer.mo193593r0("actionableConfidenceMessages");
        C46463b.m146337a(C46463b.m146339c(C72957e3.f294512a, true)).toJson(writer, customScalarAdapters, value.m229646c());
        writer.mo193593r0("offerBadges");
        C46463b.m146337a(C46463b.m146339c(C73029k3.f294778a, true)).toJson(writer, customScalarAdapters, value.m229650g());
        writer.mo193593r0("tripsSaveItemWrapper");
        C46463b.m146338b(C46463b.m146340d(C73125s3.f295190a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTripsSaveItemWrapper());
        writer.mo193593r0("priceBadges");
        C46463b.m146337a(C46463b.m146339c(C73053m3.f294882a, true)).toJson(writer, customScalarAdapters, value.m229652i());
        writer.mo193593r0("priceSummary");
        C46463b.m146339c(C73065n3.f294952a, true).toJson(writer, customScalarAdapters, value.getPriceSummary());
        writer.mo193593r0(Navigation.NAV_CUSTOMER_RECOMMENDATION);
        C46463b.m146338b(C46463b.m146340d(C73077o3.f295024a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReview());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_VENDOR);
        C46463b.m146340d(C73147u3.f295312a, false, 1, null).toJson(writer, customScalarAdapters, value.getVendor());
        writer.mo193593r0("tripLocations");
        C46463b.m146340d(C73101q3.f295119a, false, 1, null).toJson(writer, customScalarAdapters, value.getTripLocations());
        writer.mo193593r0("infositeURL");
        C46463b.m146340d(C73017j3.f294737a, false, 1, null).toJson(writer, customScalarAdapters, value.getInfositeURL());
        writer.mo193593r0("detailsContext");
        C46463b.m146340d(C72981g3.f294613a, false, 1, null).toJson(writer, customScalarAdapters, value.getDetailsContext());
        writer.mo193593r0("offerHeading");
        c46496r0.toJson(writer, customScalarAdapters, value.getOfferHeading());
        writer.mo193593r0("multiItemPriceToken");
        c46496r0.toJson(writer, customScalarAdapters, value.getMultiItemPriceToken());
    }
}
