package p714wr;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p714wr.FlightsStandardOffer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsStandardOfferImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/pf;", "Lma/a;", "Lwr/cf;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/cf;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/cf;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.pf */
/* loaded from: classes14.dex */
public final class C80586pf implements InterfaceC46460a<FlightsStandardOffer> {

    /* renamed from: a */
    @NotNull
    public static final C80586pf f333139a = new C80586pf();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("pinnedOfferMessage", "journeyContinuationId", "journeys", "priceDisplay", "pricingInformation", "badgesList", "flightsOfferAnalytics", "onClickAnalyticsList", "accessibilityMessage", "offerIdentifier", "sponsoredAirline", "offerInfoLink", "sponsoredUpsell", "flightsShoppingOfferContent");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsStandardOffer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        FlightsStandardOffer.PriceDisplay priceDisplay = null;
        FlightsStandardOffer.PricingInformation pricingInformation = null;
        List list = null;
        FlightsStandardOffer.FlightsOfferAnalytics flightsOfferAnalytics = null;
        List listFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        FlightsStandardOffer.SponsoredAirline sponsoredAirline = null;
        FlightsStandardOffer.OfferInfoLink offerInfoLink = null;
        FlightsStandardOffer.SponsoredUpsell sponsoredUpsell = null;
        FlightsStandardOffer.FlightsShoppingOfferContent flightsShoppingOfferContent = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 2:
                    str = strFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C80670tf.f333439a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    priceDisplay = (FlightsStandardOffer.PriceDisplay) C46463b.m146338b(C46463b.m146339c(C80336dg.f332220a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = strFromJson;
                    pricingInformation = (FlightsStandardOffer.PricingInformation) C46463b.m146340d(C80378fg.f332409a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80398gf.f332467a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    str = strFromJson;
                    flightsOfferAnalytics = (FlightsStandardOffer.FlightsOfferAnalytics) C46463b.m146340d(C80544nf.f332990a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C80775yf.f333813a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    sponsoredAirline = (FlightsStandardOffer.SponsoredAirline) C46463b.m146338b(C46463b.m146339c(C80420hg.f332554a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    str = strFromJson;
                    offerInfoLink = (FlightsStandardOffer.OfferInfoLink) C46463b.m146338b(C46463b.m146340d(C80754xf.f333750a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    sponsoredUpsell = (FlightsStandardOffer.SponsoredUpsell) C46463b.m146338b(C46463b.m146339c(C80440ig.f332620a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 13:
                    flightsShoppingOfferContent = (FlightsStandardOffer.FlightsShoppingOfferContent) C46463b.m146338b(C46463b.m146339c(C80565of.f333067a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "journeys");
                        throw new KotlinNothingValueException();
                    }
                    if (pricingInformation == null) {
                        C46471f.m146418a(reader, "pricingInformation");
                        throw new KotlinNothingValueException();
                    }
                    if (flightsOfferAnalytics == null) {
                        C46471f.m146418a(reader, "flightsOfferAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new FlightsStandardOffer(strFromJson, strFromJson2, listFromJson, priceDisplay, pricingInformation, list, flightsOfferAnalytics, listFromJson2, strFromJson3, strFromJson4, sponsoredAirline, offerInfoLink, sponsoredUpsell, flightsShoppingOfferContent);
                    }
                    C46471f.m146418a(reader, "onClickAnalyticsList");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsStandardOffer value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("pinnedOfferMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getPinnedOfferMessage());
        writer.mo193593r0("journeyContinuationId");
        c46496r0.toJson(writer, customScalarAdapters, value.getJourneyContinuationId());
        writer.mo193593r0("journeys");
        C46463b.m146337a(C46463b.m146340d(C80670tf.f333439a, false, 1, null)).toJson(writer, customScalarAdapters, value.m253850f());
        writer.mo193593r0("priceDisplay");
        C46463b.m146338b(C46463b.m146339c(C80336dg.f332220a, true)).toJson(writer, customScalarAdapters, value.getPriceDisplay());
        writer.mo193593r0("pricingInformation");
        C46463b.m146340d(C80378fg.f332409a, false, 1, null).toJson(writer, customScalarAdapters, value.getPricingInformation());
        writer.mo193593r0("badgesList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80398gf.f332467a, true))).toJson(writer, customScalarAdapters, value.m253846b());
        writer.mo193593r0("flightsOfferAnalytics");
        C46463b.m146340d(C80544nf.f332990a, false, 1, null).toJson(writer, customScalarAdapters, value.getFlightsOfferAnalytics());
        writer.mo193593r0("onClickAnalyticsList");
        C46463b.m146337a(C46463b.m146339c(C80775yf.f333813a, true)).toJson(writer, customScalarAdapters, value.m253853i());
        writer.mo193593r0("accessibilityMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("offerIdentifier");
        c46496r0.toJson(writer, customScalarAdapters, value.getOfferIdentifier());
        writer.mo193593r0("sponsoredAirline");
        C46463b.m146338b(C46463b.m146339c(C80420hg.f332554a, true)).toJson(writer, customScalarAdapters, value.getSponsoredAirline());
        writer.mo193593r0("offerInfoLink");
        C46463b.m146338b(C46463b.m146340d(C80754xf.f333750a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOfferInfoLink());
        writer.mo193593r0("sponsoredUpsell");
        C46463b.m146338b(C46463b.m146339c(C80440ig.f332620a, true)).toJson(writer, customScalarAdapters, value.getSponsoredUpsell());
        writer.mo193593r0("flightsShoppingOfferContent");
        C46463b.m146338b(C46463b.m146339c(C80565of.f333067a, true)).toJson(writer, customScalarAdapters, value.getFlightsShoppingOfferContent());
    }
}
