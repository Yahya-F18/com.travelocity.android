package sy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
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
import md0.el3;
import md0.v13;
import nd0.C54156et;
import nd0.C54927zp;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.Offer;

/* compiled from: OfferImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/wb;", "Lma/a;", "Lsy/ca;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/ca;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/ca;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.wb */
/* loaded from: classes15.dex */
public final class C71062wb implements InterfaceC46460a<Offer> {

    /* renamed from: a */
    @NotNull
    public static final C71062wb f284825a = new C71062wb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "availability", "cancellationPolicy", "dealMarker", "deposit", "depositPolicies", "etpModalPolicies", "dynamicRateRule", "fees", "mandatoryFees", "noCreditCard", "offerBookButton", "paymentModel", "priceBreakDownSummary", "pricePresentation", "pricePresentationDialog", "pointsApplied", AppsFlyerConstants.PRICE, "priceAfterLoyaltyPointsApplied", "pricingScheme", "propertyNaturalKeys", "roomTypeId", "showTotalPrice", "sourceType", "totalPriceMessage", "lodgingPrepareCheckout");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x003d. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Offer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout;
        Boolean bool;
        Offer.Availability availability;
        Offer.Action action;
        Boolean bool2;
        Boolean bool3;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Offer.Action action2 = null;
        Offer.Availability availability2 = null;
        Offer.CancellationPolicy cancellationPolicy = null;
        String strFromJson = null;
        Offer.Deposit deposit = null;
        List listFromJson = null;
        List list = null;
        Offer.DynamicRateRule dynamicRateRule = null;
        List listFromJson2 = null;
        Offer.MandatoryFees mandatoryFees = null;
        Offer.OfferBookButton offerBookButton = null;
        v13 v13Var = null;
        Offer.PriceBreakDownSummary priceBreakDownSummary = null;
        Offer.PricePresentation pricePresentation = null;
        Offer.PricePresentationDialog pricePresentationDialog = null;
        String strFromJson2 = null;
        Offer.Price price = null;
        Offer.PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied = null;
        Offer.PricingScheme pricingScheme = null;
        List listFromJson3 = null;
        String strFromJson3 = null;
        Boolean boolFromJson2 = null;
        el3 el3Var = null;
        String strFromJson4 = null;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    action2 = (Offer.Action) C46463b.m146338b(C46463b.m146339c(C70655lb.f283109a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = boolFromJson;
                    availability2 = availability2;
                case 1:
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    availability2 = (Offer.Availability) C46463b.m146338b(C46463b.m146340d(C70692mb.f283212a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = boolFromJson;
                    action2 = action2;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 2:
                    bool = boolFromJson;
                    availability = availability2;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    action = action2;
                    cancellationPolicy = (Offer.CancellationPolicy) C46463b.m146338b(C46463b.m146340d(C70729nb.f283409a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    action2 = action;
                    availability2 = availability;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 3:
                    availability = availability2;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    availability2 = availability;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 4:
                    bool = boolFromJson;
                    availability = availability2;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    action = action2;
                    deposit = (Offer.Deposit) C46463b.m146338b(C46463b.m146340d(C70840qb.f284007a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    action2 = action;
                    availability2 = availability;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 5:
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 6:
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 7:
                    bool = boolFromJson;
                    availability = availability2;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    action = action2;
                    dynamicRateRule = (Offer.DynamicRateRule) C46463b.m146338b(C46463b.m146340d(C70877rb.f284192a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    action2 = action;
                    availability2 = availability;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 8:
                    bool = boolFromJson;
                    availability = availability2;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    action = action2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C70914sb.f284337a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    action2 = action;
                    availability2 = availability;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 9:
                    bool = boolFromJson;
                    availability = availability2;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    action = action2;
                    mandatoryFees = (Offer.MandatoryFees) C46463b.m146338b(C46463b.m146340d(C71025vb.f284721a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    action2 = action;
                    availability2 = availability;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 10:
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 11:
                    bool2 = boolFromJson;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    offerBookButton = (Offer.OfferBookButton) C46463b.m146338b(C46463b.m146339c(C71099xb.f284957a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 12:
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    v13Var = (v13) C46463b.m146338b(C54927zp.f217327a).fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 13:
                    bool2 = boolFromJson;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    priceBreakDownSummary = (Offer.PriceBreakDownSummary) C46463b.m146338b(C46463b.m146339c(C70284bc.f281558a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 14:
                    bool2 = boolFromJson;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    pricePresentation = (Offer.PricePresentation) C46463b.m146338b(C46463b.m146339c(C70320cc.f281746a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 15:
                    bool2 = boolFromJson;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    pricePresentationDialog = (Offer.PricePresentationDialog) C46463b.m146338b(C46463b.m146339c(C70357dc.f281878a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 16:
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 17:
                    bool2 = boolFromJson;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    price = (Offer.Price) C46463b.m146338b(C46463b.m146339c(C71173zb.f285198a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 18:
                    bool = boolFromJson;
                    availability = availability2;
                    lodgingPrepareCheckout = lodgingPrepareCheckout3;
                    action = action2;
                    priceAfterLoyaltyPointsApplied = (Offer.PriceAfterLoyaltyPointsApplied) C46463b.m146338b(C46463b.m146340d(C70246ac.f281406a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    action2 = action;
                    availability2 = availability;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 19:
                    bool = boolFromJson;
                    availability = availability2;
                    Offer.LodgingPrepareCheckout lodgingPrepareCheckout4 = lodgingPrepareCheckout3;
                    action = action2;
                    lodgingPrepareCheckout = lodgingPrepareCheckout4;
                    pricingScheme = (Offer.PricingScheme) C46463b.m146338b(C46463b.m146340d(C70394ec.f281990a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    action2 = action;
                    availability2 = availability;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout;
                case 20:
                    bool3 = boolFromJson;
                    lodgingPrepareCheckout2 = lodgingPrepareCheckout3;
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C70431fc.f282101a, true)).fromJson(reader, customScalarAdapters);
                    action2 = action2;
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout2;
                    boolFromJson = bool3;
                case 21:
                    bool3 = boolFromJson;
                    lodgingPrepareCheckout2 = lodgingPrepareCheckout3;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout2;
                    boolFromJson = bool3;
                case 22:
                    bool3 = boolFromJson;
                    lodgingPrepareCheckout2 = lodgingPrepareCheckout3;
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout2;
                    boolFromJson = bool3;
                case ConnectionResult.API_DISABLED /* 23 */:
                    bool3 = boolFromJson;
                    lodgingPrepareCheckout2 = lodgingPrepareCheckout3;
                    el3Var = (el3) C46463b.m146338b(C54156et.f216547a).fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout2;
                    boolFromJson = bool3;
                case 24:
                    bool3 = boolFromJson;
                    lodgingPrepareCheckout2 = lodgingPrepareCheckout3;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    lodgingPrepareCheckout3 = lodgingPrepareCheckout2;
                    boolFromJson = bool3;
                case 25:
                    boolFromJson = boolFromJson;
                    action2 = action2;
                    availability2 = availability2;
                    lodgingPrepareCheckout3 = (Offer.LodgingPrepareCheckout) C46463b.m146338b(C46463b.m146340d(C70988ub.f284575a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            Boolean bool4 = boolFromJson;
            if (listFromJson == null) {
                C46471f.m146418a(reader, "depositPolicies");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 == null) {
                C46471f.m146418a(reader, "fees");
                throw new KotlinNothingValueException();
            }
            if (bool4 == null) {
                C46471f.m146418a(reader, "noCreditCard");
                throw new KotlinNothingValueException();
            }
            boolean zBooleanValue = bool4.booleanValue();
            if (listFromJson3 != null) {
                return new Offer(action2, availability2, cancellationPolicy, strFromJson, deposit, listFromJson, list, dynamicRateRule, listFromJson2, mandatoryFees, zBooleanValue, offerBookButton, v13Var, priceBreakDownSummary, pricePresentation, pricePresentationDialog, strFromJson2, price, priceAfterLoyaltyPointsApplied, pricingScheme, listFromJson3, strFromJson3, boolFromJson2, el3Var, strFromJson4, lodgingPrepareCheckout3);
            }
            C46471f.m146418a(reader, "propertyNaturalKeys");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull Offer value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C70655lb.f283109a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("availability");
        C46463b.m146338b(C46463b.m146340d(C70692mb.f283212a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAvailability());
        writer.mo193593r0("cancellationPolicy");
        C46463b.m146338b(C46463b.m146340d(C70729nb.f283409a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCancellationPolicy());
        writer.mo193593r0("dealMarker");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDealMarker());
        writer.mo193593r0("deposit");
        C46463b.m146338b(C46463b.m146340d(C70840qb.f284007a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDeposit());
        writer.mo193593r0("depositPolicies");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m219420f());
        writer.mo193593r0("etpModalPolicies");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m219422h());
        writer.mo193593r0("dynamicRateRule");
        C46463b.m146338b(C46463b.m146340d(C70877rb.f284192a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDynamicRateRule());
        writer.mo193593r0("fees");
        C46463b.m146337a(C46463b.m146340d(C70914sb.f284337a, false, 1, null)).toJson(writer, customScalarAdapters, value.m219423i());
        writer.mo193593r0("mandatoryFees");
        C46463b.m146338b(C46463b.m146340d(C71025vb.f284721a, false, 1, null)).toJson(writer, customScalarAdapters, value.getMandatoryFees());
        writer.mo193593r0("noCreditCard");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getNoCreditCard()));
        writer.mo193593r0("offerBookButton");
        C46463b.m146338b(C46463b.m146339c(C71099xb.f284957a, true)).toJson(writer, customScalarAdapters, value.getOfferBookButton());
        writer.mo193593r0("paymentModel");
        C46463b.m146338b(C54927zp.f217327a).toJson(writer, customScalarAdapters, value.getPaymentModel());
        writer.mo193593r0("priceBreakDownSummary");
        C46463b.m146338b(C46463b.m146339c(C70284bc.f281558a, true)).toJson(writer, customScalarAdapters, value.getPriceBreakDownSummary());
        writer.mo193593r0("pricePresentation");
        C46463b.m146338b(C46463b.m146339c(C70320cc.f281746a, true)).toJson(writer, customScalarAdapters, value.getPricePresentation());
        writer.mo193593r0("pricePresentationDialog");
        C46463b.m146338b(C46463b.m146339c(C70357dc.f281878a, true)).toJson(writer, customScalarAdapters, value.getPricePresentationDialog());
        writer.mo193593r0("pointsApplied");
        c46496r0.toJson(writer, customScalarAdapters, value.getPointsApplied());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146338b(C46463b.m146339c(C71173zb.f285198a, true)).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("priceAfterLoyaltyPointsApplied");
        C46463b.m146338b(C46463b.m146340d(C70246ac.f281406a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPriceAfterLoyaltyPointsApplied());
        writer.mo193593r0("pricingScheme");
        C46463b.m146338b(C46463b.m146340d(C70394ec.f281990a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPricingScheme());
        writer.mo193593r0("propertyNaturalKeys");
        C46463b.m146337a(C46463b.m146339c(C70431fc.f282101a, true)).toJson(writer, customScalarAdapters, value.m219436v());
        writer.mo193593r0("roomTypeId");
        c46496r0.toJson(writer, customScalarAdapters, value.getRoomTypeId());
        writer.mo193593r0("showTotalPrice");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getShowTotalPrice());
        writer.mo193593r0("sourceType");
        C46463b.m146338b(C54156et.f216547a).toJson(writer, customScalarAdapters, value.getSourceType());
        writer.mo193593r0("totalPriceMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getTotalPriceMessage());
        writer.mo193593r0("lodgingPrepareCheckout");
        C46463b.m146338b(C46463b.m146340d(C70988ub.f284575a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLodgingPrepareCheckout());
    }
}
