package p415lq;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.google.android.gms.common.ConnectionResult;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsFareChoiceInformation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsFareChoiceInformationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/q6;", "Lma/a;", "Llq/c6$n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/c6$n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/c6$n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.q6 */
/* loaded from: classes14.dex */
public final class C44872q6 implements InterfaceC46460a<FlightsFareChoiceInformation.Fare> {

    /* renamed from: a */
    @NotNull
    public static final C44872q6 f180293a = new C44872q6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "name", "accessibilityMessage", ConditionArgument.JSON_PROPERTY_IDENTIFIER, FlightsConstants.UPSELL_OFFER_TOKEN, "selected", "cabinClass", "cabinClassAndBookingCodes", "badges", "selectFareAction", "fareScrollAnalytics", "totalPrice", "chooseFareAction", "collapsedRules", "expandedRules", "amenityHierarchyRules", "formattedMainPrice", "formattedPrice", "showMoreAmenitiesToggle", "baggageFeesInformation", "recommendation", "changeCancellationMessages", "multiItemPriceToken", "packageOfferId", "flightsOfferNaturalKeys");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x003b. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsFareChoiceInformation.Fare fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        String str;
        Boolean bool2;
        FlightsPMPJourneyFareFragment flightsPMPJourneyFareFragmentM140765a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        List list = null;
        List list2 = null;
        FlightsFareChoiceInformation.SelectFareAction selectFareAction = null;
        FlightsFareChoiceInformation.FareScrollAnalytics fareScrollAnalytics = null;
        String strFromJson7 = null;
        FlightsFareChoiceInformation.ChooseFareAction chooseFareAction = null;
        FlightsFareChoiceInformation.CollapsedRules collapsedRules = null;
        List listFromJson = null;
        List list3 = null;
        FlightsFareChoiceInformation.FormattedMainPrice formattedMainPrice = null;
        FlightsFareChoiceInformation.FormattedPrice formattedPrice = null;
        FlightsFareChoiceInformation.ShowMoreAmenitiesToggle showMoreAmenitiesToggle = null;
        FlightsFareChoiceInformation.BaggageFeesInformation baggageFeesInformation = null;
        FlightsFareChoiceInformation.Recommendation recommendation = null;
        FlightsFareChoiceInformation.ChangeCancellationMessages changeCancellationMessages = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        FlightsFareChoiceInformation.FlightsOfferNaturalKeys flightsOfferNaturalKeys = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 3:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 4:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                case 6:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 7:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                case 8:
                    bool = boolFromJson;
                    str = strFromJson2;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C44676g6.f179522a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    strFromJson2 = str;
                case 9:
                    bool2 = boolFromJson;
                    selectFareAction = (FlightsFareChoiceInformation.SelectFareAction) C46463b.m146339c(C44717i7.f179702a, true).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 10:
                    bool2 = boolFromJson;
                    fareScrollAnalytics = (FlightsFareChoiceInformation.FareScrollAnalytics) C46463b.m146339c(C44891r6.f180364a, true).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 11:
                    strFromJson7 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 12:
                    bool2 = boolFromJson;
                    chooseFareAction = (FlightsFareChoiceInformation.ChooseFareAction) C46463b.m146339c(C44735j6.f179757a, true).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 13:
                    bool = boolFromJson;
                    str = strFromJson2;
                    collapsedRules = (FlightsFareChoiceInformation.CollapsedRules) C46463b.m146340d(C44755k6.f179816a, false, 1, null).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    strFromJson2 = str;
                case 14:
                    bool = boolFromJson;
                    str = strFromJson2;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C44853p6.f180219a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    strFromJson2 = str;
                case 15:
                    bool2 = boolFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44656f6.f179435a, true))).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 16:
                    bool = boolFromJson;
                    str = strFromJson2;
                    formattedMainPrice = (FlightsFareChoiceInformation.FormattedMainPrice) C46463b.m146340d(C44967v6.f180714a, false, 1, null).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    strFromJson2 = str;
                case 17:
                    bool = boolFromJson;
                    str = strFromJson2;
                    formattedPrice = (FlightsFareChoiceInformation.FormattedPrice) C46463b.m146340d(C44986w6.f180755a, false, 1, null).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    strFromJson2 = str;
                case 18:
                    bool2 = boolFromJson;
                    showMoreAmenitiesToggle = (FlightsFareChoiceInformation.ShowMoreAmenitiesToggle) C46463b.m146338b(C46463b.m146339c(C44736j7.f179759a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 19:
                    bool2 = boolFromJson;
                    baggageFeesInformation = (FlightsFareChoiceInformation.BaggageFeesInformation) C46463b.m146339c(C44696h6.f179576a, true).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool2;
                case 20:
                    bool = boolFromJson;
                    str = strFromJson2;
                    recommendation = (FlightsFareChoiceInformation.Recommendation) C46463b.m146338b(C46463b.m146340d(C44677g7.f179524a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    strFromJson2 = str;
                case 21:
                    bool = boolFromJson;
                    str = strFromJson2;
                    changeCancellationMessages = (FlightsFareChoiceInformation.ChangeCancellationMessages) C46463b.m146338b(C46463b.m146340d(C44716i6.f179700a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    strFromJson2 = str;
                case 22:
                    strFromJson8 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                case ConnectionResult.API_DISABLED /* 23 */:
                    strFromJson9 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                case 24:
                    bool = boolFromJson;
                    str = strFromJson2;
                    flightsOfferNaturalKeys = (FlightsFareChoiceInformation.FlightsOfferNaturalKeys) C46463b.m146338b(C46463b.m146340d(C44948u6.f180638a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                    strFromJson2 = str;
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            Boolean bool3 = boolFromJson;
            String str2 = strFromJson2;
            if (C46487n.m146445c(C46487n.m146453k("FlightsPMPJourneyFare"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                flightsPMPJourneyFareFragmentM140765a = C44682gc.f179534a.fromJson(reader, customScalarAdapters);
            } else {
                flightsPMPJourneyFareFragmentM140765a = null;
            }
            if (str2 == null) {
                C46471f.m146418a(reader, "name");
                throw new KotlinNothingValueException();
            }
            if (strFromJson3 == null) {
                C46471f.m146418a(reader, "accessibilityMessage");
                throw new KotlinNothingValueException();
            }
            if (strFromJson4 == null) {
                C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
                throw new KotlinNothingValueException();
            }
            if (strFromJson5 == null) {
                C46471f.m146418a(reader, FlightsConstants.UPSELL_OFFER_TOKEN);
                throw new KotlinNothingValueException();
            }
            if (bool3 == null) {
                C46471f.m146418a(reader, "selected");
                throw new KotlinNothingValueException();
            }
            boolean zBooleanValue = bool3.booleanValue();
            if (strFromJson6 == null) {
                C46471f.m146418a(reader, "cabinClass");
                throw new KotlinNothingValueException();
            }
            if (selectFareAction == null) {
                C46471f.m146418a(reader, "selectFareAction");
                throw new KotlinNothingValueException();
            }
            if (fareScrollAnalytics == null) {
                C46471f.m146418a(reader, "fareScrollAnalytics");
                throw new KotlinNothingValueException();
            }
            if (strFromJson7 == null) {
                C46471f.m146418a(reader, "totalPrice");
                throw new KotlinNothingValueException();
            }
            if (chooseFareAction == null) {
                C46471f.m146418a(reader, "chooseFareAction");
                throw new KotlinNothingValueException();
            }
            if (collapsedRules == null) {
                C46471f.m146418a(reader, "collapsedRules");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "expandedRules");
                throw new KotlinNothingValueException();
            }
            if (formattedMainPrice == null) {
                C46471f.m146418a(reader, "formattedMainPrice");
                throw new KotlinNothingValueException();
            }
            if (formattedPrice == null) {
                C46471f.m146418a(reader, "formattedPrice");
                throw new KotlinNothingValueException();
            }
            if (baggageFeesInformation != null) {
                return new FlightsFareChoiceInformation.Fare(strFromJson, str2, strFromJson3, strFromJson4, strFromJson5, zBooleanValue, strFromJson6, list, list2, selectFareAction, fareScrollAnalytics, strFromJson7, chooseFareAction, collapsedRules, listFromJson, list3, formattedMainPrice, formattedPrice, showMoreAmenitiesToggle, baggageFeesInformation, recommendation, changeCancellationMessages, strFromJson8, strFromJson9, flightsOfferNaturalKeys, flightsPMPJourneyFareFragmentM140765a);
            }
            C46471f.m146418a(reader, "baggageFeesInformation");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsFareChoiceInformation.Fare value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("accessibilityMessage");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0(FlightsConstants.UPSELL_OFFER_TOKEN);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUpsellOfferToken());
        writer.mo193593r0("selected");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSelected()));
        writer.mo193593r0("cabinClass");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCabinClass());
        writer.mo193593r0("cabinClassAndBookingCodes");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m140447f());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C44676g6.f179522a, false, 1, null))).toJson(writer, customScalarAdapters, value.m140444c());
        writer.mo193593r0("selectFareAction");
        C46463b.m146339c(C44717i7.f179702a, true).toJson(writer, customScalarAdapters, value.getSelectFareAction());
        writer.mo193593r0("fareScrollAnalytics");
        C46463b.m146339c(C44891r6.f180364a, true).toJson(writer, customScalarAdapters, value.getFareScrollAnalytics());
        writer.mo193593r0("totalPrice");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTotalPrice());
        writer.mo193593r0("chooseFareAction");
        C46463b.m146339c(C44735j6.f179757a, true).toJson(writer, customScalarAdapters, value.getChooseFareAction());
        writer.mo193593r0("collapsedRules");
        C46463b.m146340d(C44755k6.f179816a, false, 1, null).toJson(writer, customScalarAdapters, value.getCollapsedRules());
        writer.mo193593r0("expandedRules");
        C46463b.m146337a(C46463b.m146340d(C44853p6.f180219a, false, 1, null)).toJson(writer, customScalarAdapters, value.m140451j());
        writer.mo193593r0("amenityHierarchyRules");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44656f6.f179435a, true))).toJson(writer, customScalarAdapters, value.m140443b());
        writer.mo193593r0("formattedMainPrice");
        C46463b.m146340d(C44967v6.f180714a, false, 1, null).toJson(writer, customScalarAdapters, value.getFormattedMainPrice());
        writer.mo193593r0("formattedPrice");
        C46463b.m146340d(C44986w6.f180755a, false, 1, null).toJson(writer, customScalarAdapters, value.getFormattedPrice());
        writer.mo193593r0("showMoreAmenitiesToggle");
        C46463b.m146338b(C46463b.m146339c(C44736j7.f179759a, true)).toJson(writer, customScalarAdapters, value.getShowMoreAmenitiesToggle());
        writer.mo193593r0("baggageFeesInformation");
        C46463b.m146339c(C44696h6.f179576a, true).toJson(writer, customScalarAdapters, value.getBaggageFeesInformation());
        writer.mo193593r0("recommendation");
        C46463b.m146338b(C46463b.m146340d(C44677g7.f179524a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRecommendation());
        writer.mo193593r0("changeCancellationMessages");
        C46463b.m146338b(C46463b.m146340d(C44716i6.f179700a, false, 1, null)).toJson(writer, customScalarAdapters, value.getChangeCancellationMessages());
        writer.mo193593r0("multiItemPriceToken");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getMultiItemPriceToken());
        writer.mo193593r0("packageOfferId");
        c46496r0.toJson(writer, customScalarAdapters, value.getPackageOfferId());
        writer.mo193593r0("flightsOfferNaturalKeys");
        C46463b.m146338b(C46463b.m146340d(C44948u6.f180638a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightsOfferNaturalKeys());
        if (value.getFlightsPMPJourneyFareFragment() != null) {
            C44682gc.f179534a.toJson(writer, customScalarAdapters, value.getFlightsPMPJourneyFareFragment());
        }
    }
}
