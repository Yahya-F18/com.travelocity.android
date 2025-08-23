package p714wr;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p714wr.ListingFlightsStandardOffer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ListingFlightsStandardOfferImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/gi;", "Lma/a;", "Lwr/ai;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/ai;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/ai;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.gi */
/* loaded from: classes14.dex */
public final class C80401gi implements InterfaceC46460a<ListingFlightsStandardOffer> {

    /* renamed from: a */
    @NotNull
    public static final C80401gi f332500a = new C80401gi();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityMessage", "pinnedOfferMessage", "journeys", "journeyContinuationId", "priceDisplay", "pricingInformation", "badgesList", "flightsOfferAnalytics", "onClickAnalyticsList", "offerIdentifier", "sponsoredAirline", "offerInfoLink");

    /* renamed from: c */
    public static final int f332502c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ListingFlightsStandardOffer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        String strFromJson3 = null;
        ListingFlightsStandardOffer.PriceDisplay priceDisplay = null;
        ListingFlightsStandardOffer.PricingInformation pricingInformation = null;
        List list = null;
        ListingFlightsStandardOffer.FlightsOfferAnalytics flightsOfferAnalytics = null;
        List listFromJson2 = null;
        String strFromJson4 = null;
        ListingFlightsStandardOffer.SponsoredAirline sponsoredAirline = null;
        ListingFlightsStandardOffer.OfferInfoLink offerInfoLink = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C80380fi.f332413a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = strFromJson;
                    priceDisplay = (ListingFlightsStandardOffer.PriceDisplay) C46463b.m146338b(C46463b.m146339c(C80484ki.f332767a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = strFromJson;
                    pricingInformation = (ListingFlightsStandardOffer.PricingInformation) C46463b.m146339c(C80505li.f332884a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str = strFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80317ci.f332158a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    str = strFromJson;
                    flightsOfferAnalytics = (ListingFlightsStandardOffer.FlightsOfferAnalytics) C46463b.m146340d(C80359ei.f332341a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C80442ii.f332624a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    sponsoredAirline = (ListingFlightsStandardOffer.SponsoredAirline) C46463b.m146338b(C46463b.m146339c(C80547ni.f332997a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    str = strFromJson;
                    offerInfoLink = (ListingFlightsStandardOffer.OfferInfoLink) C46463b.m146338b(C46463b.m146340d(C80422hi.f332558a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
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
                        return new ListingFlightsStandardOffer(strFromJson, strFromJson2, listFromJson, strFromJson3, priceDisplay, pricingInformation, list, flightsOfferAnalytics, listFromJson2, strFromJson4, sponsoredAirline, offerInfoLink);
                    }
                    C46471f.m146418a(reader, "onClickAnalyticsList");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ListingFlightsStandardOffer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("pinnedOfferMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getPinnedOfferMessage());
        writer.mo193593r0("journeys");
        C46463b.m146337a(C46463b.m146339c(C80380fi.f332413a, true)).toJson(writer, customScalarAdapters, value.m253687e());
        writer.mo193593r0("journeyContinuationId");
        c46496r0.toJson(writer, customScalarAdapters, value.getJourneyContinuationId());
        writer.mo193593r0("priceDisplay");
        C46463b.m146338b(C46463b.m146339c(C80484ki.f332767a, true)).toJson(writer, customScalarAdapters, value.getPriceDisplay());
        writer.mo193593r0("pricingInformation");
        C46463b.m146339c(C80505li.f332884a, true).toJson(writer, customScalarAdapters, value.getPricingInformation());
        writer.mo193593r0("badgesList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80317ci.f332158a, true))).toJson(writer, customScalarAdapters, value.m253684b());
        writer.mo193593r0("flightsOfferAnalytics");
        C46463b.m146340d(C80359ei.f332341a, false, 1, null).toJson(writer, customScalarAdapters, value.getFlightsOfferAnalytics());
        writer.mo193593r0("onClickAnalyticsList");
        C46463b.m146337a(C46463b.m146339c(C80442ii.f332624a, true)).toJson(writer, customScalarAdapters, value.m253690h());
        writer.mo193593r0("offerIdentifier");
        c46496r0.toJson(writer, customScalarAdapters, value.getOfferIdentifier());
        writer.mo193593r0("sponsoredAirline");
        C46463b.m146338b(C46463b.m146339c(C80547ni.f332997a, true)).toJson(writer, customScalarAdapters, value.getSponsoredAirline());
        writer.mo193593r0("offerInfoLink");
        C46463b.m146338b(C46463b.m146340d(C80422hi.f332558a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOfferInfoLink());
    }
}
