package com.expedia.legacy.search.recentSearch.p122vm;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expedia.bookings.data.flights.FlightRecentSearch;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.flights.C14424R;
import com.expedia.flights.search.params.FlightServiceClassType;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightRecentSearchViewHolderManager.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\t0\t0\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR%\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\t0\t0\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cRA\u0010!\u001a,\u0012(\u0012&\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010  \u0018*\u0012\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001f0\u001f0\u00178\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR%\u0010#\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\t0\t0\u00178\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001cR%\u0010%\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\t0\t0\u00178\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001cR%\u0010'\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u000f0\u000f0\u00178\u0006¢\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u001cR%\u0010*\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010)0)0\u00178\u0006¢\u0006\f\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u001cR%\u0010,\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\t0\t0\u00178\u0006¢\u0006\f\n\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010\u001cR0\u0010\b\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00060\u00060\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b.\u0010\u001c\"\u0004\b/\u00100R%\u00101\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\t0\t0\u00178\u0006¢\u0006\f\n\u0004\b1\u0010\u001a\u001a\u0004\b\n\u0010\u001c¨\u00062"}, m122960d2 = {"Lcom/expedia/legacy/search/recentSearch/vm/FlightRecentSearchViewHolderManager;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "isRoundTrip", "shouldWrapTripTypeInBrackets", "", "getTripTypeString", "(ZZ)Ljava/lang/String;", "cabinCode", "getCabinClass", "(Ljava/lang/String;)Ljava/lang/String;", "", "adultCount", "childrenSting", "getTravelerCount", "(ILjava/lang/String;)I", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "originObservable", "Lvt3/b;", "getOriginObservable", "()Lvt3/b;", "destinationObservable", "getDestinationObservable", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "dateRangeObservable", "getDateRangeObservable", "travelerCountObservable", "getTravelerCountObservable", "classObservable", "getClassObservable", "arrowIconObservable", "getArrowIconObservable", "Lcom/expedia/bookings/data/flights/FlightRecentSearch;", "recentSearchObservable", "getRecentSearchObservable", "contentDescriptionObservable", "getContentDescriptionObservable", "getShouldWrapTripTypeInBrackets", "setShouldWrapTripTypeInBrackets", "(Lvt3/b;)V", "tripTypeString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightRecentSearchViewHolderManager {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Integer> arrowIconObservable;

    @NotNull
    private final C78332b<String> classObservable;

    @NotNull
    private final C78332b<String> contentDescriptionObservable;

    @NotNull
    private final C78332b<Pair<LocalDate, LocalDate>> dateRangeObservable;

    @NotNull
    private final C78332b<String> destinationObservable;

    @NotNull
    private final C78332b<String> originObservable;

    @NotNull
    private final C78332b<FlightRecentSearch> recentSearchObservable;

    @NotNull
    private C78332b<Boolean> shouldWrapTripTypeInBrackets;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<String> travelerCountObservable;

    @NotNull
    private final C78332b<String> tripTypeString;

    public FlightRecentSearchViewHolderManager(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.originObservable = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.destinationObservable = c78332bM246056c2;
        C78332b<Pair<LocalDate, LocalDate>> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.dateRangeObservable = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.travelerCountObservable = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.classObservable = c78332bM246056c5;
        C78332b<Integer> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.arrowIconObservable = c78332bM246056c6;
        C78332b<FlightRecentSearch> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.recentSearchObservable = c78332bM246056c7;
        C78332b<String> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.contentDescriptionObservable = c78332bM246056c8;
        C78332b<Boolean> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.shouldWrapTripTypeInBrackets = c78332bM246056c9;
        C78332b<String> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.tripTypeString = c78332bM246056c10;
        c78332bM246056c7.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.recentSearch.vm.FlightRecentSearchViewHolderManager.1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightRecentSearch flightRecentSearch) {
                FlightRecentSearchViewHolderManager.this.getOriginObservable().onNext(flightRecentSearch.getSourceAirportCode());
                FlightRecentSearchViewHolderManager.this.getDestinationObservable().onNext(flightRecentSearch.getDestinationAirportCode());
                final boolean isRoundTrip = flightRecentSearch.getIsRoundTrip();
                LocalDate localDate = new LocalDate(flightRecentSearch.getStartDate());
                LocalDate localDate2 = flightRecentSearch.getIsRoundTrip() ? new LocalDate(flightRecentSearch.getEndDate()) : null;
                int travelerCount = FlightRecentSearchViewHolderManager.this.getTravelerCount(flightRecentSearch.getAdultTravelerCount(), flightRecentSearch.getChildTraveler());
                String string = FlightRecentSearchViewHolderManager.this.getStringSource().template(C14424R.plurals.recent_search_travelers_TEMPLATE, travelerCount).put("travelers", travelerCount).format().toString();
                String cabinClass = FlightRecentSearchViewHolderManager.this.getCabinClass(flightRecentSearch.getFlightClass());
                FlightRecentSearchViewHolderManager.this.getDateRangeObservable().onNext(new Pair<>(localDate, localDate2));
                FlightRecentSearchViewHolderManager.this.getTravelerCountObservable().onNext(string);
                FlightRecentSearchViewHolderManager.this.getClassObservable().onNext(cabinClass);
                if (isRoundTrip) {
                    FlightRecentSearchViewHolderManager.this.getArrowIconObservable().onNext(Integer.valueOf(C14424R.drawable.ic_flight_recent_search_round_trip));
                } else {
                    FlightRecentSearchViewHolderManager.this.getArrowIconObservable().onNext(Integer.valueOf(C14424R.drawable.ic_flight_recent_search_one_way));
                }
                StringTemplate stringTemplatePut = FlightRecentSearchViewHolderManager.this.getStringSource().template(isRoundTrip ? C10001R.string.start_to_end_date_range_cont_desc_TEMPLATE : C14424R.string.calendar_instructions_date_rail_one_way_TEMPLATE).put("startdate", LocaleBasedDateFormatUtils.localDateToMMMd(localDate));
                if (isRoundTrip) {
                    Intrinsics.m123812g(localDate2);
                    stringTemplatePut.put("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(localDate2));
                }
                FlightRecentSearchViewHolderManager.this.getContentDescriptionObservable().onNext(FlightRecentSearchViewHolderManager.this.getStringSource().template(C14424R.string.flight_recent_search_item_cont_desc_TEMPLATE).put("source", flightRecentSearch.getSourceAirportCode()).put("destination", flightRecentSearch.getDestinationAirportCode()).put("trip_type", isRoundTrip ? FlightRecentSearchViewHolderManager.this.getStringSource().fetch(C14424R.string.flights_round_trip_label) : FlightRecentSearchViewHolderManager.this.getStringSource().fetch(C14424R.string.flights_one_way_label)).put("date", stringTemplatePut.format().toString()).put("travelers", FlightRecentSearchViewHolderManager.this.getStringSource().template(C14424R.plurals.recent_search_travelers_cont_desc_TEMPLATE, travelerCount).put("travelers", travelerCount).format().toString()).put("cabin_class", cabinClass).format().toString());
                C78332b<Boolean> shouldWrapTripTypeInBrackets = FlightRecentSearchViewHolderManager.this.getShouldWrapTripTypeInBrackets();
                final FlightRecentSearchViewHolderManager flightRecentSearchViewHolderManager = FlightRecentSearchViewHolderManager.this;
                shouldWrapTripTypeInBrackets.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.recentSearch.vm.FlightRecentSearchViewHolderManager.1.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        C78332b<String> tripTypeString = flightRecentSearchViewHolderManager.getTripTypeString();
                        FlightRecentSearchViewHolderManager flightRecentSearchViewHolderManager2 = flightRecentSearchViewHolderManager;
                        boolean z14 = isRoundTrip;
                        Intrinsics.m123812g(bool);
                        tripTypeString.onNext(flightRecentSearchViewHolderManager2.getTripTypeString(z14, bool.booleanValue()));
                    }
                });
            }
        });
    }

    @NotNull
    public final C78332b<Integer> getArrowIconObservable() {
        return this.arrowIconObservable;
    }

    @NotNull
    public final String getCabinClass(@NotNull String cabinCode) {
        Intrinsics.checkNotNullParameter(cabinCode, "cabinCode");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = cabinCode.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return this.stringSource.fetch(FlightServiceClassType.getCabinCodeForFlights(lowerCase).getResId());
    }

    @NotNull
    public final C78332b<String> getClassObservable() {
        return this.classObservable;
    }

    @NotNull
    public final C78332b<String> getContentDescriptionObservable() {
        return this.contentDescriptionObservable;
    }

    @NotNull
    public final C78332b<Pair<LocalDate, LocalDate>> getDateRangeObservable() {
        return this.dateRangeObservable;
    }

    @NotNull
    public final C78332b<String> getDestinationObservable() {
        return this.destinationObservable;
    }

    @NotNull
    public final C78332b<String> getOriginObservable() {
        return this.originObservable;
    }

    @NotNull
    public final C78332b<FlightRecentSearch> getRecentSearchObservable() {
        return this.recentSearchObservable;
    }

    @NotNull
    public final C78332b<Boolean> getShouldWrapTripTypeInBrackets() {
        return this.shouldWrapTripTypeInBrackets;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    public final int getTravelerCount(int adultCount, @NotNull String childrenSting) {
        Intrinsics.checkNotNullParameter(childrenSting, "childrenSting");
        return StringsKt.m130352t1(childrenSting).toString().length() == 0 ? adultCount : adultCount + StringsKt.split$default(childrenSting, new String[]{","}, false, 0, 6, null).size();
    }

    @NotNull
    public final C78332b<String> getTravelerCountObservable() {
        return this.travelerCountObservable;
    }

    @NotNull
    public final C78332b<String> getTripTypeString() {
        return this.tripTypeString;
    }

    public final void setShouldWrapTripTypeInBrackets(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.shouldWrapTripTypeInBrackets = c78332b;
    }

    @NotNull
    public final String getTripTypeString(boolean isRoundTrip, boolean shouldWrapTripTypeInBrackets) {
        String strFetch = isRoundTrip ? this.stringSource.fetch(C14424R.string.flights_round_trip_label) : this.stringSource.fetch(C14424R.string.flights_one_way_label);
        if (!shouldWrapTripTypeInBrackets) {
            return strFetch;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.getDefault(), "(" + strFetch + ")", Arrays.copyOf(new Object[]{strFetch}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
