package com.expedia.flights.shared.statemanagers;

import com.expedia.flights.shared.Screen;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/shared/statemanagers/ErrorHandler;", "Lcom/expedia/flights/shared/statemanagers/ErrorFetcher;", "getScreenName", "Lcom/expedia/flights/shared/Screen;", "canRetrySearch", "", "canRetryDetails", "getPackagesErrorToolbarData", "Lkotlin/Pair;", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ErrorHandler extends ErrorFetcher {
    boolean canRetryDetails();

    boolean canRetrySearch();

    Pair<String, String> getPackagesErrorToolbarData();

    @NotNull
    Screen getScreenName();
}
