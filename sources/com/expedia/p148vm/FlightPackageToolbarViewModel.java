package com.expedia.p148vm;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.util.Optional;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78331a;

/* compiled from: FlightPackageToolbarViewModel.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR%\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R=\u0010\u0017\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b \u0010*\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u00150\u00150\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R5\u0010\u001b\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001a \u0010*\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00190\u00190\u000e8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R1\u0010\u001e\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n \u0010*\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001d0\u001d0\u000e8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014R1\u0010 \u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n \u0010*\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001d0\u001d0\u000e8\u0006¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u0014R%\u0010\"\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\b0\b0\u000e8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0014R5\u0010$\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006 \u0010*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00190\u00190\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\u0014R%\u0010&\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\n0\n0\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010\u0012\u001a\u0004\b'\u0010\u0014R%\u0010)\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010(0(0\u000e8\u0006¢\u0006\f\n\u0004\b)\u0010\u0012\u001a\u0004\b*\u0010\u0014R%\u0010+\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010\u0012\u001a\u0004\b,\u0010\u0014¨\u0006-"}, m122960d2 = {"Lcom/expedia/vm/FlightPackageToolbarViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lorg/joda/time/LocalDate;", "date", "", "numTravelers", "", "getSubtitle", "(Lorg/joda/time/LocalDate;I)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/a;", "", "kotlin.jvm.PlatformType", "refreshToolBar", "Lvt3/a;", "getRefreshToolBar", "()Lvt3/a;", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "legDetails", "getLegDetails", "", "Lcom/expedia/bookings/data/SuggestionV4;", "airportNames", "getAirportNames", "Lcom/expedia/util/Optional;", "country", "getCountry", PlaceTypes.AIRPORT, "getAirport", "travelers", "getTravelers", "dates", "getDates", "titleSubject", "getTitleSubject", "", "subtitleSubject", "getSubtitleSubject", "menuVisibilitySubject", "getMenuVisibilitySubject", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class FlightPackageToolbarViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<Optional<String>> airport;

    @NotNull
    private final C78331a<List<SuggestionV4>> airportNames;

    @NotNull
    private final C78331a<Optional<String>> country;

    @NotNull
    private final C78331a<List<LocalDate>> dates;

    @NotNull
    private final C78331a<Pair<FlightSearchParams.TripType, Integer>> legDetails;

    @NotNull
    private final C78331a<Boolean> menuVisibilitySubject;

    @NotNull
    private final C78331a<Boolean> refreshToolBar;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78331a<CharSequence> subtitleSubject;

    @NotNull
    private final C78331a<String> titleSubject;

    @NotNull
    private final C78331a<Integer> travelers;

    public FlightPackageToolbarViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        C78331a<Boolean> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.refreshToolBar = c78331aM246046c;
        C78331a<Pair<FlightSearchParams.TripType, Integer>> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.legDetails = c78331aM246046c2;
        C78331a<List<SuggestionV4>> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.airportNames = c78331aM246046c3;
        C78331a<Optional<String>> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.country = c78331aM246046c4;
        C78331a<Optional<String>> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.airport = c78331aM246046c5;
        C78331a<Integer> c78331aM246046c6 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c6, "create(...)");
        this.travelers = c78331aM246046c6;
        C78331a<List<LocalDate>> c78331aM246046c7 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c7, "create(...)");
        this.dates = c78331aM246046c7;
        C78331a<String> c78331aM246046c8 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c8, "create(...)");
        this.titleSubject = c78331aM246046c8;
        C78331a<CharSequence> c78331aM246046c9 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c9, "create(...)");
        this.subtitleSubject = c78331aM246046c9;
        C78331a<Boolean> c78331aM246046c10 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c10, "create(...)");
        this.menuVisibilitySubject = c78331aM246046c10;
    }

    @NotNull
    public final C78331a<Optional<String>> getAirport() {
        return this.airport;
    }

    @NotNull
    public final C78331a<List<SuggestionV4>> getAirportNames() {
        return this.airportNames;
    }

    @NotNull
    public final C78331a<Optional<String>> getCountry() {
        return this.country;
    }

    @NotNull
    public final C78331a<List<LocalDate>> getDates() {
        return this.dates;
    }

    @NotNull
    public final C78331a<Pair<FlightSearchParams.TripType, Integer>> getLegDetails() {
        return this.legDetails;
    }

    @NotNull
    public final C78331a<Boolean> getMenuVisibilitySubject() {
        return this.menuVisibilitySubject;
    }

    @NotNull
    public final C78331a<Boolean> getRefreshToolBar() {
        return this.refreshToolBar;
    }

    @NotNull
    public final String getSubtitle(@NotNull LocalDate date, int numTravelers) {
        Intrinsics.checkNotNullParameter(date, "date");
        return this.stringSource.template(C9869R.string.flight_calendar_instructions_date_with_guests_TEMPLATE).put("startdate", LocaleBasedDateFormatUtils.dateTimeToEEEMMMdyyyy(date)).put("guests", this.stringSource.fetchQuantityString(C9869R.plurals.number_of_travelers_TEMPLATE, numTravelers, Integer.valueOf(numTravelers))).format().toString();
    }

    @NotNull
    public final C78331a<CharSequence> getSubtitleSubject() {
        return this.subtitleSubject;
    }

    @NotNull
    public final C78331a<String> getTitleSubject() {
        return this.titleSubject;
    }

    @NotNull
    public final C78331a<Integer> getTravelers() {
        return this.travelers;
    }
}
