package com.expedia.legacy.rateDetails.upsell.data;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.extensions.StringExtensionsKt;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expedia.bookings.data.FlightTripResponse;
import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.flights.LegInformation;
import com.expedia.bookings.data.flights.UpsellData;
import com.expedia.bookings.data.flights.UpsellOffer;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.C14424R;
import com.expedia.flights.search.params.FlightServiceClassType;
import com.expedia.legacy.rateDetails.upsell.data.UpsellDataProcessorImpl;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.Period;

/* compiled from: UpsellDataProcessorImpl.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001@B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001cH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u001aH\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u001c2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020!H\u0002J\u001a\u0010/\u001a\u0004\u0018\u00010!2\u0006\u00100\u001a\u00020#2\u0006\u00101\u001a\u000202H\u0002J\"\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020!040\u001c2\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u00020\t2\u0006\u00108\u001a\u00020!H\u0002J\u0018\u00109\u001a\u00020:2\u0006\u00105\u001a\u0002062\u0006\u0010;\u001a\u00020#H\u0002J6\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020!040\u001c2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0>2\u0006\u0010?\u001a\u00020#H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006A"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/UpsellDataProcessorImpl;", "Lcom/expedia/legacy/rateDetails/upsell/data/UpsellDataProcessor;", "createTripResponse", "Lcom/expedia/bookings/data/FlightTripResponse;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "isVariantTwo", "", "<init>", "(Lcom/expedia/bookings/data/FlightTripResponse;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;Z)V", "getCreateTripResponse", "()Lcom/expedia/bookings/data/FlightTripResponse;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getTripType", "()Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "()Z", "mapData", "Lcom/expedia/legacy/rateDetails/upsell/data/ListUpSellCarouselFragmentData;", "shouldShowTotalPrice", "setDuration", "", "legs", "", "Lcom/expedia/bookings/data/flights/FlightLeg;", "getOfferPricingList", "", "Lcom/expedia/legacy/rateDetails/upsell/data/OfferPricing;", "offers", "Lcom/expedia/bookings/data/flights/UpsellOffer;", "getUpgradeFareString", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "getOriginDestinationString", "getAirlineWithTimeString", "getAirlineString", "getFlightDurationStopString", Constants.PRODUCT_FLIGHT, "getUpsellDataCard", "Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCardData;", "getTotalPriceString", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/platformfeatures/Money;", "getTripTypeString", "getTravelerString", "numOfTravelers", "consumer", "Lcom/expedia/legacy/rateDetails/upsell/data/UpsellDataProcessorImpl$Card;", "getBasicAmenityList", "Lkotlin/Pair;", "upsellInfo", "Lcom/expedia/bookings/data/flights/LegInformation;", "isBasicAmenity", "amenityType", "getShowMoreDialogData", "Lcom/expedia/legacy/rateDetails/upsell/data/ShowMoreUpSellDialogData;", "legIndex", "getAmenityList", "amenityMap", "", IconElement.JSON_PROPERTY_ICON, "Card", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UpsellDataProcessorImpl implements UpsellDataProcessor {
    public static final int $stable = 8;

    @NotNull
    private final FlightTripResponse createTripResponse;
    private final boolean isVariantTwo;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final FlightSearchParams.TripType tripType;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UpsellDataProcessorImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/UpsellDataProcessorImpl$Card;", "", "<init>", "(Ljava/lang/String;I)V", "CAROUSEL", "MODAL", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Card {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Card[] $VALUES;
        public static final Card CAROUSEL = new Card("CAROUSEL", 0);
        public static final Card MODAL = new Card("MODAL", 1);

        private static final /* synthetic */ Card[] $values() {
            return new Card[]{CAROUSEL, MODAL};
        }

        static {
            Card[] cardArr$values = $values();
            $VALUES = cardArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(cardArr$values);
        }

        private Card(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<Card> getEntries() {
            return $ENTRIES;
        }

        public static Card valueOf(String str) {
            return (Card) Enum.valueOf(Card.class, str);
        }

        public static Card[] values() {
            return (Card[]) $VALUES.clone();
        }
    }

    /* compiled from: UpsellDataProcessorImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightSearchParams.TripType.values().length];
            try {
                iArr[FlightSearchParams.TripType.RETURN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightSearchParams.TripType.ONE_WAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UpsellDataProcessorImpl(@NotNull FlightTripResponse createTripResponse, @NotNull StringSource stringSource, @NotNull FlightSearchParams.TripType tripType, boolean z14) {
        Intrinsics.checkNotNullParameter(createTripResponse, "createTripResponse");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.createTripResponse = createTripResponse;
        this.stringSource = stringSource;
        this.tripType = tripType;
        this.isVariantTwo = z14;
    }

    private final String getAirlineString(int index) {
        List<FlightLeg.FlightSegment> segments = this.createTripResponse.getDetails().legs.get(index).segments;
        Intrinsics.checkNotNullExpressionValue(segments, "segments");
        String airlineName = ((FlightLeg.FlightSegment) CollectionsKt.m123361v0(segments)).airlineName;
        Intrinsics.checkNotNullExpressionValue(airlineName, "airlineName");
        return airlineName;
    }

    private final String getAirlineWithTimeString(int index) {
        StringSource stringSource = this.stringSource;
        int i14 = C14424R.string.airline_with_time_TEMPLATE;
        Pair pairM122991a = TuplesKt.m122991a("airline_name", getAirlineString(index));
        FlightLeg flightLeg = this.createTripResponse.getDetails().legs.get(index);
        Intrinsics.checkNotNullExpressionValue(flightLeg, "get(...)");
        return stringSource.fetchWithPhrase(i14, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("time_string", getFlightDurationStopString(flightLeg))));
    }

    private final List<Pair<Integer, String>> getAmenityList(Map<String, String> amenityMap, int icon) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = amenityMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new Pair(Integer.valueOf(icon), it.next().getValue()));
        }
        return arrayList;
    }

    private final List<Pair<Integer, String>> getBasicAmenityList(LegInformation upsellInfo) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : upsellInfo.getFareFamilyComponents().getChargeable().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (isBasicAmenity(key)) {
                arrayList.add(new Pair(Integer.valueOf(C18515R.drawable.icon__monetization_on), value));
            }
        }
        for (Map.Entry<String, String> entry2 : upsellInfo.getFareFamilyComponents().getIncluded().entrySet()) {
            String key2 = entry2.getKey();
            String value2 = entry2.getValue();
            if (isBasicAmenity(key2)) {
                arrayList.add(new Pair(Integer.valueOf(C18515R.drawable.icon__check_circle), value2));
            }
        }
        for (Map.Entry<String, String> entry3 : upsellInfo.getFareFamilyComponents().getNotoffered().entrySet()) {
            String key3 = entry3.getKey();
            String value3 = entry3.getValue();
            if (isBasicAmenity(key3)) {
                arrayList.add(new Pair(Integer.valueOf(C18515R.drawable.icon__cancel), value3));
            }
        }
        return arrayList;
    }

    private final String getFlightDurationStopString(FlightLeg flight) {
        int i14 = flight.durationHour;
        String strFetchWithFormat = i14 > 0 ? this.stringSource.fetchWithFormat(C14424R.string.flight_hour_min_duration_TEMPLATE, Integer.valueOf(i14), Integer.valueOf(flight.durationMinute)) : this.stringSource.fetchWithFormat(C14424R.string.flight_min_duration_TEMPLATE, Integer.valueOf(flight.durationMinute));
        int i15 = flight.stopCount;
        return this.stringSource.fetchWithFormat(C14424R.string.flight_duration_description_TEMPLATE, strFetchWithFormat, i15 == 0 ? this.stringSource.fetch(C14424R.string.flight_no_stop_description) : this.stringSource.fetchQuantityString(C14424R.plurals.flight_x_stops_TEMPLATE, i15, Integer.valueOf(i15)));
    }

    private final List<OfferPricing> getOfferPricingList(List<UpsellOffer> offers) {
        if (offers == null) {
            return C41063f.m123527n();
        }
        Stream<UpsellOffer> stream = offers.stream();
        final Function1 function1 = new Function1() { // from class: a83.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpsellDataProcessorImpl.getOfferPricingList$lambda$2((UpsellOffer) obj);
            }
        };
        Object objCollect = stream.map(new Function() { // from class: a83.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return UpsellDataProcessorImpl.getOfferPricingList$lambda$3(function1, obj);
            }
        }).collect(Collectors.toList());
        Intrinsics.checkNotNullExpressionValue(objCollect, "collect(...)");
        return (List) objCollect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OfferPricing getOfferPricingList$lambda$2(UpsellOffer upsellOffer) {
        List<String> fareFamilyCodes = upsellOffer.getFareFamilyCodes();
        String formattedMoneyFromAmountAndCurrencyCode = upsellOffer.getTotalPrice().getFormattedMoneyFromAmountAndCurrencyCode(2);
        Intrinsics.checkNotNullExpressionValue(formattedMoneyFromAmountAndCurrencyCode, "getFormattedMoneyFromAmountAndCurrencyCode(...)");
        return new OfferPricing(fareFamilyCodes, formattedMoneyFromAmountAndCurrencyCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OfferPricing getOfferPricingList$lambda$3(Function1 function1, Object obj) {
        return (OfferPricing) function1.invoke(obj);
    }

    private final String getOriginDestinationString(int index) {
        StringSource stringSource = this.stringSource;
        int i14 = C14424R.string.flight_upsell_origin_destination_TEMPLATE;
        List<FlightLeg.FlightSegment> segments = this.createTripResponse.getDetails().legs.get(index).segments;
        Intrinsics.checkNotNullExpressionValue(segments, "segments");
        Pair pairM122991a = TuplesKt.m122991a("origin", ((FlightLeg.FlightSegment) CollectionsKt.m123361v0(segments)).departureAirportCode);
        List<FlightLeg.FlightSegment> segments2 = this.createTripResponse.getDetails().legs.get(index).segments;
        Intrinsics.checkNotNullExpressionValue(segments2, "segments");
        return stringSource.fetchWithPhrase(i14, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("destination", ((FlightLeg.FlightSegment) CollectionsKt.m123304G0(segments2)).arrivalAirportCode)));
    }

    private final ShowMoreUpSellDialogData getShowMoreDialogData(LegInformation upsellInfo, int legIndex) {
        String fareFamilyName = upsellInfo.getFareFamilyName();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = fareFamilyName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new ShowMoreUpSellDialogData(StringExtensionsKt.capitalizeWords(lowerCase), getAirlineString(legIndex), this.stringSource.fetch(C14424R.string.included_amenity_heading), getAmenityList(upsellInfo.getFareFamilyComponents().getIncluded(), C18515R.drawable.icon__check_circle), this.stringSource.fetch(C14424R.string.chargeable_amenity_heading), getAmenityList(upsellInfo.getFareFamilyComponents().getChargeable(), C18515R.drawable.icon__monetization_on), this.stringSource.fetch(C14424R.string.not_offered_amenity_heading), getAmenityList(upsellInfo.getFareFamilyComponents().getNotoffered(), C18515R.drawable.icon__cancel), this.stringSource.fetch(C14424R.string.upsell_dialog_done_text));
    }

    private final String getTotalPriceString(Money price) {
        String formattedMoneyFromAmountAndCurrencyCode = Money.getFormattedMoneyFromAmountAndCurrencyCode(price.amount, price.currencyCode, 1);
        Intrinsics.checkNotNullExpressionValue(formattedMoneyFromAmountAndCurrencyCode, "getFormattedMoneyFromAmountAndCurrencyCode(...)");
        return formattedMoneyFromAmountAndCurrencyCode;
    }

    private final String getTravelerString(int numOfTravelers, Card consumer) {
        if (numOfTravelers == 1) {
            return null;
        }
        return this.stringSource.fetchWithPhrase(consumer == Card.CAROUSEL ? C14424R.string.price_for_number_of_travelers_TEMPLATE : C14424R.string.number_of_travelers_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("num_of_travelers", String.valueOf(numOfTravelers))));
    }

    private final String getTripTypeString() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.tripType.ordinal()];
        if (i14 == 1) {
            return this.stringSource.fetch(C14424R.string.upsell_roundtrip);
        }
        if (i14 == 2) {
            return this.stringSource.fetch(C14424R.string.upsell_oneway);
        }
        throw new IllegalStateException("Not implemented for multicity");
    }

    private final String getUpgradeFareString(int index) {
        if (!this.createTripResponse.getOffer().isSplitTicket) {
            return this.stringSource.fetch(C14424R.string.upgrade_fare_non_split);
        }
        StringTemplate stringTemplateTemplate = this.stringSource.template(C14424R.string.upgrade_fare_split_TEMPLATE);
        List<FlightLeg.FlightSegment> segments = this.createTripResponse.getDetails().legs.get(index).segments;
        Intrinsics.checkNotNullExpressionValue(segments, "segments");
        String departureAirportCode = ((FlightLeg.FlightSegment) CollectionsKt.m123361v0(segments)).departureAirportCode;
        Intrinsics.checkNotNullExpressionValue(departureAirportCode, "departureAirportCode");
        StringTemplate stringTemplatePut = stringTemplateTemplate.put("origin", departureAirportCode);
        List<FlightLeg.FlightSegment> segments2 = this.createTripResponse.getDetails().legs.get(index).segments;
        Intrinsics.checkNotNullExpressionValue(segments2, "segments");
        String arrivalAirportCode = ((FlightLeg.FlightSegment) CollectionsKt.m123304G0(segments2)).arrivalAirportCode;
        Intrinsics.checkNotNullExpressionValue(arrivalAirportCode, "arrivalAirportCode");
        return stringTemplatePut.put("destination", arrivalAirportCode).format().toString();
    }

    private final List<UpSellCardData> getUpsellDataCard(int index) {
        List<List<LegInformation>> legs;
        List<LegInformation> list;
        int i14 = index;
        ArrayList arrayList = new ArrayList();
        UpsellData fareFamilyDetailsV2 = this.createTripResponse.getFareFamilyDetailsV2();
        if (fareFamilyDetailsV2 != null && (legs = fareFamilyDetailsV2.getLegs()) != null && (list = legs.get(i14)) != null) {
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                LegInformation legInformation = (LegInformation) obj;
                String travelerString = getTravelerString(this.createTripResponse.getPassengerCategories().size(), Card.CAROUSEL);
                String travelerString2 = getTravelerString(this.createTripResponse.getPassengerCategories().size(), Card.MODAL);
                String fareFamilyCode = legInformation.getFareFamilyCode();
                UpSellCardBadge upSellCardBadge = legInformation.isCheapest() ? UpSellCardBadge.CHEAPEST : legInformation.isRecommended() ? UpSellCardBadge.RECOMMENDED : UpSellCardBadge.NO_BADGE;
                Money moneyCopy = legInformation.getDeltaTotalPrice().copy();
                Intrinsics.checkNotNullExpressionValue(moneyCopy, "copy(...)");
                Money moneyCopy2 = legInformation.getDeltaTotalPrice().copy();
                Intrinsics.checkNotNullExpressionValue(moneyCopy2, "copy(...)");
                DeltaPrice deltaPrice = new DeltaPrice(moneyCopy, moneyCopy2);
                String strFetch = i14 == 0 ? this.stringSource.fetch(C14424R.string.outbound_leg) : this.stringSource.fetch(C14424R.string.inbound_leg);
                StringSource stringSource = this.stringSource;
                arrayList.add(new UpSellCardData(travelerString, travelerString2, fareFamilyCode, upSellCardBadge, deltaPrice, strFetch, stringSource.fetchWithPhrase(C14424R.string.upsell_cabin_class, C41076s.m123584f(TuplesKt.m122991a("cabin_class", stringSource.fetch(FlightServiceClassType.INSTANCE.getCabinCodeResourceId(legInformation.getCabinClass()))))), getBasicAmenityList(legInformation), getShowMoreDialogData(legInformation, i14), i15 == 0, getTripTypeString(), this.createTripResponse.getOffer().isSplitTicket, index == 0, i15, getTotalPriceString(legInformation.getTotalPrice()), shouldShowTotalPrice()));
                i14 = index;
                i15 = i16;
            }
        }
        return arrayList;
    }

    private final boolean isBasicAmenity(String amenityType) {
        return C41063f.m123530q("OneLuggage", "TwoLuggage", "ThreeLuggage", "FourLuggage", "CarryOnBag", "SeatReservation").contains(amenityType);
    }

    private final void setDuration(List<FlightLeg> legs) {
        for (FlightLeg flightLeg : legs) {
            String str = flightLeg.travelDuration;
            if (str != null && str.length() != 0) {
                Period period = Period.parse(flightLeg.travelDuration);
                flightLeg.durationHour = period.getHours();
                flightLeg.durationMinute = period.getMinutes();
            }
        }
    }

    private final boolean shouldShowTotalPrice() {
        return this.isVariantTwo && !this.createTripResponse.getOffer().isSplitTicket;
    }

    @NotNull
    public final FlightTripResponse getCreateTripResponse() {
        return this.createTripResponse;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final FlightSearchParams.TripType getTripType() {
        return this.tripType;
    }

    /* renamed from: isVariantTwo, reason: from getter */
    public final boolean getIsVariantTwo() {
        return this.isVariantTwo;
    }

    @Override // com.expedia.legacy.rateDetails.upsell.data.UpsellDataProcessor
    @NotNull
    public ListUpSellCarouselFragmentData mapData() {
        List<List<LegInformation>> legs;
        ArrayList arrayList = new ArrayList();
        List<FlightLeg> legs2 = this.createTripResponse.getDetails().legs;
        Intrinsics.checkNotNullExpressionValue(legs2, "legs");
        setDuration(legs2);
        UpsellData fareFamilyDetailsV2 = this.createTripResponse.getFareFamilyDetailsV2();
        if (fareFamilyDetailsV2 != null && (legs = fareFamilyDetailsV2.getLegs()) != null) {
            int i14 = 0;
            for (Object obj : legs) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                arrayList.add(new UpSellCarouselFragmentData(getUpgradeFareString(i14), getOriginDestinationString(i14), getAirlineWithTimeString(i14), getAirlineString(i14), getUpsellDataCard(i14), this.createTripResponse.getOffer().isSplitTicket));
                i14 = i15;
            }
        }
        UpsellData fareFamilyDetailsV22 = this.createTripResponse.getFareFamilyDetailsV2();
        return new ListUpSellCarouselFragmentData(arrayList, getOfferPricingList(fareFamilyDetailsV22 != null ? fareFamilyDetailsV22.getOffers() : null));
    }
}
