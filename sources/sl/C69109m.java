package sl;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p579rl.CarDetailQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDetailQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/m;", "Lma/a;", "Lrl/a$m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/a$m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/a$m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.m */
/* loaded from: classes14.dex */
public final class C69109m implements InterfaceC46460a<CarDetailQuery.CarDetail> {

    /* renamed from: a */
    @NotNull
    public static final C69109m f277127a = new C69109m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("reviewsSummary", "deal", "easeCancel", "oneKeyDetails", "priceAlert", "saleUnlocked", "dropOffCharge", "vehicle", OTUXParamsKeys.OT_UX_VENDOR, "rentalLocations", "tripsSaveItemWrapper", "promotions", "inclusionsDetail", "availableAccessories", "importantInfo", "actionableConfidenceMessages", "pairConfidenceMessages", "paymentReassuranceMessage", "additionalBenefits", "priceDetails", "priceSummary", "reserveAction", "shareFeedbackAction", "loyaltyInfo", "variantsSummary", "carSearchLink", "offerBadges", "detailSummary", "onlineCheckInInfo", "skipTheCounterInfo", "enhancedCleanlinessInfo", "rentalProtectionInfo", CarConstants.CAR_OFFER_TOKEN, "directFeedbackListing");

    /* renamed from: c */
    public static final int f277129c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x004d. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailQuery.CarDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        CarDetailQuery.DirectFeedbackListing directFeedbackListing;
        CarDetailQuery.Deal deal;
        CarDetailQuery.ReviewsSummary reviewsSummary;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarDetailQuery.ReviewsSummary reviewsSummary2 = null;
        CarDetailQuery.Deal deal2 = null;
        CarDetailQuery.EaseCancel easeCancel = null;
        CarDetailQuery.OneKeyDetails oneKeyDetails = null;
        CarDetailQuery.PriceAlert priceAlert = null;
        CarDetailQuery.SaleUnlocked saleUnlocked = null;
        CarDetailQuery.DropOffCharge dropOffCharge = null;
        CarDetailQuery.Vehicle vehicle = null;
        CarDetailQuery.Vendor vendor = null;
        CarDetailQuery.RentalLocations rentalLocations = null;
        CarDetailQuery.TripsSaveItemWrapper tripsSaveItemWrapper = null;
        List listFromJson = null;
        CarDetailQuery.InclusionsDetail inclusionsDetail = null;
        CarDetailQuery.AvailableAccessories availableAccessories = null;
        CarDetailQuery.ImportantInfo importantInfo = null;
        List listFromJson2 = null;
        List list = null;
        CarDetailQuery.PaymentReassuranceMessage paymentReassuranceMessage = null;
        CarDetailQuery.AdditionalBenefits additionalBenefits = null;
        CarDetailQuery.PriceDetails priceDetails = null;
        CarDetailQuery.PriceSummary priceSummary = null;
        CarDetailQuery.ReserveAction reserveAction = null;
        CarDetailQuery.ShareFeedbackAction shareFeedbackAction = null;
        List list2 = null;
        CarDetailQuery.VariantsSummary variantsSummary = null;
        CarDetailQuery.CarSearchLink carSearchLink = null;
        List list3 = null;
        CarDetailQuery.DetailSummary detailSummary = null;
        CarDetailQuery.OnlineCheckInInfo onlineCheckInInfo = null;
        CarDetailQuery.SkipTheCounterInfo skipTheCounterInfo = null;
        CarDetailQuery.EnhancedCleanlinessInfo enhancedCleanlinessInfo = null;
        CarDetailQuery.RentalProtectionInfo rentalProtectionInfo = null;
        String strFromJson = null;
        CarDetailQuery.DirectFeedbackListing directFeedbackListing2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    reviewsSummary2 = (CarDetailQuery.ReviewsSummary) C46463b.m146338b(C46463b.m146340d(C69082h2.f277046a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    deal2 = deal2;
                case 1:
                    directFeedbackListing = directFeedbackListing2;
                    deal2 = (CarDetailQuery.Deal) C46463b.m146338b(C46463b.m146339c(C69151t.f277253a, true)).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 2:
                    directFeedbackListing = directFeedbackListing2;
                    easeCancel = (CarDetailQuery.EaseCancel) C46463b.m146338b(C46463b.m146339c(C69067f0.f277003a, true)).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 3:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    oneKeyDetails = (CarDetailQuery.OneKeyDetails) C46463b.m146338b(C46463b.m146340d(C69087i1.f277061a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 4:
                    directFeedbackListing = directFeedbackListing2;
                    priceAlert = (CarDetailQuery.PriceAlert) C46463b.m146338b(C46463b.m146339c(C69159u1.f277277a, true)).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 5:
                    directFeedbackListing = directFeedbackListing2;
                    saleUnlocked = (CarDetailQuery.SaleUnlocked) C46463b.m146338b(C46463b.m146339c(C69094j2.f277082a, true)).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 6:
                    directFeedbackListing = directFeedbackListing2;
                    dropOffCharge = (CarDetailQuery.DropOffCharge) C46463b.m146338b(C46463b.m146339c(C69046c0.f276940a, true)).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 7:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    vehicle = (CarDetailQuery.Vehicle) C46463b.m146338b(C46463b.m146340d(C69172w2.f277316a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 8:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    vendor = (CarDetailQuery.Vendor) C46463b.m146340d(C69178x2.f277334a, false, 1, null).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 9:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    rentalLocations = (CarDetailQuery.RentalLocations) C46463b.m146340d(C69034a2.f276904a, false, 1, null).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 10:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    tripsSaveItemWrapper = (CarDetailQuery.TripsSaveItemWrapper) C46463b.m146338b(C46463b.m146340d(C69148s2.f277244a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 11:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C69183y1.f277349a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 12:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    inclusionsDetail = (CarDetailQuery.InclusionsDetail) C46463b.m146338b(C46463b.m146340d(C69182y0.f277346a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 13:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    availableAccessories = (CarDetailQuery.AvailableAccessories) C46463b.m146338b(C46463b.m146340d(C69085i.f277055a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 14:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    importantInfo = (CarDetailQuery.ImportantInfo) C46463b.m146340d(C69164v0.f277292a, false, 1, null).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 15:
                    directFeedbackListing = directFeedbackListing2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C69038b.f276916a, true)).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 16:
                    directFeedbackListing = directFeedbackListing2;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69099k1.f277097a, true))).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 17:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    paymentReassuranceMessage = (CarDetailQuery.PaymentReassuranceMessage) C46463b.m146338b(C46463b.m146340d(C69111m1.f277133a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 18:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    additionalBenefits = (CarDetailQuery.AdditionalBenefits) C46463b.m146338b(C46463b.m146340d(C69045c.f276937a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 19:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    priceDetails = (CarDetailQuery.PriceDetails) C46463b.m146338b(C46463b.m146340d(C69165v1.f277295a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 20:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    priceSummary = (CarDetailQuery.PriceSummary) C46463b.m146340d(C69177x1.f277331a, false, 1, null).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 21:
                    directFeedbackListing = directFeedbackListing2;
                    reserveAction = (CarDetailQuery.ReserveAction) C46463b.m146339c(C69055d2.f276967a, true).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 22:
                    directFeedbackListing = directFeedbackListing2;
                    shareFeedbackAction = (CarDetailQuery.ShareFeedbackAction) C46463b.m146338b(C46463b.m146339c(C69106l2.f277118a, true)).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case ConnectionResult.API_DISABLED /* 23 */:
                    directFeedbackListing = directFeedbackListing2;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69061e1.f276985a, true))).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 24:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    variantsSummary = (CarDetailQuery.VariantsSummary) C46463b.m146338b(C46463b.m146340d(C69166v2.f277298a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 25:
                    directFeedbackListing = directFeedbackListing2;
                    carSearchLink = (CarDetailQuery.CarSearchLink) C46463b.m146338b(C46463b.m146339c(C69121o.f277163a, true)).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    directFeedbackListing = directFeedbackListing2;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69081h1.f277043a, true))).fromJson(reader, customScalarAdapters);
                    directFeedbackListing2 = directFeedbackListing;
                case 27:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    detailSummary = (CarDetailQuery.DetailSummary) C46463b.m146340d(C69157u.f277271a, false, 1, null).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    onlineCheckInInfo = (CarDetailQuery.OnlineCheckInInfo) C46463b.m146338b(C46463b.m146340d(C69093j1.f277079a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 29:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    skipTheCounterInfo = (CarDetailQuery.SkipTheCounterInfo) C46463b.m146338b(C46463b.m146340d(C69112m2.f277136a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 30:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    enhancedCleanlinessInfo = (CarDetailQuery.EnhancedCleanlinessInfo) C46463b.m146338b(C46463b.m146340d(C69074g0.f277022a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 31:
                    deal = deal2;
                    directFeedbackListing = directFeedbackListing2;
                    reviewsSummary = reviewsSummary2;
                    rentalProtectionInfo = (CarDetailQuery.RentalProtectionInfo) C46463b.m146338b(C46463b.m146340d(C69048c2.f276946a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    reviewsSummary2 = reviewsSummary;
                    deal2 = deal;
                    directFeedbackListing2 = directFeedbackListing;
                case 32:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    deal2 = deal2;
                    directFeedbackListing2 = directFeedbackListing2;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    reviewsSummary2 = reviewsSummary2;
                    deal2 = deal2;
                    directFeedbackListing2 = (CarDetailQuery.DirectFeedbackListing) C46463b.m146338b(C46463b.m146340d(C69181y.f277343a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            if (vendor == null) {
                C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_VENDOR);
                throw new KotlinNothingValueException();
            }
            if (rentalLocations == null) {
                C46471f.m146418a(reader, "rentalLocations");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "promotions");
                throw new KotlinNothingValueException();
            }
            if (importantInfo == null) {
                C46471f.m146418a(reader, "importantInfo");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 == null) {
                C46471f.m146418a(reader, "actionableConfidenceMessages");
                throw new KotlinNothingValueException();
            }
            if (priceSummary == null) {
                C46471f.m146418a(reader, "priceSummary");
                throw new KotlinNothingValueException();
            }
            if (reserveAction == null) {
                C46471f.m146418a(reader, "reserveAction");
                throw new KotlinNothingValueException();
            }
            if (detailSummary != null) {
                return new CarDetailQuery.CarDetail(reviewsSummary2, deal2, easeCancel, oneKeyDetails, priceAlert, saleUnlocked, dropOffCharge, vehicle, vendor, rentalLocations, tripsSaveItemWrapper, listFromJson, inclusionsDetail, availableAccessories, importantInfo, listFromJson2, list, paymentReassuranceMessage, additionalBenefits, priceDetails, priceSummary, reserveAction, shareFeedbackAction, list2, variantsSummary, carSearchLink, list3, detailSummary, onlineCheckInInfo, skipTheCounterInfo, enhancedCleanlinessInfo, rentalProtectionInfo, strFromJson, directFeedbackListing2);
            }
            C46471f.m146418a(reader, "detailSummary");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailQuery.CarDetail value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("reviewsSummary");
        C46463b.m146338b(C46463b.m146340d(C69082h2.f277046a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewsSummary());
        writer.mo193593r0("deal");
        C46463b.m146338b(C46463b.m146339c(C69151t.f277253a, true)).toJson(writer, customScalarAdapters, value.getDeal());
        writer.mo193593r0("easeCancel");
        C46463b.m146338b(C46463b.m146339c(C69067f0.f277003a, true)).toJson(writer, customScalarAdapters, value.getEaseCancel());
        writer.mo193593r0("oneKeyDetails");
        C46463b.m146338b(C46463b.m146340d(C69087i1.f277061a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOneKeyDetails());
        writer.mo193593r0("priceAlert");
        C46463b.m146338b(C46463b.m146339c(C69159u1.f277277a, true)).toJson(writer, customScalarAdapters, value.getPriceAlert());
        writer.mo193593r0("saleUnlocked");
        C46463b.m146338b(C46463b.m146339c(C69094j2.f277082a, true)).toJson(writer, customScalarAdapters, value.getSaleUnlocked());
        writer.mo193593r0("dropOffCharge");
        C46463b.m146338b(C46463b.m146339c(C69046c0.f276940a, true)).toJson(writer, customScalarAdapters, value.getDropOffCharge());
        writer.mo193593r0("vehicle");
        C46463b.m146338b(C46463b.m146340d(C69172w2.f277316a, false, 1, null)).toJson(writer, customScalarAdapters, value.getVehicle());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_VENDOR);
        C46463b.m146340d(C69178x2.f277334a, false, 1, null).toJson(writer, customScalarAdapters, value.getVendor());
        writer.mo193593r0("rentalLocations");
        C46463b.m146340d(C69034a2.f276904a, false, 1, null).toJson(writer, customScalarAdapters, value.getRentalLocations());
        writer.mo193593r0("tripsSaveItemWrapper");
        C46463b.m146338b(C46463b.m146340d(C69148s2.f277244a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTripsSaveItemWrapper());
        writer.mo193593r0("promotions");
        C46463b.m146337a(C46463b.m146340d(C69183y1.f277349a, false, 1, null)).toJson(writer, customScalarAdapters, value.m205490w());
        writer.mo193593r0("inclusionsDetail");
        C46463b.m146338b(C46463b.m146340d(C69182y0.f277346a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInclusionsDetail());
        writer.mo193593r0("availableAccessories");
        C46463b.m146338b(C46463b.m146340d(C69085i.f277055a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAvailableAccessories());
        writer.mo193593r0("importantInfo");
        C46463b.m146340d(C69164v0.f277292a, false, 1, null).toJson(writer, customScalarAdapters, value.getImportantInfo());
        writer.mo193593r0("actionableConfidenceMessages");
        C46463b.m146337a(C46463b.m146339c(C69038b.f276916a, true)).toJson(writer, customScalarAdapters, value.m205468a());
        writer.mo193593r0("pairConfidenceMessages");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69099k1.f277097a, true))).toJson(writer, customScalarAdapters, value.m205485r());
        writer.mo193593r0("paymentReassuranceMessage");
        C46463b.m146338b(C46463b.m146340d(C69111m1.f277133a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPaymentReassuranceMessage());
        writer.mo193593r0("additionalBenefits");
        C46463b.m146338b(C46463b.m146340d(C69045c.f276937a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAdditionalBenefits());
        writer.mo193593r0("priceDetails");
        C46463b.m146338b(C46463b.m146340d(C69165v1.f277295a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPriceDetails());
        writer.mo193593r0("priceSummary");
        C46463b.m146340d(C69177x1.f277331a, false, 1, null).toJson(writer, customScalarAdapters, value.getPriceSummary());
        writer.mo193593r0("reserveAction");
        C46463b.m146339c(C69055d2.f276967a, true).toJson(writer, customScalarAdapters, value.getReserveAction());
        writer.mo193593r0("shareFeedbackAction");
        C46463b.m146338b(C46463b.m146339c(C69106l2.f277118a, true)).toJson(writer, customScalarAdapters, value.getShareFeedbackAction());
        writer.mo193593r0("loyaltyInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69061e1.f276985a, true))).toJson(writer, customScalarAdapters, value.m205481n());
        writer.mo193593r0("variantsSummary");
        C46463b.m146338b(C46463b.m146340d(C69166v2.f277298a, false, 1, null)).toJson(writer, customScalarAdapters, value.getVariantsSummary());
        writer.mo193593r0("carSearchLink");
        C46463b.m146338b(C46463b.m146339c(C69121o.f277163a, true)).toJson(writer, customScalarAdapters, value.getCarSearchLink());
        writer.mo193593r0("offerBadges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C69081h1.f277043a, true))).toJson(writer, customScalarAdapters, value.m205482o());
        writer.mo193593r0("detailSummary");
        C46463b.m146340d(C69157u.f277271a, false, 1, null).toJson(writer, customScalarAdapters, value.getDetailSummary());
        writer.mo193593r0("onlineCheckInInfo");
        C46463b.m146338b(C46463b.m146340d(C69093j1.f277079a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOnlineCheckInInfo());
        writer.mo193593r0("skipTheCounterInfo");
        C46463b.m146338b(C46463b.m146340d(C69112m2.f277136a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSkipTheCounterInfo());
        writer.mo193593r0("enhancedCleanlinessInfo");
        C46463b.m146338b(C46463b.m146340d(C69074g0.f277022a, false, 1, null)).toJson(writer, customScalarAdapters, value.getEnhancedCleanlinessInfo());
        writer.mo193593r0("rentalProtectionInfo");
        C46463b.m146338b(C46463b.m146340d(C69048c2.f276946a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRentalProtectionInfo());
        writer.mo193593r0(CarConstants.CAR_OFFER_TOKEN);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getCarOfferToken());
        writer.mo193593r0("directFeedbackListing");
        C46463b.m146338b(C46463b.m146340d(C69181y.f277343a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDirectFeedbackListing());
    }
}
