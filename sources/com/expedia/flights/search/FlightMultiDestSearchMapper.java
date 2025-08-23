package com.expedia.flights.search;

import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.data.SuggestionV4;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78331a;
import vt3.C78332b;
import vt3.C78333c;

/* compiled from: FlightMultiDestSearchMapper.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R0\u0010\u0007\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR=\u0010\u0010\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f \u0006*\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0016\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001a8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u001a8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/flights/search/FlightMultiDestSearchMapper;", "", "<init>", "()V", "Lvt3/c;", "", "kotlin.jvm.PlatformType", "updateCard", "Lvt3/c;", "getUpdateCard", "()Lvt3/c;", "setUpdateCard", "(Lvt3/c;)V", "Lvt3/b;", "Lkotlin/Pair;", "", "refreshCards", "Lvt3/b;", "getRefreshCards", "()Lvt3/b;", "Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "countOfOriginDestinationCards", "Lvt3/a;", "getCountOfOriginDestinationCards", "()Lvt3/a;", "", "Lcom/expedia/bookings/data/SuggestionV4;", "arrayOfOrigins", "[Lcom/expedia/bookings/data/SuggestionV4;", "getArrayOfOrigins", "()[Lcom/expedia/bookings/data/SuggestionV4;", "arrayOfDestinations", "getArrayOfDestinations", "Lorg/joda/time/LocalDate;", "arrayOfLocalDates", "[Lorg/joda/time/LocalDate;", "getArrayOfLocalDates", "()[Lorg/joda/time/LocalDate;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "arrayOfCalendarViewModel", "[Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "getArrayOfCalendarViewModel", "()[Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightMultiDestSearchMapper {
    public static final int $stable = 8;

    @NotNull
    private final CalendarViewModel[] arrayOfCalendarViewModel;

    @NotNull
    private final SuggestionV4[] arrayOfDestinations;

    @NotNull
    private final LocalDate[] arrayOfLocalDates;

    @NotNull
    private final SuggestionV4[] arrayOfOrigins;

    @NotNull
    private final C78331a<Integer> countOfOriginDestinationCards;

    @NotNull
    private final C78332b<Pair<Integer, Boolean>> refreshCards;

    @NotNull
    private C78333c<Integer> updateCard;

    public FlightMultiDestSearchMapper() {
        C78333c<Integer> c78333cM246063c = C78333c.m246063c();
        Intrinsics.checkNotNullExpressionValue(c78333cM246063c, "create(...)");
        this.updateCard = c78333cM246063c;
        C78332b<Pair<Integer, Boolean>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.refreshCards = c78332bM246056c;
        C78331a<Integer> c78331aM246047d = C78331a.m246047d(2);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.countOfOriginDestinationCards = c78331aM246047d;
        SuggestionV4[] suggestionV4Arr = new SuggestionV4[5];
        for (int i14 = 0; i14 < 5; i14++) {
            suggestionV4Arr[i14] = new SuggestionV4();
        }
        this.arrayOfOrigins = suggestionV4Arr;
        SuggestionV4[] suggestionV4Arr2 = new SuggestionV4[5];
        for (int i15 = 0; i15 < 5; i15++) {
            suggestionV4Arr2[i15] = new SuggestionV4();
        }
        this.arrayOfDestinations = suggestionV4Arr2;
        LocalDate[] localDateArr = new LocalDate[5];
        for (int i16 = 0; i16 < 5; i16++) {
            localDateArr[i16] = null;
        }
        this.arrayOfLocalDates = localDateArr;
        CalendarViewModel[] calendarViewModelArr = new CalendarViewModel[5];
        for (int i17 = 0; i17 < 5; i17++) {
            calendarViewModelArr[i17] = null;
        }
        this.arrayOfCalendarViewModel = calendarViewModelArr;
    }

    @NotNull
    public final CalendarViewModel[] getArrayOfCalendarViewModel() {
        return this.arrayOfCalendarViewModel;
    }

    @NotNull
    public final SuggestionV4[] getArrayOfDestinations() {
        return this.arrayOfDestinations;
    }

    @NotNull
    public final LocalDate[] getArrayOfLocalDates() {
        return this.arrayOfLocalDates;
    }

    @NotNull
    public final SuggestionV4[] getArrayOfOrigins() {
        return this.arrayOfOrigins;
    }

    @NotNull
    public final C78331a<Integer> getCountOfOriginDestinationCards() {
        return this.countOfOriginDestinationCards;
    }

    @NotNull
    public final C78332b<Pair<Integer, Boolean>> getRefreshCards() {
        return this.refreshCards;
    }

    @NotNull
    public final C78333c<Integer> getUpdateCard() {
        return this.updateCard;
    }

    public final void setUpdateCard(@NotNull C78333c<Integer> c78333c) {
        Intrinsics.checkNotNullParameter(c78333c, "<set-?>");
        this.updateCard = c78333c;
    }
}
