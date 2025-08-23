package so;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p415lq.C44796m7;
import p415lq.FlightsHeaderListing;
import p714wr.C80518ma;
import p714wr.C80533n4;
import p714wr.C80542nd;
import p714wr.C80586pf;
import p714wr.C80595q3;
import p714wr.C80639s5;
import p714wr.FlightsBargainFareOffer;
import p714wr.FlightsCarryOverFiltersCard;
import p714wr.FlightsCrossSellMessage;
import p714wr.FlightsListingMessagingCard;
import p714wr.FlightsSponsoredContentAd;
import p714wr.FlightsStandardOffer;
import p813zj.C87648k1;
import p813zj.InsurtechPrimingCardListing;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import ro.AndroidFlightsResultsFlightsSearchQuery;

/* compiled from: AndroidFlightsResultsFlightsSearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lso/m0;", "Lma/a;", "Lro/c$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lro/c$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lro/c$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: so.m0 */
/* loaded from: classes14.dex */
public final class C69460m0 implements InterfaceC46460a<AndroidFlightsResultsFlightsSearchQuery.Listing> {

    /* renamed from: a */
    @NotNull
    public static final C69460m0 f278361a = new C69460m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidFlightsResultsFlightsSearchQuery.Listing fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsOneKeyBannerListing onFlightsOneKeyBannerListingFromJson;
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsManagedBannerListing onFlightsManagedBannerListingFromJson;
        FlightsHeaderListing flightsHeaderListingFromJson;
        FlightsBargainFareOffer flightsBargainFareOfferM254936a;
        FlightsStandardOffer flightsStandardOfferM254902a;
        FlightsListingMessagingCard flightsListingMessagingCardFromJson;
        FlightsCarryOverFiltersCard flightsCarryOverFiltersCardFromJson;
        InsurtechPrimingCardListing insurtechPrimingCardListingFromJson;
        FlightsSponsoredContentAd flightsSponsoredContentAdFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsCrossSellMessage flightsCrossSellMessageFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsOneKeyBannerListing"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsOneKeyBannerListingFromJson = C69472r0.f278389a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsOneKeyBannerListingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsManagedBannerListing"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsManagedBannerListingFromJson = C69470q0.f278384a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightsManagedBannerListingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsHeaderListing"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsHeaderListingFromJson = C44796m7.f179985a.fromJson(reader, customScalarAdapters);
        } else {
            flightsHeaderListingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsBargainFareOffer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsBargainFareOfferM254936a = C80595q3.f333173a.fromJson(reader, customScalarAdapters);
        } else {
            flightsBargainFareOfferM254936a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsStandardOffer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsStandardOfferM254902a = C80586pf.f333139a.fromJson(reader, customScalarAdapters);
        } else {
            flightsStandardOfferM254902a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsListingMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsListingMessagingCardFromJson = C80518ma.f332936a.fromJson(reader, customScalarAdapters);
        } else {
            flightsListingMessagingCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146444b(C46487n.m146453k("FlightsCarryOverFiltersCard"), C46487n.m146454l("includeCarryOverFilter")), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsCarryOverFiltersCardFromJson = C80533n4.f332970a.fromJson(reader, customScalarAdapters);
        } else {
            flightsCarryOverFiltersCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechPrimingCardListing"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechPrimingCardListingFromJson = C87648k1.f362938a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechPrimingCardListingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsSponsoredContentAdListing"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsSponsoredContentAdFromJson = C80542nd.f332986a.fromJson(reader, customScalarAdapters);
        } else {
            flightsSponsoredContentAdFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsCrossSellMessage"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsCrossSellMessageFromJson = C80639s5.f333310a.fromJson(reader, customScalarAdapters);
        }
        return new AndroidFlightsResultsFlightsSearchQuery.Listing(strFromJson, onFlightsOneKeyBannerListingFromJson, onFlightsManagedBannerListingFromJson, flightsHeaderListingFromJson, flightsBargainFareOfferM254936a, flightsStandardOfferM254902a, flightsListingMessagingCardFromJson, flightsCarryOverFiltersCardFromJson, insurtechPrimingCardListingFromJson, flightsSponsoredContentAdFromJson, flightsCrossSellMessageFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidFlightsResultsFlightsSearchQuery.Listing value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnFlightsOneKeyBannerListing() != null) {
            C69472r0.f278389a.toJson(writer, customScalarAdapters, value.getOnFlightsOneKeyBannerListing());
        }
        if (value.getOnFlightsManagedBannerListing() != null) {
            C69470q0.f278384a.toJson(writer, customScalarAdapters, value.getOnFlightsManagedBannerListing());
        }
        if (value.getFlightsHeaderListing() != null) {
            C44796m7.f179985a.toJson(writer, customScalarAdapters, value.getFlightsHeaderListing());
        }
        if (value.getFlightsBargainFareOffer() != null) {
            C80595q3.f333173a.toJson(writer, customScalarAdapters, value.getFlightsBargainFareOffer());
        }
        if (value.getFlightsStandardOffer() != null) {
            C80586pf.f333139a.toJson(writer, customScalarAdapters, value.getFlightsStandardOffer());
        }
        if (value.getFlightsListingMessagingCard() != null) {
            C80518ma.f332936a.toJson(writer, customScalarAdapters, value.getFlightsListingMessagingCard());
        }
        if (value.getFlightsCarryOverFiltersCard() != null) {
            C80533n4.f332970a.toJson(writer, customScalarAdapters, value.getFlightsCarryOverFiltersCard());
        }
        if (value.getInsurtechPrimingCardListing() != null) {
            C87648k1.f362938a.toJson(writer, customScalarAdapters, value.getInsurtechPrimingCardListing());
        }
        if (value.getFlightsSponsoredContentAd() != null) {
            C80542nd.f332986a.toJson(writer, customScalarAdapters, value.getFlightsSponsoredContentAd());
        }
        if (value.getFlightsCrossSellMessage() != null) {
            C80639s5.f333310a.toJson(writer, customScalarAdapters, value.getFlightsCrossSellMessage());
        }
    }
}
